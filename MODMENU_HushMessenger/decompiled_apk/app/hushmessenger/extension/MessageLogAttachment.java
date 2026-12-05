package app.hushmessenger.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.ToLongFunction;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageLogAttachment {
    private static final String ATTACHMENT = "com.facebook.messaging.model.attachment.Attachment";
    static final String AUDIO = "audio";
    private static final String AUDIO_DATA = "com.facebook.messaging.model.attachment.AudioData";
    private static final String IMAGE_DATA = "com.facebook.messaging.model.attachment.ImageData";
    private static final String IMAGE_MAP = "com.facebook.messaging.model.attachment.AttachmentImageMap";
    private static final String IMAGE_URL = "com.facebook.messaging.model.attachment.ImageUrl";
    static final int MAX_AUDIO_BYTES = 4194304;
    static final int MAX_PHOTO_BYTES = 8388608;
    static final int MAX_VIDEO_BYTES = 16777216;
    static final String PHOTO = "";
    private static final int TIMEOUT_MS = 20000;
    private static final String URI = "android.net.Uri";
    static final String VIDEO = "video";
    private static final String VIDEO_DATA = "com.facebook.messaging.model.attachment.VideoData";
    private static final Map<Class<?>, Field[]> FIELDS = Collections.synchronizedMap(new WeakHashMap());
    private static final Field[] NONE = new Field[0];
    private static final int MAX_WAITING = 16;
    private static final ThreadPoolExecutor FETCHER = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new ArrayBlockingQueue(MAX_WAITING), new ThreadFactory() { // from class: app.hushmessenger.extension.MessageLogAttachment$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return MessageLogAttachment.lambda$0(runnable);
        }
    }, new ThreadPoolExecutor.DiscardOldestPolicy());
    static Function<String, byte[]> download = new Function() { // from class: app.hushmessenger.extension.MessageLogAttachment$$ExternalSyntheticLambda1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MessageLogAttachment.get((String) obj);
        }
    };
    static ToLongFunction<String> measure = new ToLongFunction() { // from class: app.hushmessenger.extension.MessageLogAttachment$$ExternalSyntheticLambda2
        @Override // java.util.function.ToLongFunction
        public final long applyAsLong(Object obj) {
            return MessageLogAttachment.length((String) obj);
        }
    };

    private MessageLogAttachment() {
    }

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMMessageLogMedia");
        thread.setDaemon(true);
        return thread;
    }

    static final class Found {
        final String[] addresses;
        final String kind;

        Found(String str, String str2) {
            this(new String[]{str}, str2);
        }

        Found(String[] strArr, String str) {
            this.addresses = strArr;
            this.kind = str;
        }

        String address() {
            return this.addresses[0];
        }
    }

    static Found found(Object obj) {
        if (obj == null || (!kept(AUDIO) && !kept(PHOTO) && !kept(VIDEO))) {
            return null;
        }
        try {
            for (Field field : fields(obj.getClass())) {
                Object obj2 = field.get(obj);
                if (obj2 instanceof List) {
                    Iterator it = ((List) obj2).iterator();
                    while (it.hasNext()) {
                        Found foundFoundOn = foundOn(it.next());
                        if (foundFoundOn != null) {
                            return foundFoundOn;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately("message_log", "Can't read a message's media address", th);
        }
        return null;
    }

    static boolean kept(String str) {
        String str2;
        SharedPreferences sharedPreferences = Settings.preferences;
        if (AUDIO.equals(str)) {
            str2 = "message_log_keep_voice";
        } else {
            str2 = VIDEO.equals(str) ? "message_log_keep_videos" : "message_log_keep_photos";
        }
        return sharedPreferences != null && sharedPreferences.getBoolean(str2, false) && Settings.wouldUse("message_log");
    }

    private static Field[] fields(Class<?> cls) {
        Field[] fieldArr = FIELDS.get(cls);
        if (fieldArr != null) {
            return fieldArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            if (List.class.isAssignableFrom(field.getType())) {
                try {
                    field.setAccessible(true);
                    arrayList.add(field);
                } catch (RuntimeException e) {
                }
            }
        }
        Field[] fieldArr2 = arrayList.isEmpty() ? NONE : (Field[]) arrayList.toArray(NONE);
        FIELDS.put(cls, fieldArr2);
        return fieldArr2;
    }

    private static Found foundOn(Object obj) throws Exception {
        if (obj == null || !ATTACHMENT.equals(obj.getClass().getName())) {
            return null;
        }
        if (kept(AUDIO)) {
            Object objOnly = only(obj, AUDIO_DATA);
            String strSigned = objOnly == null ? null : signed(only(objOnly, URI));
            if (strSigned != null) {
                return new Found(strSigned, AUDIO);
            }
        }
        if (kept(VIDEO)) {
            Object objOnly2 = only(obj, VIDEO_DATA);
            String[] strArrAddressesOn = objOnly2 == null ? null : addressesOn(objOnly2);
            if (strArrAddressesOn != null) {
                return new Found(strArrAddressesOn, VIDEO);
            }
        }
        if (kept(PHOTO)) {
            Object objOnly3 = only(obj, IMAGE_DATA);
            String strLargest = objOnly3 == null ? null : largest(objOnly3);
            if (strLargest != null) {
                return new Found(strLargest, PHOTO);
            }
        }
        return null;
    }

    private static String[] addressesOn(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (URI.equals(field.getType().getName())) {
                field.setAccessible(true);
                String strSigned = signed(field.get(obj));
                if (strSigned != null && !arrayList.contains(strSigned)) {
                    arrayList.add(strSigned);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private static String signed(Object obj) {
        if (obj == null) {
            return null;
        }
        String string = obj.toString();
        if (string.startsWith("https://")) {
            return string;
        }
        return null;
    }

    private static String largest(Object obj) throws Exception {
        String strSigned;
        String str = null;
        long j = -1;
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (IMAGE_MAP.equals(field.getType().getName())) {
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if (obj2 != null) {
                    Object objOnly = only(obj2, (Class<?>) Map.class);
                    if (objOnly instanceof Map) {
                        for (Object obj3 : ((Map) objOnly).values()) {
                            if (obj3 != null && IMAGE_URL.equals(obj3.getClass().getName()) && (strSigned = signed(only(obj3, String.class.getName()))) != null) {
                                long jArea = area(obj3);
                                if (jArea > j) {
                                    str = strSigned;
                                    j = jArea;
                                }
                            }
                        }
                    }
                }
            }
        }
        return str;
    }

    private static long area(Object obj) throws Exception {
        long jMax = 1;
        int i = 0;
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field.getType() == Integer.TYPE) {
                field.setAccessible(true);
                jMax *= (long) Math.max(0, field.getInt(obj));
                i++;
            }
        }
        if (i == 0) {
            return 0L;
        }
        return jMax;
    }

    private static Object only(Object obj, String str) throws Exception {
        Object obj2 = null;
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (str.equals(field.getType().getName())) {
                if (obj2 != null) {
                    return null;
                }
                field.setAccessible(true);
                obj2 = field.get(obj);
                if (obj2 == null) {
                    return null;
                }
            }
        }
        return obj2;
    }

    private static Object only(Object obj, Class<?> cls) throws Exception {
        Object obj2 = null;
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (cls.isAssignableFrom(field.getType())) {
                if (obj2 != null) {
                    return null;
                }
                field.setAccessible(true);
                obj2 = field.get(obj);
                if (obj2 == null) {
                    return null;
                }
            }
        }
        return obj2;
    }

    static void keep(final String str, final String str2, final Found found) throws PackageManager.NameNotFoundException {
        if (str == null || str2 == null || str2.isEmpty() || found == null) {
            return;
        }
        try {
            FETCHER.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLogAttachment$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    MessageLogAttachment.keepNow(str, str2, found);
                }
            });
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately("message_log", "Can't set up a message's download", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String keepNow(String str, String str2, Found found) throws PackageManager.NameNotFoundException {
        Context context = Settings.appContext;
        if (context == null || found == null || !kept(found.kind)) {
            return PHOTO;
        }
        String strName = name(str, str2, found.kind);
        try {
            File file = MessageLogMedia.file(context, strName);
            if (file != null && file.isFile()) {
                return strName;
            }
            byte[] bArrFetch = fetch(found);
            if (bArrFetch == null || bArrFetch.length == 0 || bArrFetch.length > max(found.kind)) {
                return PHOTO;
            }
            File file2 = new File(context.getFilesDir(), "hush_message_log_media");
            if (!file2.isDirectory() && !file2.mkdirs()) {
                throw new IOException("can't make hush_message_log_media");
            }
            MessageLog.sealInto(file2, strName, bArrFetch);
            MessageLog.attachNow(str, str2, strName, found.kind);
            return strName;
        } catch (Throwable th) {
            Settings.hookFailedPrivately("message_log", "Can't keep a message's media in the log", th);
            return PHOTO;
        }
    }

    static String name(String str, String str2, String str3) {
        String str4 = str + "\u0000" + str2;
        if (!str3.isEmpty()) {
            str4 = str4 + "\u0000" + str3;
        }
        return MessageLog.digest(str4);
    }

    static int max(String str) {
        if (AUDIO.equals(str)) {
            return MAX_AUDIO_BYTES;
        }
        return VIDEO.equals(str) ? MAX_VIDEO_BYTES : MAX_PHOTO_BYTES;
    }

    static byte[] fetch(Found found) {
        String strPick = pick(found);
        if (strPick != null) {
            return download.apply(strPick);
        }
        byte[] bArr = null;
        for (String str : found.addresses) {
            byte[] bArrApply = download.apply(str);
            if (bArrApply != null && (bArr == null || bArrApply.length > bArr.length)) {
                bArr = bArrApply;
            }
        }
        return bArr;
    }

    static String pick(Found found) {
        if (found.addresses.length == 1) {
            return found.address();
        }
        String str = null;
        long j = -1;
        for (String str2 : found.addresses) {
            long jApplyAsLong = measure.applyAsLong(str2);
            if (jApplyAsLong > j) {
                str = str2;
                j = jApplyAsLong;
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long length(String str) throws Throwable {
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setRequestMethod("HEAD");
                httpURLConnection2.setInstanceFollowRedirects(true);
                httpURLConnection2.setConnectTimeout(TIMEOUT_MS);
                httpURLConnection2.setReadTimeout(TIMEOUT_MS);
                if (httpURLConnection2.getResponseCode() != 200) {
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return -1L;
                }
                long contentLengthLong = httpURLConnection2.getContentLengthLong();
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return contentLengthLong;
            } catch (Exception e) {
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return -1L;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Exception e2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] get(String str) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Throwable th2;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setConnectTimeout(TIMEOUT_MS);
                httpURLConnection.setReadTimeout(TIMEOUT_MS);
                if (httpURLConnection.getResponseCode() != 200) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
                if (httpURLConnection.getContentLength() > MAX_VIDEO_BYTES) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[16384];
                        do {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                return byteArray;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        } while (byteArrayOutputStream.size() <= MAX_VIDEO_BYTES);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th = th4;
                                if (th2 == null) {
                                    throw th;
                                }
                                if (th2 != th) {
                                    th2.addSuppressed(th);
                                }
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th2 = null;
                }
            } catch (Exception e) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return null;
            } catch (Throwable th6) {
                th = th6;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Exception e2) {
            httpURLConnection = null;
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
        }
    }
}
