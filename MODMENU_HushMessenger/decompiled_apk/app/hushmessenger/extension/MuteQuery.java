package app.hushmessenger.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MuteQuery {
    private static final int CHUNK = 1048576;
    static final String FILE = "hushmessenger_mute_query";
    static final String LIB = "lib-compressed/libstartup.so";
    static final String LOCK = "dso_lock";
    static final String RESTART_KEY = "mute_query";
    private static final String STAGED = "hushmessenger_mute_query.so";
    private static volatile SharedPreferences watched;
    private static final byte[] HEAD = ascii("SELECT ");
    static final byte[] STOCK = ascii("HT.mute_expiration_ts_ms IS NULL OR ? > HT.mute_expiration_ts_ms AND HT.mute_expiration_ts_ms > -1,");
    private static final byte[] TAIL = ascii(" CREATE_PRIVACY_CONTEXT_FROM_TRANSPORT_KEY_SQL(HT.transport_key),");
    static final byte[] EDITED = edited();
    static final int SPAN = (HEAD.length + STOCK.length) + TAIL.length;
    private static final ExecutorService WORKER = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: app.hushmessenger.extension.MuteQuery$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return MuteQuery.lambda$0(runnable);
        }
    });
    private static final SharedPreferences.OnSharedPreferenceChangeListener CHANGES = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: app.hushmessenger.extension.MuteQuery$$ExternalSyntheticLambda2
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            MuteQuery.lambda$1(sharedPreferences, str);
        }
    };
    static volatile Swap swap = new Swap() { // from class: app.hushmessenger.extension.MuteQuery$$ExternalSyntheticLambda3
        @Override // app.hushmessenger.extension.MuteQuery.Swap
        public final void move(File file, File file2) throws IOException {
            MuteQuery.lambda$3(file, file2);
        }
    };

    interface Swap {
        void move(File file, File file2) throws IOException;
    }

    private MuteQuery() {
    }

    private static byte[] ascii(String str) {
        return str.getBytes(StandardCharsets.US_ASCII);
    }

    private static byte[] edited() {
        int length = STOCK.length;
        byte[] bArr = new byte[length];
        Arrays.fill(bArr, (byte) 32);
        byte[] bArrAscii = ascii("1 OR ?");
        System.arraycopy(bArrAscii, 0, bArr, 0, bArrAscii.length);
        bArr[length - 1] = 44;
        return bArr;
    }

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMMuteQuery");
        thread.setDaemon(true);
        thread.setPriority(1);
        return thread;
    }

    static /* synthetic */ void lambda$1(SharedPreferences sharedPreferences, String str) {
        final Context context = Settings.appContext;
        if (context != null) {
            if ("message_log_quiet_chats".equals(str) || "message_log".equals(str) || "paused".equals(str)) {
                WORKER.execute(new Runnable() { // from class: app.hushmessenger.extension.MuteQuery$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() throws PackageManager.NameNotFoundException {
                        MuteQuery.sync(context);
                    }
                });
            }
        }
    }

    static void follow(final Context context) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences != null && watched != sharedPreferences) {
            sharedPreferences.registerOnSharedPreferenceChangeListener(CHANGES);
            watched = sharedPreferences;
        }
        WORKER.execute(new Runnable() { // from class: app.hushmessenger.extension.MuteQuery$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                MuteQuery.sync(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sync(Context context) throws PackageManager.NameNotFoundException {
        boolean zWanted = QuietChats.wanted();
        try {
            if (put(new File(context.getApplicationInfo().dataDir, LIB), context.getSharedPreferences(FILE, 0), zWanted) != null || !zWanted) {
                return;
            }
            Log.w("MessengerLM", "message_log_quiet_chats: no mute check to change in this Messenger");
        } catch (IOException | RuntimeException e) {
            Settings.hookFailedPrivately("message_log_quiet_chats", e instanceof Refused ? e.getMessage() : "Can't change the encrypted chats' mute check", e);
        }
    }

    static final class Refused extends IOException {
        Refused(String str) {
            super(str);
        }
    }

    static /* synthetic */ void lambda$3(File file, File file2) throws IOException {
        File parentFile = file2.getParentFile();
        boolean zCanWrite = parentFile.canWrite();
        if (!zCanWrite && !parentFile.setWritable(true)) {
            throw new Refused("Can't open Messenger's library folder for the change");
        }
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            if (zCanWrite) {
                return;
            }
        } finally {
            if (!zCanWrite && !parentFile.setWritable(false)) {
                Log.w("MessengerLM", "message_log_quiet_chats: Messenger's library folder didn't go back to read-only");
            }
        }
    }

    static final class Spot {
        final long at;
        final boolean edited;

        Spot(long j, boolean z) {
            this.at = j;
            this.edited = z;
        }
    }

    private static boolean has(byte[] bArr, int i, byte[] bArr2) {
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static Boolean form(byte[] bArr, int i) {
        if (!has(bArr, i, HEAD)) {
            return null;
        }
        int length = i + HEAD.length;
        if (!has(bArr, STOCK.length + length, TAIL)) {
            return null;
        }
        if (has(bArr, length, STOCK)) {
            return Boolean.FALSE;
        }
        if (has(bArr, length, EDITED)) {
            return Boolean.TRUE;
        }
        return null;
    }

    static Spot find(File file) throws IOException {
        Boolean boolForm;
        int i = SPAN + CHUNK;
        byte[] bArr = new byte[i];
        Throwable th = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            long j = 0;
            int i2 = 0;
            Spot spot = null;
            while (true) {
                try {
                    int i3 = fileInputStream.read(bArr, i2, i - i2);
                    if (i3 >= 0) {
                        int i4 = i2 + i3;
                        int i5 = i4 - SPAN;
                        for (int i6 = 0; i6 <= i5; i6++) {
                            if (bArr[i6] == 83 && (boolForm = form(bArr, i6)) != null) {
                                if (spot == null) {
                                    spot = new Spot(((long) i6) + j + ((long) HEAD.length), boolForm.booleanValue());
                                } else {
                                    fileInputStream.close();
                                    return null;
                                }
                            }
                        }
                        int iMax = Math.max(0, i5 + 1);
                        i2 = i4 - iMax;
                        System.arraycopy(bArr, iMax, bArr, 0, i2);
                        j += (long) iMax;
                    } else {
                        fileInputStream.close();
                        return spot;
                    }
                } catch (Throwable th2) {
                    fileInputStream.close();
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                th.addSuppressed(th3);
            }
            throw null;
        }
    }

    private static Spot cached(File file, SharedPreferences sharedPreferences) throws IOException {
        long j = sharedPreferences.getLong("at", -1L);
        Throwable th = null;
        if (j < HEAD.length || sharedPreferences.getLong("length", -1L) != file.length() || sharedPreferences.getLong("time", -1L) != file.lastModified()) {
            return null;
        }
        byte[] bArr = new byte[SPAN];
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                if ((j - ((long) HEAD.length)) + ((long) SPAN) <= randomAccessFile.length()) {
                    randomAccessFile.seek(j - ((long) HEAD.length));
                    randomAccessFile.readFully(bArr);
                    randomAccessFile.close();
                    Boolean boolForm = form(bArr, 0);
                    if (boolForm == null) {
                        return null;
                    }
                    return new Spot(j, boolForm.booleanValue());
                }
                randomAccessFile.close();
                return null;
            } catch (Throwable th2) {
                randomAccessFile.close();
                throw th2;
            }
        } catch (Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                th.addSuppressed(th3);
            }
            throw null;
        }
    }

    static Boolean put(File file, SharedPreferences sharedPreferences, boolean z) throws Throwable {
        if (!file.isFile()) {
            return null;
        }
        Spot spotCached = cached(file, sharedPreferences);
        if (spotCached == null) {
            if (!z) {
                if (sharedPreferences.contains("at")) {
                    sharedPreferences.edit().clear().apply();
                }
                return null;
            }
            spotCached = find(file);
            if (spotCached == null) {
                return null;
            }
        }
        if (spotCached.edited != z) {
            replace(file, spotCached.at, z ? EDITED : STOCK);
            if (file.canWrite()) {
                throw new Refused("Messenger's startup library didn't stay read-only");
            }
        }
        sharedPreferences.edit().putLong("at", spotCached.at).putLong("length", file.length()).putLong("time", file.lastModified()).apply();
        Spot spotCached2 = cached(file, sharedPreferences);
        if (spotCached2 == null || spotCached2.edited != z) {
            throw new IOException("The mute check didn't take the change");
        }
        return Boolean.valueOf(spotCached2.edited);
    }

    static File next(File file) {
        return new File(file.getAbsoluteFile().getParentFile().getParentFile(), STAGED);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:158:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5 A[Catch: all -> 0x012d, TRY_ENTER, TryCatch #8 {all -> 0x012d, blocks: (B:14:0x004f, B:20:0x0071, B:24:0x0079, B:26:0x0087, B:28:0x008d, B:30:0x0093, B:71:0x00f5, B:73:0x00f9, B:74:0x00fa, B:75:0x0101, B:76:0x0102, B:77:0x0109, B:78:0x010a, B:79:0x0111, B:92:0x0128, B:94:0x012c), top: B:162:0x004f }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static void replace(File file, long j, byte[] bArr) throws Throwable {
        boolean z;
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        File file2 = file;
        File file3 = new File(file2.getParentFile(), LOCK);
        if (!file3.isFile()) {
            throw new Refused("Messenger's library folder has no unpack lock to take");
        }
        File next = next(file2);
        long length = file2.length();
        long jLastModified = file2.lastModified();
        discard(next);
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        try {
            FileInputStream fileInputStream = new FileInputStream(file2);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(next);
                try {
                    byte[] bArr2 = new byte[CHUNK];
                    long j2 = 0;
                    while (true) {
                        int i = fileInputStream.read(bArr2);
                        if (i <= 0) {
                            try {
                                break;
                            } catch (Throwable th5) {
                                th = th5;
                                z = z2 ? 1 : 0;
                                fileOutputStream.close();
                                throw th;
                            }
                        }
                        long j3 = j2;
                        try {
                            long jMax = Math.max(j, j3);
                            long j4 = ((long) i) + j3;
                            long jMin = Math.min(j + ((long) bArr.length), j4);
                            while (jMax < jMin) {
                                z = false;
                                long j5 = jMin;
                                try {
                                    bArr2[(int) (jMax - j3)] = bArr[(int) (jMax - j)];
                                    jMax++;
                                    jMin = j5;
                                } catch (Throwable th6) {
                                    th = th6;
                                    th = th;
                                    fileOutputStream.close();
                                    throw th;
                                }
                            }
                            try {
                                fileOutputStream.write(bArr2, 0, i);
                                file2 = file;
                                z2 = false;
                                j2 = j4;
                            } catch (Throwable th7) {
                                th = th7;
                                z = false;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            z = false;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (Throwable th9) {
                            th = th9;
                            if (th == null) {
                                th = th;
                            } else if (th != th) {
                                try {
                                    th.addSuppressed(th);
                                } catch (Throwable th10) {
                                    th = th10;
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (th != th) {
                                        try {
                                            th.addSuppressed(th);
                                        } catch (Throwable th11) {
                                            th2 = th11;
                                            z2 = z;
                                            if (!z2) {
                                                discard(next);
                                            }
                                            throw th2;
                                        }
                                    }
                                    throw th;
                                }
                            }
                            fileInputStream.close();
                            throw th;
                        }
                    }
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    fileInputStream.close();
                    try {
                        byte[] bArr3 = new byte[SPAN];
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(next, "r");
                            try {
                                if (randomAccessFile.length() != length) {
                                    throw new Refused("The mute check's new copy came out the wrong size");
                                }
                                randomAccessFile.seek(j - ((long) HEAD.length));
                                randomAccessFile.readFully(bArr3);
                                randomAccessFile.close();
                                if (!Boolean.valueOf(bArr == EDITED ? true : z2 ? 1 : 0).equals(form(bArr3, z2 ? 1 : 0))) {
                                    throw new Refused("The mute check's new copy didn't take the change");
                                }
                                if (!next.setLastModified(jLastModified)) {
                                    throw new Refused("Can't give the mute check's new copy the old time");
                                }
                                if (!next.setWritable(z2, z2) || next.canWrite()) {
                                    throw new Refused("Can't make the mute check's new copy read-only");
                                }
                                try {
                                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(file3, "rw");
                                    try {
                                        FileLock fileLockHold = hold(randomAccessFile2);
                                        try {
                                            if (file2.length() != length || file2.lastModified() != jLastModified) {
                                                throw new Refused("Messenger replaced its startup library during the change");
                                            }
                                            swap.move(next, file2);
                                            if (fileLockHold != null) {
                                                try {
                                                    fileLockHold.close();
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    th4 = null;
                                                    if (th4 != null) {
                                                        th4 = th;
                                                    } else if (th4 != th) {
                                                        try {
                                                            th4.addSuppressed(th);
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            if (th4 != null) {
                                                                throw th;
                                                            }
                                                            if (th4 != th) {
                                                                th4.addSuppressed(th);
                                                            }
                                                            throw th4;
                                                        }
                                                    }
                                                    randomAccessFile2.close();
                                                    throw th4;
                                                }
                                            }
                                            try {
                                                randomAccessFile2.close();
                                                return;
                                            } catch (Throwable th14) {
                                                th = th14;
                                                th4 = null;
                                                if (th4 != null) {
                                                    throw th;
                                                }
                                                if (th4 != th) {
                                                    th4.addSuppressed(th);
                                                }
                                                throw th4;
                                            }
                                        } catch (Throwable th15) {
                                            th4 = th15;
                                            if (fileLockHold == null) {
                                                throw th4;
                                            }
                                            try {
                                                fileLockHold.close();
                                                throw th4;
                                            } catch (Throwable th16) {
                                                th = th16;
                                                if (th4 != null) {
                                                    th4 = th;
                                                } else if (th4 != th) {
                                                    th4.addSuppressed(th);
                                                }
                                                randomAccessFile2.close();
                                                throw th4;
                                            }
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                    }
                                } catch (Throwable th18) {
                                    th = th18;
                                }
                            } catch (Throwable th19) {
                                th3 = th19;
                                try {
                                    randomAccessFile.close();
                                    throw th3;
                                } catch (Throwable th20) {
                                    th = th20;
                                }
                            }
                        } catch (Throwable th21) {
                            th = th21;
                            th3 = null;
                        }
                        if (th3 == null) {
                            throw th;
                        }
                        if (th3 != th) {
                            th3.addSuppressed(th);
                        }
                        throw th3;
                    } catch (Throwable th22) {
                        th2 = th22;
                        if (!z2) {
                            discard(next);
                        }
                        throw th2;
                    }
                } catch (Throwable th23) {
                    th = th23;
                    z = z2;
                }
            } catch (Throwable th24) {
                th = th24;
                z = z2;
                th = null;
            }
        } catch (Throwable th25) {
            th = th25;
            z = z2;
            th = null;
        }
    }

    private static FileLock hold(RandomAccessFile randomAccessFile) throws IOException {
        try {
            return randomAccessFile.getChannel().lock();
        } catch (OverlappingFileLockException e) {
            throw new Refused("Messenger was unpacking its libraries");
        }
    }

    private static void discard(File file) {
        if (file.exists()) {
            file.setWritable(true, true);
            if (!file.delete()) {
                Log.w("MessengerLM", "message_log_quiet_chats: can't remove an unused copy of the mute check");
            }
        }
    }
}
