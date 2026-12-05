package app.hushmessenger.extension;

import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageLogFaces {
    private static final int BACKDROP = -7697007;
    static final String CONVERSATION_ICON = "android.conversationIcon";
    static final String DIR = "hush_message_log_faces";
    static final long FRESH_MS = 86400000;
    private static final int MAX_BYTES = 262144;
    static final long MAX_TOTAL_BYTES = 4194304;
    private static final Pattern NAME = Pattern.compile("[0-9a-f]{64}");
    private static final int SEAL_BYTES = 28;
    static final int SIZE = 128;

    private MessageLogFaces() {
    }

    static String chatName(String str) {
        if (str == null) {
            str = "";
        }
        return MessageLog.digest(str);
    }

    static String senderName(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return MessageLog.digest(str + "\u0000" + str2);
    }

    static File file(Context context, String str) {
        if (context == null || str == null || !NAME.matcher(str).matches()) {
            return null;
        }
        return new File(new File(context.getFilesDir(), DIR), str);
    }

    static final class Found {
        final Icon chat;
        final Icon sender;

        Found(Icon icon, Icon icon2) {
            this.chat = icon;
            this.sender = icon2;
        }
    }

    static Found find(Notification notification, String str, String str2) {
        if (notification == null || notification.extras == null) {
            return null;
        }
        Bundle bundle = notification.extras;
        Icon iconAsIcon = asIcon(bundle.getParcelable(CONVERSATION_ICON));
        Icon iconPersonIcon = (str2 == null || str2.isEmpty()) ? null : personIcon(bundle, str2);
        if (str != null && ChatNotifications.oneToOne(str)) {
            if (iconAsIcon == null) {
                iconAsIcon = iconPersonIcon;
            }
            if (iconAsIcon == null) {
                iconAsIcon = notification.getLargeIcon();
            }
            if (iconAsIcon == null && notification.largeIcon != null) {
                iconAsIcon = Icon.createWithBitmap(notification.largeIcon);
            }
            iconPersonIcon = null;
        }
        if (iconAsIcon == null && iconPersonIcon == null) {
            return null;
        }
        return new Found(iconAsIcon, iconPersonIcon);
    }

    private static Icon asIcon(Object obj) {
        if (obj instanceof Icon) {
            return (Icon) obj;
        }
        if (obj instanceof Bitmap) {
            return Icon.createWithBitmap((Bitmap) obj);
        }
        return null;
    }

    private static Icon personIcon(Bundle bundle, String str) {
        Icon iconIconOf;
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            for (int length = parcelableArray.length - 1; length >= 0; length--) {
                if ((parcelableArray[length] instanceof Bundle) && (iconIconOf = iconOf(((Bundle) parcelableArray[length]).get("sender_person"), str)) != null) {
                    return iconIconOf;
                }
            }
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("android.people.list");
        if (parcelableArrayList != null) {
            Iterator it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                Icon iconIconOf2 = iconOf(it.next(), str);
                if (iconIconOf2 != null) {
                    return iconIconOf2;
                }
            }
            return null;
        }
        return null;
    }

    private static Icon iconOf(Object obj, String str) {
        Person person;
        CharSequence name;
        if ((obj instanceof Person) && (name = (person = (Person) obj).getName()) != null && str.contentEquals(name)) {
            return person.getIcon();
        }
        return null;
    }

    static void keep(Context context, String str, String str2, Found found) throws PackageManager.NameNotFoundException {
        if (context == null || found == null || str == null || str.isEmpty()) {
            return;
        }
        File file = new File(context.getFilesDir(), DIR);
        try {
            if (found.chat != null) {
                seal(context, file, chatName(str), found.chat);
            }
            if (found.sender == null || str2 == null || str2.isEmpty()) {
                return;
            }
            seal(context, file, senderName(str, str2), found.sender);
        } catch (Exception | OutOfMemoryError e) {
            Settings.hookFailedPrivately("message_log", "Can't keep a face in the message log", e);
        }
    }

    private static void seal(Context context, File file, String str, Icon icon) throws Exception {
        Bitmap bitmapSquare;
        File file2 = new File(file, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLastModified = file2.lastModified();
        if ((!file2.isFile() || jCurrentTimeMillis < jLastModified || jCurrentTimeMillis - jLastModified >= FRESH_MS) && (bitmapSquare = square(context, icon)) != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            boolean zCompress = bitmapSquare.compress(Bitmap.CompressFormat.JPEG, 88, byteArrayOutputStream);
            bitmapSquare.recycle();
            if (!zCompress || byteArrayOutputStream.size() == 0 || byteArrayOutputStream.size() > MAX_BYTES) {
                return;
            }
            if (!file.mkdirs() && !file.isDirectory()) {
                throw new IOException("can't make hush_message_log_faces");
            }
            MessageLog.sealInto(file, str, byteArrayOutputStream.toByteArray());
        }
    }

    static Bitmap square(Context context, Icon icon) {
        Drawable drawableLoadDrawable = icon.loadDrawable(context);
        if (drawableLoadDrawable == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(SIZE, SIZE, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(BACKDROP);
        int intrinsicWidth = drawableLoadDrawable.getIntrinsicWidth();
        int intrinsicHeight = drawableLoadDrawable.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            float f = intrinsicWidth;
            float f2 = intrinsicHeight;
            float fMax = Math.max(128.0f / f, 128.0f / f2);
            int iRound = Math.round(f * fMax);
            int iRound2 = Math.round(f2 * fMax);
            int i = (128 - iRound) / 2;
            int i2 = (128 - iRound2) / 2;
            drawableLoadDrawable.setBounds(i, i2, iRound + i, iRound2 + i2);
        } else {
            drawableLoadDrawable.setBounds(0, 0, SIZE, SIZE);
        }
        drawableLoadDrawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    static Bitmap picture(Context context, String str) throws Exception {
        File file = file(context, str);
        byte[] bArrOpen = file == null ? null : MessageLog.open(file, 262172L);
        if (bArrOpen == null || bArrOpen.length == 0) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bArrOpen, 0, bArrOpen.length);
    }

    static void tidy(Context context, List<MessageLog.Entry> list) throws PackageManager.NameNotFoundException {
        File file = new File(context.getFilesDir(), DIR);
        String[] list2 = file.list();
        if (list2 == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
        for (int size = list.size() - 1; size >= 0; size--) {
            MessageLog.Entry entry = list.get(size);
            if (hashSet.add(entry.thread + "\u0000" + entry.sender)) {
                linkedHashSet.add(chatName(entry.thread));
                if (!entry.sender.isEmpty()) {
                    linkedHashSet.add(senderName(entry.thread, entry.sender));
                }
            }
        }
        HashSet hashSet2 = new HashSet();
        long length = 0;
        for (String str : linkedHashSet) {
            File file2 = new File(file, str);
            if (file2.isFile()) {
                length += file2.length();
                if (length > MAX_TOTAL_BYTES) {
                    break;
                } else {
                    hashSet2.add(str);
                }
            }
        }
        for (String str2 : list2) {
            if (!hashSet2.contains(str2)) {
                File file3 = new File(file, str2);
                if (!file3.delete() && file3.exists()) {
                    Settings.hookFailedPrivately("message_log", "Can't delete a face from the message log", new IOException("delete failed: " + str2));
                }
            }
        }
        if (hashSet2.isEmpty() && !file.delete() && file.exists()) {
            Settings.hookFailedPrivately("message_log", "Can't delete the message log's faces", new IOException("delete failed: hush_message_log_faces"));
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
            Settings.hookFailedPrivately("message_log", "Can't delete the message log's faces", new IOException("delete failed: hush_message_log_faces"));
        }
        return zDelete;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f A[PHI: r3
      0x003f: PHI (r3v5 long) = (r3v2 long), (r3v2 long), (r3v6 long) binds: [B:13:0x0030, B:15:0x0033, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    static Map<String, byte[]> openAll(Context context) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String[] list = new File(context.getFilesDir(), DIR).list();
        if (list == null) {
            return linkedHashMap;
        }
        long length = 0;
        for (String str : list) {
            File file = file(context, str);
            if (file != null) {
                try {
                    byte[] bArrOpen = MessageLog.open(file, 262172L);
                    if (bArrOpen != null && bArrOpen.length != 0) {
                        length += (long) bArrOpen.length;
                        if (length <= MAX_TOTAL_BYTES) {
                            linkedHashMap.put(str, bArrOpen);
                        }
                    }
                } catch (Exception e) {
                }
            }
        }
        return linkedHashMap;
    }

    static void restore(Context context, Map<String, byte[]> map) throws Exception {
        if (map == null || map.isEmpty()) {
            return;
        }
        File file = new File(context.getFilesDir(), DIR);
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new IOException("can't make hush_message_log_faces");
        }
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            File file2 = file(context, entry.getKey());
            if (file2 != null && !file2.exists()) {
                MessageLog.sealInto(file, entry.getKey(), entry.getValue());
            }
        }
    }
}
