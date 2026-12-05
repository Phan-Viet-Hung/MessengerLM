package app.hushmessenger.extension;

import android.app.Notification;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.service.notification.StatusBarNotification;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class MessageLog {
    static final long DAY_MS = 86400000;
    static final long DUPLICATE_WINDOW_MS = 60000;
    static final long EXPIRY_DELAY_MS = 30000;
    static final long EXPIRY_PERIOD_MS = 21600000;
    private static final long FUTURE_SLACK_MS = 86400000;
    private static final int IV_BYTES = 12;
    private static final String KEEP_BEFORE = "message_log_keep_before";
    private static final String KEEP_CHANGED = "message_log_keep_changed";
    static final String KEEP_DAYS = "message_log_keep_days";
    static final long KEEP_GRACE_MS = 600000;
    static final String KEEP_PHOTOS = "message_log_keep_photos";
    static final String KEEP_VIDEOS = "message_log_keep_videos";
    static final String KEEP_VOICE = "message_log_keep_voice";
    static final String KEY = "message_log";
    static final String KEY_ALIAS = "hushmessenger_message_log";
    static final long MAX_AGE_MS = 2592000000L;
    static final int MAX_ENTRIES = 20000;
    static final long MAX_FILE_BYTES = 8388608;
    static final int MAX_ID_CHARS = 256;
    static final int MAX_NAMES = 1000;
    static final int MAX_NAME_CHARS = 200;
    private static final int MAX_NOTED = 50;
    static final int MAX_PLAIN_BYTES = 4194304;
    static final int MAX_QUEUED = 500;
    static final int MAX_TEXT_CHARS = 8000;
    static final int MAX_THREAD_CHARS = 256;
    static final long NAME_DELAY_MS = 2000;
    private static final String NO_PICTURE = "-";
    static final long RETRY_MAX_MS = 1800000;
    static final long RETRY_MS = 30000;
    static final String SAVE_EXPIRING = "message_log_save_expiring";
    private static final int TAG_BITS = 128;
    private static boolean drainScheduled;
    private static int failedWrites;
    static boolean repairedOnRead;
    private static boolean retryScheduled;
    static volatile Vault vault;
    static final int[] KEEP_CHOICES = {30, 90, 365, 0};
    private static final ScheduledExecutorService WRITER = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda5
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return MessageLog.lambda$0(runnable);
        }
    });
    private static final AtomicBoolean EXPIRY_SCHEDULED = new AtomicBoolean();
    private static final Object LOCK = new Object();
    private static final ArrayDeque<Entry> PENDING = new ArrayDeque<>();
    static LongConsumer retryLater = new LongConsumer() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda6
        @Override // java.util.function.LongConsumer
        public final void accept(long j) {
            MessageLog.WRITER.schedule(new Runnable() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MessageLog.retry();
                }
            }, j, TimeUnit.MILLISECONDS);
        }
    };
    private static final LinkedHashMap<String, Long> RECENT = new LinkedHashMap<>();
    static final LinkedHashMap<String, String[]> NOTED = new LinkedHashMap<>();
    private static final LinkedHashMap<String, MessageLogFaces.Found> NOTED_FACES = new LinkedHashMap<>();
    static final String FILE = "hush_message_log.bin";
    static final String DAMAGED = "hush_message_log.bin.damaged";
    static final String NAMES = "hush_message_log_names.bin";
    private static final String[] FILES = {FILE, "hush_message_log.bin.tmp", DAMAGED, NAMES, "hush_message_log_names.bin.tmp", "hush_message_log_media", "hush_message_log_faces"};

    interface Vault {
        void forget() throws Exception;

        byte[] open(byte[] bArr) throws Exception;

        byte[] seal(byte[] bArr) throws Exception;
    }

    private MessageLog() {
    }

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMMessageLog");
        thread.setDaemon(true);
        return thread;
    }

    public static final class Entry {
        public final boolean attachment;
        public final String chat;
        final String id;
        final String media;
        public final String mediaType;
        public final String sender;
        public final String text;
        public final String thread;
        public final long time;
        public final boolean unsent;

        Entry(long j, String str, String str2) {
            this(j, str, str2, "", "");
        }

        Entry(long j, String str, String str2, String str3, String str4) {
            this(j, str, str2, str3, str4, "");
        }

        Entry(long j, String str, String str2, String str3, String str4, String str5) {
            this(j, str, str2, str3, str4, str5, false);
        }

        Entry(long j, String str, String str2, String str3, String str4, String str5, boolean z) {
            this(j, str, str2, str3, str4, str5, z, false, "");
        }

        Entry(long j, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, String str6) {
            this(j, str, str2, str3, str4, str5, z, z2, str6, "");
        }

        Entry(long j, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, String str6, String str7) {
            this.time = j;
            this.thread = str;
            this.text = str2;
            this.sender = str3 == null ? "" : str3;
            this.chat = str4 == null ? "" : str4;
            this.id = str5 == null ? "" : str5;
            this.unsent = z;
            this.attachment = z2;
            this.media = str6 == null ? "" : str6;
            this.mediaType = str7 == null ? "" : str7;
        }

        Entry markedUnsent() {
            return new Entry(this.time, this.thread, this.text, this.sender, this.chat, this.id, true, this.attachment, this.media, this.mediaType);
        }

        Entry withMedia(String str, String str2) {
            return new Entry(this.time, this.thread, this.text, this.sender, this.chat, this.id, this.unsent, this.attachment, str, str2);
        }
    }

    static Vault vault() {
        Vault vault2 = vault;
        if (vault2 == null) {
            synchronized (LOCK) {
                if (vault == null) {
                    vault = new KeystoreVault();
                }
                vault2 = vault;
            }
        }
        return vault2;
    }

    static void record(String str, String str2, String str3) {
        if (queue(str, str2, str3)) {
            WRITER.schedule(new Runnable() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MessageLog.drain();
                }
            }, NAME_DELAY_MS, TimeUnit.MILLISECONDS);
        }
    }

    static void record(String str, String str2, String str3, MessageLogAttachment.Found found) {
        record(str, str2, str3);
        if (found != null && str3 != null && !str3.isEmpty()) {
            if (str2 == null) {
                str2 = "";
            }
            MessageLogAttachment.keep(clip(str2, 256), clip(str3, 256), found);
        }
    }

    static void storeNow(String str, String str2, String str3) {
        queue(str, str2, str3);
        drain();
    }

    static void storeNow(String str, String str2) {
        storeNow(str, str2, null);
    }

    static boolean queue(String str, String str2) {
        return queue(str, str2, null);
    }

    static boolean queue(String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str2 == null) {
            str2 = "";
        }
        String strClip = clip(str2, 256);
        String strClip2 = str == null ? "" : clip(str, MAX_TEXT_CHARS);
        if (str3 == null) {
            str3 = "";
        }
        Entry entry = new Entry(jCurrentTimeMillis, strClip, strClip2, "", "", clip(str3, 256), false, str == null, "");
        synchronized (PENDING) {
            if (repeated(entry.thread, entry.id, entry.text, jCurrentTimeMillis)) {
                return false;
            }
            if (PENDING.size() >= MAX_QUEUED) {
                PENDING.removeFirst();
            }
            PENDING.addLast(entry);
            if (drainScheduled) {
                return false;
            }
            drainScheduled = true;
            return true;
        }
    }

    static boolean repeated(String str, String str2, String str3, final long j) {
        boolean z = (str2 == null || str2.isEmpty()) ? false : true;
        String strDigest = str3 == null ? "" : digest(str3);
        String str4 = str + "\u0001" + strDigest;
        String str5 = str + "\u0002" + strDigest + "\u0003";
        synchronized (PENDING) {
            RECENT.values().removeIf(new Predicate() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda8
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return MessageLog.lambda$4(j, (Long) obj);
                }
            });
            if (z) {
                String str6 = str + "\u0000" + str2;
                if (RECENT.containsKey(str6)) {
                    RECENT.remove(str5 + str2);
                    return true;
                }
                remember(str6, j);
                if (RECENT.remove(str4) != null) {
                    return true;
                }
                remember(str5 + str2, j);
                return false;
            }
            if (RECENT.remove(str4) != null) {
                return true;
            }
            Iterator<String> it = RECENT.keySet().iterator();
            while (it.hasNext()) {
                if (it.next().startsWith(str5)) {
                    it.remove();
                    return true;
                }
            }
            remember(str4, j);
            return false;
        }
    }

    static /* synthetic */ boolean lambda$4(long j, Long l) {
        return j - l.longValue() > DUPLICATE_WINDOW_MS || l.longValue() > j;
    }

    static String digest(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                messageDigest.update((byte) (cCharAt >> '\b'));
                messageDigest.update((byte) cCharAt);
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                sb.append(Character.forDigit((b >> 4) & 15, 16)).append(Character.forDigit(b & 15, 16));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private static void remember(String str, long j) {
        RECENT.put(str, Long.valueOf(j));
        while (RECENT.size() > MAX_NAMES) {
            Iterator<String> it = RECENT.keySet().iterator();
            it.next();
            it.remove();
        }
    }

    static void forgetCaptures() {
        synchronized (PENDING) {
            RECENT.clear();
        }
        synchronized (NOTED) {
            NOTED.clear();
            NOTED_FACES.clear();
        }
    }

    static void noteNames(String str, String str2, String str3, Notification notification) {
        if (str == null || str2 == null || str2.isEmpty() || str3 == null || notification == null || !Settings.wouldUse(KEY)) {
            return;
        }
        String strSender = ChatNotifications.sender(notification, str3, str);
        note(str, str2, strSender, ChatNotifications.conversation(notification), MessageLogFaces.find(notification, str, strSender));
    }

    static void noteSender(String str, String str2, String str3) {
        if (str == null || str2 == null || str2.isEmpty() || str3 == null || str3.isEmpty() || !Settings.wouldUse(KEY)) {
            return;
        }
        note(str, str2, str3, null, null);
    }

    private static void note(String str, String str2, String str3, String str4, MessageLogFaces.Found found) {
        if (str3 == null && str4 == null) {
            return;
        }
        String str5 = clip(str, 256) + "\u0000" + clip(str2, 256);
        synchronized (NOTED) {
            NOTED.put(str5, new String[]{str3, str4});
            while (NOTED.size() > MAX_NOTED) {
                Iterator<Map.Entry<String, String[]>> it = NOTED.entrySet().iterator();
                it.next();
                it.remove();
            }
            NOTED_FACES.remove(str5);
            if (found != null) {
                NOTED_FACES.put(str5, found);
            }
            NOTED_FACES.keySet().retainAll(NOTED.keySet());
        }
    }

    static void markUnsent(String str) {
        String[] strArrShowing;
        final String strClip;
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            strArrShowing = ChatNotifications.showing(Settings.appContext, str);
        } catch (RuntimeException e) {
            strArrShowing = null;
        }
        if (strArrShowing == null) {
            strClip = null;
        } else {
            strClip = clip(strArrShowing[0], 256);
        }
        final String strClip2 = strArrShowing != null ? clip(strArrShowing[1], MAX_TEXT_CHARS) : null;
        final String strClip3 = clip(str, 256);
        WRITER.execute(new Runnable() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                MessageLog.markNow(strClip3, strClip, strClip2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean markNow(String str, String str2, String str3) {
        synchronized (LOCK) {
            synchronized (PENDING) {
                ArrayList arrayList = new ArrayList(PENDING);
                Boolean boolMarkIn = markIn(arrayList, str, str2, str3);
                if (boolMarkIn != null) {
                    PENDING.clear();
                    PENDING.addAll(arrayList);
                    return boolMarkIn.booleanValue();
                }
                Context context = Settings.appContext;
                if (context == null) {
                    return false;
                }
                try {
                    List<Entry> listLoad = load(context);
                    if (!Boolean.TRUE.equals(markIn(listLoad, str, str2, str3))) {
                        return false;
                    }
                    save(context, listLoad);
                    Settings.activeAt.put(KEY, Long.valueOf(System.currentTimeMillis()));
                    return true;
                } catch (Throwable th) {
                    Settings.hookFailedPrivately(KEY, "Can't mark an unsent message in the log", th);
                    return false;
                }
            }
        }
    }

    private static Boolean markIn(List<Entry> list, String str, String str2, String str3) {
        int i = -1;
        for (int size = list.size() - 1; size >= 0 && i < 0; size--) {
            if (str.equals(list.get(size).id)) {
                i = size;
            }
        }
        for (int size2 = list.size() - 1; size2 >= 0 && i < 0 && str2 != null && str3 != null; size2--) {
            Entry entry = list.get(size2);
            if (str2.equals(entry.thread) && str3.equals(entry.text)) {
                i = size2;
            }
        }
        if (i < 0) {
            return null;
        }
        if (list.get(i).unsent) {
            return false;
        }
        list.set(i, list.get(i).markedUnsent());
        return true;
    }

    static boolean attachNow(String str, String str2, String str3, String str4) {
        if (str == null || str2 == null || str2.isEmpty() || str3 == null || str3.isEmpty()) {
            return false;
        }
        synchronized (LOCK) {
            synchronized (PENDING) {
                ArrayList arrayList = new ArrayList(PENDING);
                if (attachIn(arrayList, str, str2, str3, str4)) {
                    PENDING.clear();
                    PENDING.addAll(arrayList);
                    return true;
                }
                Context context = Settings.appContext;
                if (context == null) {
                    return false;
                }
                try {
                    List<Entry> listLoad = load(context);
                    if (!attachIn(listLoad, str, str2, str3, str4)) {
                        return false;
                    }
                    save(context, listLoad);
                    Settings.activeAt.put(KEY, Long.valueOf(System.currentTimeMillis()));
                    return true;
                } catch (Throwable th) {
                    Settings.hookFailedPrivately(KEY, "Can't keep a voice message with its entry", th);
                    return false;
                }
            }
        }
    }

    private static boolean attachIn(List<Entry> list, String str, String str2, String str3, String str4) {
        for (int size = list.size() - 1; size >= 0; size--) {
            Entry entry = list.get(size);
            if (str2.equals(entry.id) && str.equals(entry.thread)) {
                if (!entry.attachment || !entry.media.isEmpty()) {
                    return false;
                }
                list.set(size, entry.withMedia(str3, str4));
                return true;
            }
        }
        return false;
    }

    static void drain() {
        ArrayList arrayList;
        long jMin;
        synchronized (LOCK) {
            synchronized (PENDING) {
                arrayList = new ArrayList(PENDING);
                PENDING.clear();
                drainScheduled = false;
            }
            if (arrayList.isEmpty()) {
                return;
            }
            if (Settings.wouldUse(KEY)) {
                Context context = Settings.appContext;
                if (context == null) {
                    return;
                }
                try {
                    List<Entry> listLoad = load(context);
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(named(context, (Entry) it.next()));
                    }
                    try {
                        listLoad.addAll(arrayList2);
                        expire(context, listLoad, System.currentTimeMillis());
                        save(context, listLoad);
                        synchronized (PENDING) {
                            failedWrites = 0;
                        }
                        Settings.activeAt.put(KEY, Long.valueOf(System.currentTimeMillis()));
                    } catch (Throwable th) {
                        th = th;
                        arrayList = arrayList2;
                        synchronized (PENDING) {
                            for (int size = arrayList.size() - 1; size >= 0; size--) {
                                PENDING.addFirst((Entry) arrayList.get(size));
                            }
                            while (PENDING.size() > MAX_QUEUED) {
                                PENDING.removeFirst();
                            }
                            if (retryScheduled) {
                                jMin = 0;
                            } else {
                                retryScheduled = true;
                                jMin = Math.min(RETRY_MAX_MS, 30000 << Math.min(failedWrites, 6));
                                failedWrites++;
                            }
                        }
                        Settings.hookFailedPrivately(KEY, "Can't keep the message log", th);
                        if (jMin > 0) {
                            try {
                                retryLater.accept(jMin);
                            } catch (RuntimeException e) {
                                synchronized (PENDING) {
                                    retryScheduled = false;
                                    Settings.hookFailedPrivately(KEY, "Can't set up another try of the message log", e);
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
    }

    static void retry() {
        synchronized (PENDING) {
            retryScheduled = false;
        }
        drain();
    }

    static Entry named(Context context, Entry entry) throws PackageManager.NameNotFoundException {
        String[] strArrRemove;
        MessageLogFaces.Found foundFind;
        String strSender;
        String str;
        String str2;
        String str3;
        if (!entry.sender.isEmpty()) {
            return entry;
        }
        ChatNotifications.Line line = null;
        if (entry.id.isEmpty()) {
            strArrRemove = null;
        } else {
            synchronized (NOTED) {
                strArrRemove = NOTED.remove(entry.thread + "\u0000" + entry.id);
            }
        }
        if (entry.id.isEmpty()) {
            foundFind = null;
        } else {
            synchronized (NOTED) {
                foundFind = NOTED_FACES.remove(entry.thread + "\u0000" + entry.id);
            }
        }
        try {
            String strClip = entry.text;
            String strKeep = entry.media;
            if (entry.attachment && strArrRemove == null) {
                line = ChatNotifications.line(context, entry.id);
            }
            if (strArrRemove != null) {
                strSender = strArrRemove[0];
                str = strArrRemove[1];
                str2 = strClip;
                str3 = strKeep;
            } else if (line != null) {
                if (strClip.isEmpty() && line.text != null) {
                    strClip = clip(line.text, MAX_TEXT_CHARS);
                }
                String strSender2 = line.sender != null ? line.sender : ChatNotifications.sender(line.shown.getNotification(), strClip, entry.thread);
                String strConversation = ChatNotifications.conversation(line.shown.getNotification());
                if (strKeep.isEmpty()) {
                    strKeep = MessageLogMedia.keep(context, entry.thread, entry.id, line.data, line.type);
                }
                MessageLogFaces.Found foundFind2 = MessageLogFaces.find(line.shown.getNotification(), entry.thread, strSender2);
                strSender = strSender2;
                str = strConversation;
                foundFind = foundFind2;
                str2 = strClip;
                str3 = strKeep;
            } else {
                StatusBarNotification statusBarNotificationFind = ChatNotifications.find(context, entry.thread);
                if (statusBarNotificationFind == null) {
                    return entry;
                }
                strSender = ChatNotifications.sender(statusBarNotificationFind.getNotification(), entry.text, entry.thread);
                String strConversation2 = ChatNotifications.conversation(statusBarNotificationFind.getNotification());
                foundFind = MessageLogFaces.find(statusBarNotificationFind.getNotification(), entry.thread, strSender);
                str = strConversation2;
                str2 = strClip;
                str3 = strKeep;
            }
            MessageLogFaces.keep(context, entry.thread, clip(strSender == null ? "" : strSender, MAX_NAME_CHARS), foundFind);
            if (strSender == null && str == null && str2.equals(entry.text) && str3.equals(entry.media)) {
                return entry;
            }
            long j = entry.time;
            String str4 = entry.thread;
            String strClip2 = clip(strSender == null ? "" : strSender, MAX_NAME_CHARS);
            if (str == null || str.equals(strSender)) {
                str = "";
            }
            return new Entry(j, str4, str2, strClip2, clip(str, MAX_NAME_CHARS), entry.id, entry.unsent, entry.attachment, str3, str3.equals(entry.media) ? entry.mediaType : "");
        } catch (RuntimeException e) {
            return entry;
        }
    }

    static List<Entry> entries() {
        return loadResult().entries;
    }

    static final class LoadResult {
        final List<Entry> entries;
        final boolean failed;
        final Map<String, String> names;
        final boolean setAside;

        LoadResult(List<Entry> list, boolean z, boolean z2) {
            this(list, z, z2, new LinkedHashMap());
        }

        LoadResult(List<Entry> list, boolean z, boolean z2, Map<String, String> map) {
            this.entries = list;
            this.failed = z;
            this.setAside = z2;
            this.names = map;
        }
    }

    static LoadResult loadResult() {
        LoadResult loadResult;
        Context context = Settings.appContext;
        if (context == null) {
            return new LoadResult(new ArrayList(), true, false);
        }
        try {
            synchronized (LOCK) {
                List<Entry> listLoad = load(context);
                if (expire(context, listLoad, System.currentTimeMillis()) || repairedOnRead) {
                    save(context, listLoad);
                }
                ArrayList arrayList = new ArrayList(listLoad.size());
                for (int size = listLoad.size() - 1; size >= 0; size--) {
                    arrayList.add(listLoad.get(size));
                }
                loadResult = new LoadResult(arrayList, false, new File(context.getFilesDir(), DAMAGED).exists(), loadNames(context));
            }
            return loadResult;
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't read the message log", th);
            return new LoadResult(new ArrayList(), true, false);
        }
    }

    private static Map<String, String> loadNames(Context context) throws PackageManager.NameNotFoundException {
        File file = new File(context.getFilesDir(), NAMES);
        try {
            return readNames(file);
        } catch (Damaged e) {
            if (!file.delete()) {
                Settings.hookFailedPrivately(KEY, "Can't delete chat names it can't read", e);
            }
            return new LinkedHashMap();
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't read the chat names", th);
            return new LinkedHashMap();
        }
    }

    static Map<String, String> readNames(File file) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : openText(file).split("\n", -1)) {
            String[] strArrSplit = str.split("\t", -1);
            if (strArrSplit.length >= 2 && !strArrSplit[0].isEmpty() && !strArrSplit[1].isEmpty()) {
                linkedHashMap.put(clip(unescape(strArrSplit[0]), 256), clip(unescape(strArrSplit[1]), MAX_NAME_CHARS));
            }
        }
        return linkedHashMap;
    }

    private static void saveNames(Context context, Map<String, String> map) throws Exception {
        File filesDir = context.getFilesDir();
        if (map.isEmpty()) {
            File file = new File(filesDir, NAMES);
            if (file.exists() && !file.delete()) {
                throw new IOException("delete failed: hush_message_log_names.bin");
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(escape(entry.getKey())).append('\t').append(escape(entry.getValue())).append('\n');
        }
        sealInto(filesDir, NAMES, sb.toString().getBytes(StandardCharsets.UTF_8));
    }

    static boolean rename(String str, String str2) {
        Context context = Settings.appContext;
        if (context == null || str == null || str.isEmpty()) {
            return false;
        }
        String strCleanName = cleanName(str2);
        synchronized (LOCK) {
            try {
                Map<String, String> mapLoadNames = loadNames(context);
                String strClip = clip(str, 256);
                mapLoadNames.remove(strClip);
                if (!strCleanName.isEmpty()) {
                    mapLoadNames.put(strClip, strCleanName);
                }
                while (mapLoadNames.size() > MAX_NAMES) {
                    Iterator<String> it = mapLoadNames.keySet().iterator();
                    it.next();
                    it.remove();
                }
                saveNames(context, mapLoadNames);
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't save a chat name", th);
                return false;
            }
        }
        return true;
    }

    static String cleanName(String str) {
        return str == null ? "" : clip(str.replace('\n', ' ').replace('\r', ' ').replace('\t', ' ').trim(), MAX_NAME_CHARS);
    }

    static long keepMs(long j) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null) {
            return MAX_AGE_MS;
        }
        int iKeepDays = keepDays(sharedPreferences.getInt(KEEP_DAYS, 30));
        long j2 = sharedPreferences.getLong(KEEP_CHANGED, 0L);
        if (j2 > 0 && j >= j2 && j - j2 < KEEP_GRACE_MS) {
            iKeepDays = longer(iKeepDays, keepDays(sharedPreferences.getInt(KEEP_BEFORE, iKeepDays)));
        }
        if (iKeepDays == 0) {
            return 0L;
        }
        return ((long) iKeepDays) * 86400000;
    }

    static int keepDays(int i) {
        for (int i2 : KEEP_CHOICES) {
            if (i2 == i) {
                return i;
            }
        }
        return 30;
    }

    private static int longer(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        return Math.max(i, i2);
    }

    static void keepFor(int i, long j) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null) {
            return;
        }
        long jKeepMs = keepMs(j);
        sharedPreferences.edit().putInt(KEEP_DAYS, keepDays(i)).putInt(KEEP_BEFORE, jKeepMs == 0 ? 0 : (int) (jKeepMs / 86400000)).putLong(KEEP_CHANGED, j).apply();
    }

    static int keepDays() {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null) {
            return 30;
        }
        return keepDays(sharedPreferences.getInt(KEEP_DAYS, 30));
    }

    static boolean removeSetAside() {
        Context context = Settings.appContext;
        if (context == null) {
            return false;
        }
        synchronized (LOCK) {
            File file = new File(context.getFilesDir(), DAMAGED);
            if (file.exists() && !file.delete()) {
                Settings.hookFailedPrivately(KEY, "Can't delete the set-aside message log", new IOException("delete failed: hush_message_log.bin.damaged"));
                return false;
            }
            return true;
        }
    }

    static void scheduleExpiry() {
        if (EXPIRY_SCHEDULED.compareAndSet(false, true)) {
            WRITER.scheduleWithFixedDelay(new Runnable() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    MessageLog.expireNow();
                }
            }, 30000L, EXPIRY_PERIOD_MS, TimeUnit.MILLISECONDS);
        }
    }

    static void expireNow() throws PackageManager.NameNotFoundException {
        Context context = Settings.appContext;
        if (context == null) {
            return;
        }
        try {
            synchronized (LOCK) {
                if (new File(context.getFilesDir(), FILE).exists()) {
                    List<Entry> listLoad = load(context);
                    if (expire(context, listLoad, System.currentTimeMillis()) || repairedOnRead) {
                        save(context, listLoad);
                    }
                }
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't expire old messages in the log", th);
        }
    }

    static Future<?> dropLeftovers(Context context) {
        for (String str : FILES) {
            if (new File(context.getFilesDir(), str).exists()) {
                return WRITER.submit(new Runnable() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        MessageLog.clear();
                    }
                });
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean clear() {
        return clear(null);
    }

    private static boolean clear(List<Entry> list) {
        Context context = Settings.appContext;
        boolean z = false;
        boolean z2 = context != null;
        synchronized (LOCK) {
            synchronized (PENDING) {
                if (list != null) {
                    list.addAll(PENDING);
                }
                PENDING.clear();
            }
            synchronized (NOTED) {
                NOTED.clear();
                NOTED_FACES.clear();
            }
            if (context != null) {
                if (!MessageLogMedia.deleteAll(context)) {
                    z2 = false;
                }
                if (!MessageLogFaces.deleteAll(context)) {
                    z2 = false;
                }
                for (String str : FILES) {
                    File file = new File(context.getFilesDir(), str);
                    if (file.exists() && !file.delete()) {
                        Settings.hookFailedPrivately(KEY, "Can't delete the message log", new IOException("delete failed: " + str));
                        z2 = false;
                    }
                }
            }
            try {
                vault().forget();
                z = z2;
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't drop the message log key", th);
            }
        }
        return z;
    }

    static final class Cleared {
        final boolean cleared;
        final Map<String, byte[]> faces;
        final Map<String, String> names;
        final Map<String, byte[]> pictures;
        final List<Entry> removed;

        Cleared(boolean z, List<Entry> list) {
            this(z, list, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap());
        }

        Cleared(boolean z, List<Entry> list, Map<String, String> map, Map<String, byte[]> map2, Map<String, byte[]> map3) {
            this.cleared = z;
            this.removed = list;
            this.names = map;
            this.pictures = map2;
            this.faces = map3;
        }
    }

    static Cleared clearForUndo() {
        Cleared cleared;
        Context context = Settings.appContext;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        synchronized (LOCK) {
            if (context != null) {
                try {
                    arrayList.addAll(read(new File(context.getFilesDir(), FILE)));
                    linkedHashMap.putAll(loadNames(context));
                    linkedHashMap2.putAll(MessageLogMedia.openAll(context, arrayList));
                    linkedHashMap3.putAll(MessageLogFaces.openAll(context));
                } catch (Throwable th) {
                    return new Cleared(clear(), new ArrayList());
                }
            }
            cleared = new Cleared(clear(arrayList), arrayList, linkedHashMap, linkedHashMap2, linkedHashMap3);
        }
        return cleared;
    }

    static boolean restore(List<Entry> list) {
        return restore(new Cleared(true, list));
    }

    static boolean restore(Cleared cleared) {
        Context context = Settings.appContext;
        if (context == null) {
            return false;
        }
        synchronized (LOCK) {
            try {
                MessageLogMedia.restore(context, cleared.pictures);
                MessageLogFaces.restore(context, cleared.faces);
                LinkedHashMap linkedHashMap = new LinkedHashMap(cleared.names);
                linkedHashMap.putAll(loadNames(context));
                if (!linkedHashMap.isEmpty()) {
                    saveNames(context, linkedHashMap);
                }
                ArrayList arrayList = new ArrayList(cleared.removed);
                arrayList.addAll(load(context));
                expire(context, arrayList, System.currentTimeMillis());
                save(context, arrayList);
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't put the message log back", th);
                return false;
            }
        }
        return true;
    }

    static boolean prune(List<Entry> list, long j) {
        int size = list.size();
        long jKeepMs = keepMs(j);
        if (jKeepMs > 0) {
            final long j2 = j - jKeepMs;
            list.removeIf(new Predicate() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda3
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return MessageLog.lambda$8(j2, (MessageLog.Entry) obj);
                }
            });
        }
        trim(list);
        return list.size() != size;
    }

    static /* synthetic */ boolean lambda$8(long j, Entry entry) {
        return entry.time < j;
    }

    private static boolean trim(List<Entry> list) {
        int i;
        int size = list.size() - 1;
        long length = 0;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            length += (long) line(list.get(size)).getBytes(StandardCharsets.UTF_8).length;
            if (length <= 4194304 && list.size() - size <= MAX_ENTRIES) {
                size--;
            } else {
                i = size + 1;
                break;
            }
        }
        if (i > 0) {
            list.subList(0, i).clear();
        }
        return i > 0;
    }

    private static boolean expire(Context context, List<Entry> list, long j) throws PackageManager.NameNotFoundException {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (Build.VERSION.SDK_INT < 29 || sharedPreferences == null || !sharedPreferences.getBoolean(SAVE_EXPIRING, false)) {
            return prune(list, j);
        }
        ArrayList arrayList = new ArrayList(list);
        if (!prune(arrayList, j)) {
            return false;
        }
        final Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.addAll(arrayList);
        ArrayList arrayList2 = new ArrayList(list);
        setNewSetFromMap.getClass();
        arrayList2.removeIf(new Predicate() { // from class: app.hushmessenger.extension.MessageLog$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return setNewSetFromMap.contains((MessageLog.Entry) obj);
            }
        });
        try {
            MessageLogExport.saveExpiring(context, arrayList2, loadNames(context), j);
            list.clear();
            list.addAll(arrayList);
            return true;
        } catch (IOException | RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Can't save expiring messages", e);
            return trim(list);
        }
    }

    static final class Damaged extends Exception {
        Damaged(String str, Throwable th) {
            super(str, th);
        }
    }

    private static List<Entry> load(Context context) throws Exception {
        File file = new File(context.getFilesDir(), FILE);
        try {
            return read(file);
        } catch (Damaged e) {
            File file2 = new File(context.getFilesDir(), DAMAGED);
            if (file2.exists()) {
                file2.delete();
            }
            if (!file.renameTo(file2)) {
                file.delete();
            }
            Settings.hookFailedPrivately(KEY, "Set aside a message log it can't read", e);
            return new ArrayList();
        }
    }

    static byte[] open(File file, long j) throws Exception {
        return open(file, j, vault());
    }

    static byte[] open(File file, long j, Vault vault2) throws Exception {
        if (!file.exists()) {
            return null;
        }
        if (file.length() > j) {
            throw new Damaged("too large: " + file.length(), null);
        }
        byte[] all = readAll(file, j);
        if (all.length == 0) {
            return new byte[0];
        }
        if (all.length < 28) {
            throw new Damaged("too short: " + all.length, null);
        }
        try {
            return vault2.open(all);
        } catch (AEADBadTagException e) {
            throw new Damaged("doesn't open", e);
        }
    }

    private static String openText(File file) throws Exception {
        byte[] bArrOpen = open(file, MAX_FILE_BYTES);
        return bArrOpen == null ? "" : new String(bArrOpen, StandardCharsets.UTF_8);
    }

    static List<Entry> read(File file) throws Exception {
        long j;
        ArrayList arrayList = new ArrayList();
        char c = 0;
        repairedOnRead = false;
        String strOpenText = openText(file);
        long jCurrentTimeMillis = System.currentTimeMillis() + 86400000;
        String[] strArrSplit = strOpenText.split("\n", -1);
        int length = strArrSplit.length;
        int i = 0;
        while (i < length) {
            String str = strArrSplit[i];
            if (!str.isEmpty()) {
                String[] strArrSplit2 = str.split("\t", -1);
                if (strArrSplit2.length >= 3) {
                    try {
                        long j2 = Long.parseLong(strArrSplit2[c]);
                        if (j2 <= jCurrentTimeMillis) {
                            j = j2;
                        } else {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            repairedOnRead = true;
                            j = jCurrentTimeMillis2;
                        }
                        arrayList.add(new Entry(j, clip(unescape(strArrSplit2[1]), 256), clip(unescape(strArrSplit2[2]), MAX_TEXT_CHARS), strArrSplit2.length > 3 ? clip(unescape(strArrSplit2[3]), MAX_NAME_CHARS) : "", strArrSplit2.length > 4 ? clip(unescape(strArrSplit2[4]), MAX_NAME_CHARS) : "", strArrSplit2.length > 5 ? clip(unescape(strArrSplit2[5]), 256) : "", strArrSplit2.length > 6 && "1".equals(strArrSplit2[6]), strArrSplit2.length > 7 && !strArrSplit2[7].isEmpty(), (strArrSplit2.length <= 7 || NO_PICTURE.equals(strArrSplit2[7])) ? "" : clip(unescape(strArrSplit2[7]), 256), strArrSplit2.length > 8 ? kind(strArrSplit2[8]) : ""));
                    } catch (NumberFormatException e) {
                    }
                }
            }
            i++;
            c = 0;
        }
        return arrayList;
    }

    private static String kind(String str) {
        return ("audio".equals(str) || "video".equals(str)) ? str : "";
    }

    private static void save(Context context, List<Entry> list) throws Exception {
        if (list.isEmpty()) {
            File file = new File(context.getFilesDir(), FILE);
            if (file.exists() && !file.delete()) {
                throw new IOException("delete failed: hush_message_log.bin");
            }
        } else {
            write(context, list);
        }
        MessageLogMedia.tidy(context, list);
        MessageLogFaces.tidy(context, list);
    }

    static void write(Context context, List<Entry> list) throws Exception {
        StringBuilder sb = new StringBuilder();
        Iterator<Entry> it = list.iterator();
        while (it.hasNext()) {
            sb.append(line(it.next()));
        }
        sealInto(context.getFilesDir(), FILE, sb.toString().getBytes(StandardCharsets.UTF_8));
    }

    static void sealInto(File file, String str, byte[] bArr) throws Exception {
        sealInto(file, str, bArr, vault());
    }

    static void sealInto(File file, String str, byte[] bArr, Vault vault2) throws Exception {
        byte[] bArrSeal = vault2.seal(bArr);
        File file2 = new File(file, str + ".tmp");
        Throwable th = null;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bArrSeal);
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                try {
                    Files.move(file2.toPath(), new File(file, str).toPath(), StandardCopyOption.ATOMIC_MOVE);
                } catch (IOException e) {
                    file2.delete();
                    throw e;
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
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

    private static String line(Entry entry) {
        String str = entry.time + "\t" + escape(entry.thread) + "\t" + escape(entry.text);
        if (entry.attachment) {
            return str + "\t" + escape(entry.sender) + "\t" + escape(entry.chat) + "\t" + escape(entry.id) + "\t" + (entry.unsent ? "1" : "") + "\t" + (entry.media.isEmpty() ? NO_PICTURE : escape(entry.media)) + (entry.mediaType.isEmpty() ? "" : "\t" + escape(entry.mediaType)) + "\n";
        }
        if (!entry.id.isEmpty() || entry.unsent) {
            return str + "\t" + escape(entry.sender) + "\t" + escape(entry.chat) + "\t" + escape(entry.id) + "\t" + (entry.unsent ? "1" : "") + "\n";
        }
        if (entry.sender.isEmpty() && entry.chat.isEmpty()) {
            return str + "\n";
        }
        return str + "\t" + escape(entry.sender) + "\t" + escape(entry.chat) + "\n";
    }

    static String clip(String str, int i) {
        if (str.length() <= i) {
            return str;
        }
        int i2 = i - 1;
        if (Character.isHighSurrogate(str.charAt(i2 - 1))) {
            i2--;
        }
        return str.substring(0, i2) + "…";
    }

    private static byte[] readAll(File file, long j) throws Damaged, IOException {
        Throwable th = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                do {
                    int i = fileInputStream.read(bArr);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        fileInputStream.close();
                        return byteArray;
                    }
                } while (byteArrayOutputStream.size() <= j);
                throw new Damaged("grew while reading", null);
            } catch (Throwable th2) {
                fileInputStream.close();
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

    static String escape(String str) {
        return str.replace("\\", "\\\\").replace("\n", "\\n").replace("\t", "\\t");
    }

    static String unescape(String str) {
        int i;
        StringBuilder sb = new StringBuilder(str.length());
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\\' && (i = i2 + 1) < str.length()) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == 'n') {
                    cCharAt2 = '\n';
                } else if (cCharAt2 == 't') {
                    cCharAt2 = '\t';
                }
                sb.append(cCharAt2);
                i2 = i;
            } else {
                sb.append(cCharAt);
            }
            i2++;
        }
        return sb.toString();
    }

    static final class KeystoreVault implements Vault {
        private final String alias;

        KeystoreVault() {
            this(MessageLog.KEY_ALIAS);
        }

        KeystoreVault(String str) {
            this.alias = str;
        }

        private SecretKey key() throws Exception {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyStore.Entry entry = keyStore.getEntry(this.alias, null);
            if (entry instanceof KeyStore.SecretKeyEntry) {
                return ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(this.alias, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
            return keyGenerator.generateKey();
        }

        @Override // app.hushmessenger.extension.MessageLog.Vault
        public byte[] seal(byte[] bArr) throws Exception {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, key());
            byte[] iv = cipher.getIV();
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] bArr2 = new byte[iv.length + bArrDoFinal.length];
            System.arraycopy(iv, 0, bArr2, 0, iv.length);
            System.arraycopy(bArrDoFinal, 0, bArr2, iv.length, bArrDoFinal.length);
            return bArr2;
        }

        @Override // app.hushmessenger.extension.MessageLog.Vault
        public byte[] open(byte[] bArr) throws Exception {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            byte[] bArr2 = new byte[MessageLog.IV_BYTES];
            System.arraycopy(bArr, 0, bArr2, 0, MessageLog.IV_BYTES);
            cipher.init(2, key(), new GCMParameterSpec(MessageLog.TAG_BITS, bArr2));
            return cipher.doFinal(bArr, MessageLog.IV_BYTES, bArr.length - MessageLog.IV_BYTES);
        }

        @Override // app.hushmessenger.extension.MessageLog.Vault
        public void forget() throws Exception {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(this.alias)) {
                keyStore.deleteEntry(this.alias);
            }
        }
    }
}
