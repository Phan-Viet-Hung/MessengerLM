package app.hushmessenger.extension;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class VoiceMessages {
    static final String FOLDER = "Messenger";
    static final int HASH_CHARS = 12;
    static final String KEY = "save_voice";
    static final int MAX_BYTES = 26214400;
    static final int PENDING = 8;
    static volatile Library library = new SharedAudio();
    static Executor copies = worker();
    static final Set<String> saved = Collections.newSetFromMap(new ConcurrentHashMap());

    interface Library {
        void add(Context context, String str, String str2, byte[] bArr) throws IOException;

        boolean has(Context context, String str) throws IOException;
    }

    private VoiceMessages() {
    }

    public static void played(final Uri uri) throws PackageManager.NameNotFoundException {
        final Context context;
        try {
            if (!onPhone(uri) || Build.VERSION.SDK_INT < 29 || !Settings.enabled(KEY) || (context = Settings.appContext) == null) {
                return;
            }
            copies.execute(new Runnable() { // from class: app.hushmessenger.extension.VoiceMessages$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    VoiceMessages.save(context, uri);
                }
            });
        } catch (RejectedExecutionException e) {
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't queue a voice message copy", th);
        }
    }

    static boolean onPhone(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        return "file".equals(scheme) || "content".equals(scheme);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void save(Context context, Uri uri) throws PackageManager.NameNotFoundException {
        keep(context, uri, false);
    }

    static boolean keep(Context context, Uri uri, boolean z) throws PackageManager.NameNotFoundException {
        try {
            byte[] bArr = read(context.getContentResolver(), uri);
            if (bArr == null) {
                return false;
            }
            Format formatOf = Format.of(bArr);
            if (formatOf == null) {
                Log.w("MessengerLM", "save_voice: the voice message isn't in a sound format MessengerLM knows");
                return false;
            }
            String strHash = hash(bArr);
            if (!z && saved.contains(strHash)) {
                return true;
            }
            if (!library.has(context, strHash)) {
                library.add(context, name(strHash, formatOf, new Date()), formatOf.mime, bArr);
            }
            saved.add(strHash);
            return true;
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't save a voice message", th);
            return false;
        }
    }

    static byte[] read(ContentResolver contentResolver, Uri uri) throws IOException {
        Throwable th = null;
        try {
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                if (inputStreamOpenInputStream == null) {
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                    return null;
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[65536];
                    do {
                        int i = inputStreamOpenInputStream.read(bArr);
                        if (i == -1) {
                            return byteArrayOutputStream.size() == 0 ? null : byteArrayOutputStream.toByteArray();
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    } while (byteArrayOutputStream.size() <= MAX_BYTES);
                    return null;
                } finally {
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                }
            } catch (Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null != th2) {
                    th.addSuppressed(th2);
                }
                throw null;
            }
        } catch (FileNotFoundException e) {
            return null;
        }
    }

    static String hash(byte[] bArr) throws Exception {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b & 255)));
        }
        return sb.substring(0, HASH_CHARS);
    }

    static String name(String str, Format format, Date date) {
        return "Voice message " + new SimpleDateFormat("yyyy-MM-dd HH.mm.ss", Locale.ROOT).format(date) + " " + str + "." + format.extension;
    }

    enum Format {
        M4A("audio/mp4", "m4a"),
        OGG("audio/ogg", "ogg"),
        AMR("audio/amr", "amr"),
        WAV("audio/wav", "wav"),
        WEBM("audio/webm", "webm"),
        AAC("audio/aac", "aac"),
        MP3("audio/mpeg", "mp3");

        final String extension;
        final String mime;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Format[] valuesCustom() {
            Format[] formatArrValuesCustom = values();
            int length = formatArrValuesCustom.length;
            Format[] formatArr = new Format[length];
            System.arraycopy(formatArrValuesCustom, 0, formatArr, 0, length);
            return formatArr;
        }

        Format(String str, String str2) {
            this.mime = str;
            this.extension = str2;
        }

        static Format of(byte[] bArr) {
            if (starts(bArr, 4, "ftyp")) {
                return M4A;
            }
            if (starts(bArr, 0, "OggS")) {
                return OGG;
            }
            if (starts(bArr, 0, "#!AMR")) {
                return AMR;
            }
            if (starts(bArr, 0, "RIFF") && starts(bArr, VoiceMessages.PENDING, "WAVE")) {
                return WAV;
            }
            if (bArr.length >= 4 && (bArr[0] & 255) == 26 && (bArr[1] & 255) == 69 && (bArr[2] & 255) == 223 && (bArr[3] & 255) == 163) {
                return WEBM;
            }
            if (starts(bArr, 0, "ID3")) {
                return MP3;
            }
            if (bArr.length >= 2 && (bArr[0] & 255) == 255) {
                if ((bArr[1] & 246) == 240) {
                    return AAC;
                }
                if ((bArr[1] & 224) != 224 || (bArr[1] & 6) == 0) {
                    return null;
                }
                return MP3;
            }
            return null;
        }

        private static boolean starts(byte[] bArr, int i, String str) {
            if (bArr.length < str.length() + i) {
                return false;
            }
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (bArr[i + i2] != ((byte) str.charAt(i2))) {
                    return false;
                }
            }
            return true;
        }
    }

    static final class SharedAudio implements Library {
        SharedAudio() {
        }

        static Uri collection() {
            return MediaStore.Audio.Media.getContentUri("external_primary");
        }

        static String folder() {
            return (Build.VERSION.SDK_INT >= 31 ? "Recordings/" : "Music/") + VoiceMessages.FOLDER;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0047  */
        @Override // app.hushmessenger.extension.VoiceMessages.Library
        public boolean has(Context context, String str) {
            boolean z;
            Throwable th = null;
            try {
                Cursor cursorQuery = context.getContentResolver().query(collection(), new String[]{"_id"}, "_display_name LIKE ?", new String[]{"% " + str + ".%"}, null);
                if (cursorQuery == null) {
                    z = false;
                } else {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } finally {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                }
                return z;
            } catch (Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null != th2) {
                    th.addSuppressed(th2);
                }
                throw null;
            }
        }

        @Override // app.hushmessenger.extension.VoiceMessages.Library
        public void add(Context context, String str, String str2, byte[] bArr) throws Throwable {
            Throwable th;
            ContentResolver contentResolver = context.getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", str2);
            contentValues.put("relative_path", folder());
            contentValues.put("is_pending", (Integer) 1);
            Uri uriInsert = contentResolver.insert(collection(), contentValues);
            if (uriInsert == null) {
                throw new IOException("MediaStore made no item");
            }
            try {
                try {
                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                    try {
                        if (outputStreamOpenOutputStream == null) {
                            throw new IOException("MediaStore gave no stream");
                        }
                        outputStreamOpenOutputStream.write(bArr);
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.close();
                        }
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("is_pending", (Integer) 0);
                        contentResolver.update(uriInsert, contentValues2, null, null);
                        return;
                    } catch (Throwable th2) {
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                outputStreamOpenOutputStream.close();
                            } catch (Throwable th3) {
                                th = th2;
                                th = th3;
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    contentResolver.delete(uriInsert, null, null);
                    throw th4;
                }
            } catch (Throwable th5) {
                th = th5;
                th = null;
            }
            if (th == null) {
                throw th;
            }
            if (th != th) {
                th.addSuppressed(th);
            }
            throw th;
        }
    }

    private static Executor worker() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new ArrayBlockingQueue(PENDING), new ThreadFactory() { // from class: app.hushmessenger.extension.VoiceMessages$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return VoiceMessages.lambda$1(runnable);
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static /* synthetic */ Thread lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMVoiceCopy");
        thread.setDaemon(true);
        return thread;
    }
}
