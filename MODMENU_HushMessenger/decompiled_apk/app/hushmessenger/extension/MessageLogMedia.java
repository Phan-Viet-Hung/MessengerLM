package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageLogMedia {
    static final String DIR = "hush_message_log_media";
    static final int MAX_ANY_BYTES = 16777216;
    static final int MAX_BYTES = 1048576;
    static final long MAX_TOTAL_BYTES = 33554432;
    private static final Pattern NAME = Pattern.compile("[0-9a-f]{64}");
    private static final int SEAL_BYTES = 28;

    private MessageLogMedia() {
    }

    static File file(Context context, String str) {
        if (str == null || !NAME.matcher(str).matches()) {
            return null;
        }
        return new File(new File(context.getFilesDir(), DIR), str);
    }

    static String keep(Context context, String str, String str2, Uri uri, String str3) throws PackageManager.NameNotFoundException {
        if (context == null || uri == null || str3 == null || !str3.startsWith("image/") || str2 == null || str2.isEmpty()) {
            return "";
        }
        String strDigest = MessageLog.digest(str + "\u0000" + str2);
        Throwable th = null;
        try {
            try {
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    try {
                        byte[] upTo = readUpTo(inputStreamOpenInputStream, MAX_BYTES);
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        if (upTo != null && upTo.length != 0) {
                            File file = new File(context.getFilesDir(), DIR);
                            if (!file.isDirectory() && !file.mkdirs()) {
                                throw new IOException("can't make hush_message_log_media");
                            }
                            MessageLog.sealInto(file, strDigest, upTo);
                            return strDigest;
                        }
                        return "";
                    } catch (Throwable th2) {
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        throw th2;
                    }
                }
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return "";
            } catch (Throwable th3) {
                if (0 == 0) {
                    throw th3;
                }
                if (null != th3) {
                    th.addSuppressed(th3);
                }
                throw null;
            }
        } catch (Exception e) {
            Settings.hookFailedPrivately("message_log", "Can't keep a photo in the message log", e);
            return "";
        }
    }

    static byte[] open(Context context, String str) throws Exception {
        File file = file(context, str);
        if (file == null) {
            return null;
        }
        return MessageLog.open(file, 16777244L);
    }

    static Bitmap picture(Context context, String str, int i) throws Exception {
        byte[] bArrOpen = open(context, str);
        if (bArrOpen == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArrOpen, 0, bArrOpen.length, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            return null;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = 1;
        while (i > 0 && options.outWidth / (options2.inSampleSize * 2) >= i) {
            options2.inSampleSize *= 2;
        }
        return BitmapFactory.decodeByteArray(bArrOpen, 0, bArrOpen.length, options2);
    }

    private static byte[] readUpTo(InputStream inputStream, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        do {
            int i2 = inputStream.read(bArr);
            if (i2 != -1) {
                byteArrayOutputStream.write(bArr, 0, i2);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        } while (byteArrayOutputStream.size() <= i);
        return null;
    }

    static void tidy(Context context, List<MessageLog.Entry> list) throws PackageManager.NameNotFoundException {
        File file;
        File file2 = new File(context.getFilesDir(), DIR);
        String[] list2 = file2.list();
        if (list2 == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        long length = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            String str = list.get(size).media;
            if (!str.isEmpty() && !hashSet.contains(str) && (file = file(context, str)) != null && file.isFile()) {
                length += file.length();
                if (length > MAX_TOTAL_BYTES) {
                    break;
                } else {
                    hashSet.add(str);
                }
            }
        }
        for (String str2 : list2) {
            if (!hashSet.contains(str2)) {
                File file3 = new File(file2, str2);
                if (!file3.delete() && file3.exists()) {
                    Settings.hookFailedPrivately("message_log", "Can't delete a photo from the message log", new IOException("delete failed: " + str2));
                }
            }
        }
        if (hashSet.isEmpty() && !file2.delete() && file2.exists()) {
            Settings.hookFailedPrivately("message_log", "Can't delete the message log's photos", new IOException("delete failed: hush_message_log_media"));
        }
    }

    static boolean deleteAll(Context context) throws PackageManager.NameNotFoundException {
        File file = new File(context.getFilesDir(), DIR);
        String[] list = file.list();
        boolean zDelete = true;
        if (list != null) {
            for (String str : list) {
                zDelete &= new File(file, str).delete();
            }
        }
        if (file.exists()) {
            zDelete &= file.delete();
        }
        if (!zDelete) {
            Settings.hookFailedPrivately("message_log", "Can't delete the message log's photos", new IOException("delete failed: hush_message_log_media"));
        }
        return zDelete;
    }

    static Map<String, byte[]> openAll(Context context, List<MessageLog.Entry> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (MessageLog.Entry entry : new ArrayList(list)) {
            if (!entry.media.isEmpty() && !linkedHashMap.containsKey(entry.media)) {
                try {
                    byte[] bArrOpen = open(context, entry.media);
                    if (bArrOpen != null) {
                        linkedHashMap.put(entry.media, bArrOpen);
                    }
                } catch (Exception e) {
                }
            }
        }
        return linkedHashMap;
    }

    static void restore(Context context, Map<String, byte[]> map) throws Exception {
        if (map.isEmpty()) {
            return;
        }
        File file = new File(context.getFilesDir(), DIR);
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IOException("can't make hush_message_log_media");
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            if (file(context, entry.getKey()) != null) {
                MessageLog.sealInto(file, entry.getKey(), entry.getValue());
            }
        }
    }
}
