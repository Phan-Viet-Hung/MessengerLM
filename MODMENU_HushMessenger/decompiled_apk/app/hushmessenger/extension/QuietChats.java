package app.hushmessenger.extension;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class QuietChats {
    static final long HOLD_MS = 120000;
    static final String KEY = "message_log_quiet_chats";
    private static final int MAX_CHATS = 200;
    private static final ConcurrentHashMap<String, Long> QUIET = new ConcurrentHashMap<>();
    private static final ThreadLocal<Boolean> RESTRICTED = new ThreadLocal<>();

    private QuietChats() {
    }

    static boolean wanted() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return sharedPreferences != null && sharedPreferences.getBoolean(KEY, false) && Settings.wouldUse("message_log");
    }

    static void restrictedForLog(boolean z) {
        if (!z) {
            RESTRICTED.remove();
        } else {
            RESTRICTED.set(Boolean.TRUE);
        }
    }

    private static boolean takeRestricted() {
        Boolean bool = RESTRICTED.get();
        RESTRICTED.remove();
        return bool != null && bool.booleanValue();
    }

    static boolean muted(Object obj) {
        takeRestricted();
        if (obj == null) {
            return false;
        }
        if (!wanted()) {
            QUIET.remove(String.valueOf(obj));
            return false;
        }
        mark(String.valueOf(obj));
        return true;
    }

    static void notifies(Object obj) {
        boolean zTakeRestricted = takeRestricted();
        if (obj == null) {
            return;
        }
        if (!zTakeRestricted || !wanted()) {
            QUIET.remove(String.valueOf(obj));
        } else {
            mark(String.valueOf(obj));
        }
    }

    static boolean isQuiet(Object obj) {
        Long l;
        return (obj == null || (l = QUIET.get(String.valueOf(obj))) == null || now() - l.longValue() >= HOLD_MS) ? false : true;
    }

    private static void mark(String str) {
        long jNow = now();
        QUIET.put(str, Long.valueOf(jNow));
        if (QUIET.size() <= MAX_CHATS) {
            return;
        }
        Iterator<Map.Entry<String, Long>> it = QUIET.entrySet().iterator();
        while (it.hasNext()) {
            if (jNow - it.next().getValue().longValue() >= HOLD_MS) {
                it.remove();
            }
        }
    }

    private static long now() {
        return System.nanoTime() / 1000000;
    }

    static void forget() {
        QUIET.clear();
        RESTRICTED.remove();
    }
}
