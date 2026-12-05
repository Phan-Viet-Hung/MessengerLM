package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class UnsentWords {
    static final String FILE = "hush_unsent_words.bin";
    static final String KEY_ALIAS = "hushmessenger_unsent_words";
    static final long MAX_FILE_BYTES = 1048576;
    static final int MAX_KEPT = 256;
    static final int MAX_KEY_CHARS = 256;
    static final int MAX_TEXT_CHARS = 2000;
    private static boolean dirty;
    private static Map<String, String> kept;
    private static boolean loaded;
    private static boolean saving;
    static volatile MessageLog.Vault vault;
    private static final Object LOCK = new Object();
    private static final AtomicBoolean reading = new AtomicBoolean();
    static final Executor OWN_THREAD = new Executor() { // from class: app.hushmessenger.extension.UnsentWords$$ExternalSyntheticLambda2
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            UnsentWords.onOwnThread(runnable);
        }
    };
    static volatile Executor worker = OWN_THREAD;

    private UnsentWords() {
    }

    static MessageLog.Vault vault() {
        MessageLog.Vault vault2 = vault;
        if (vault2 == null) {
            synchronized (LOCK) {
                if (vault == null) {
                    vault = new MessageLog.KeystoreVault(KEY_ALIAS);
                }
                vault2 = vault;
            }
        }
        return vault2;
    }

    static void warmUp() {
        if (reading.getAndSet(true)) {
            return;
        }
        start(new Runnable() { // from class: app.hushmessenger.extension.UnsentWords$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                UnsentWords.load();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onOwnThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "hush-unsent-words");
        thread.setPriority(1);
        thread.setDaemon(true);
        thread.start();
    }

    private static void start(Runnable runnable) throws PackageManager.NameNotFoundException {
        try {
            worker.execute(runnable);
        } catch (Throwable th) {
            Settings.hookFailedPrivately("keep_unsent", "Can't keep unsent messages past a restart", th);
        }
    }

    static String words(String str) {
        String str2;
        if (str == null || str.isEmpty()) {
            return null;
        }
        synchronized (LOCK) {
            str2 = kept != null ? kept.get(MessageLog.clip(str, 256)) : null;
        }
        return str2;
    }

    static void keep(String str, String str2) throws PackageManager.NameNotFoundException {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return;
        }
        String strClip = MessageLog.clip(str, 256);
        String strClip2 = MessageLog.clip(str2, MAX_TEXT_CHARS);
        synchronized (LOCK) {
            if (kept == null) {
                kept = new LinkedHashMap();
            }
            if (strClip2.equals(kept.get(strClip))) {
                return;
            }
            kept.put(strClip, strClip2);
            trim(kept);
            if (!loaded) {
                dirty = true;
            } else {
                if (saving) {
                    return;
                }
                saving = true;
                start(new Runnable() { // from class: app.hushmessenger.extension.UnsentWords$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() throws PackageManager.NameNotFoundException {
                        UnsentWords.save();
                    }
                });
            }
        }
    }

    private static void trim(Map<String, String> map) {
        while (map.size() > 256) {
            Iterator<String> it = map.keySet().iterator();
            it.next();
            it.remove();
        }
    }

    static void load() throws PackageManager.NameNotFoundException {
        Context context = Settings.appContext;
        if (context == null) {
            return;
        }
        File file = new File(context.getFilesDir(), FILE);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            byte[] bArrOpen = MessageLog.open(file, MAX_FILE_BYTES, vault());
            if (bArrOpen != null) {
                for (String str : new String(bArrOpen, StandardCharsets.UTF_8).split("\n", -1)) {
                    if (!str.isEmpty()) {
                        String[] strArrSplit = str.split("\t", -1);
                        if (strArrSplit.length >= 2) {
                            String strClip = MessageLog.clip(MessageLog.unescape(strArrSplit[0]), 256);
                            String strClip2 = MessageLog.clip(MessageLog.unescape(strArrSplit[1]), MAX_TEXT_CHARS);
                            if (!strClip.isEmpty() && !strClip2.isEmpty()) {
                                linkedHashMap.put(strClip, strClip2);
                            }
                        }
                    }
                }
            }
            finish(linkedHashMap);
        } catch (MessageLog.Damaged e) {
            if (file.exists() && !file.delete()) {
                Settings.hookFailedPrivately("keep_unsent", "Can't delete unsent words it can't read", e);
            }
            finish(linkedHashMap);
        } catch (Throwable th) {
            Settings.hookFailedPrivately("keep_unsent", "Can't read the unsent messages' words", th);
            finish(linkedHashMap);
        }
    }

    private static void finish(Map<String, String> map) throws PackageManager.NameNotFoundException {
        boolean z;
        synchronized (LOCK) {
            if (kept == null) {
                kept = map;
            } else {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    kept.putIfAbsent(entry.getKey(), entry.getValue());
                }
            }
            trim(kept);
            loaded = true;
            z = dirty && !saving;
            if (z) {
                dirty = false;
                saving = true;
            }
        }
        if (z) {
            save();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void save() throws PackageManager.NameNotFoundException {
        Context context = Settings.appContext;
        synchronized (LOCK) {
            saving = false;
            if (kept != null && context != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(kept);
                StringBuilder sb = new StringBuilder();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    sb.append(MessageLog.escape((String) entry.getKey())).append('\t').append(MessageLog.escape((String) entry.getValue())).append('\n');
                }
                try {
                    MessageLog.sealInto(context.getFilesDir(), FILE, sb.toString().getBytes(StandardCharsets.UTF_8), vault());
                } catch (Throwable th) {
                    Settings.hookFailedPrivately("keep_unsent", "Can't keep an unsent message's words", th);
                }
            }
        }
    }

    static void reset() {
        synchronized (LOCK) {
            kept = null;
            saving = false;
            loaded = false;
            dirty = false;
        }
        reading.set(false);
    }
}
