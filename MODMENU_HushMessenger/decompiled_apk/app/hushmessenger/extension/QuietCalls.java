package app.hushmessenger.extension;

import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Parcelable;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class QuietCalls {
    static final String CALL_PERSON = "android.callPerson";
    static final String CALL_TYPE = "android.callType";
    static final String CHAT_PREFIX = "quiet_call_chat_";
    static final String CHOSEN_ONLY = "quiet_calls_chosen";
    static final String GROUP = "hush_quiet_call";
    static final int INCOMING = 1;
    static final String KEY = "quiet_calls";
    static final long PAIR_MILLIS = 90000;
    static final String RECENT = "quiet_call_recent";
    static final int RECENT_LIMIT = 12;
    private static volatile String lastName;
    private static volatile long ringingAt;
    private static volatile String ringingChat;
    private static volatile long waitingAt;
    private static volatile String waitingName;

    private QuietCalls() {
    }

    public static void incoming(String str, long j) throws PackageManager.NameNotFoundException {
        try {
            String strChatKey = chatKey(str, j);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ringingChat = strChatKey;
            ringingAt = jElapsedRealtime;
            String str2 = waitingName;
            if (strChatKey != null && str2 != null && jElapsedRealtime - waitingAt <= PAIR_MILLIS) {
                waitingName = null;
                remember(strChatKey, str2);
            }
        } catch (RuntimeException e) {
            Settings.hookFailed(KEY, "Couldn't note the incoming call's chat", e);
        }
    }

    static String chatKey(String str, long j) {
        if (str != null && !str.trim().isEmpty()) {
            return str.trim();
        }
        if (j > 0) {
            return Long.toString(j);
        }
        return null;
    }

    public static Notification incomingNotification(Notification notification, Context context) throws PackageManager.NameNotFoundException {
        if (notification == null || context == null) {
            return notification;
        }
        try {
            if (!isIncomingCall(notification)) {
                return notification;
            }
            noteName(callerName(notification));
            return !Settings.quietIncomingCalls() ? notification : Notification.Builder.recoverBuilder(context, notification).setGroup(GROUP).setGroupAlertBehavior(1).build();
        } catch (RuntimeException e) {
            Settings.hookFailed(KEY, "Couldn't quiet the incoming call notification", e);
            return notification;
        }
    }

    static boolean isIncomingCall(Notification notification) {
        if (!"call".equals(notification.category)) {
            return false;
        }
        if (notification.fullScreenIntent != null) {
            return true;
        }
        return notification.extras != null && notification.extras.getInt(CALL_TYPE, 0) == 1;
    }

    static String callerName(Notification notification) {
        if (notification.extras == null) {
            return null;
        }
        Parcelable parcelable = notification.extras.getParcelable(CALL_PERSON);
        CharSequence name = parcelable instanceof Person ? ((Person) parcelable).getName() : null;
        if (name == null || name.toString().trim().isEmpty()) {
            name = notification.extras.getCharSequence("android.title");
        }
        if (name == null || name.toString().trim().isEmpty()) {
            return null;
        }
        return name.toString().trim();
    }

    private static void noteName(String str) {
        if (str == null) {
            return;
        }
        lastName = str;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = ringingChat;
        if (str2 == null || jElapsedRealtime - ringingAt > PAIR_MILLIS) {
            waitingName = str;
            waitingAt = jElapsedRealtime;
        } else {
            remember(str2, str);
        }
    }

    static synchronized void remember(String str, String str2) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences != null && (Settings.wouldUse(KEY) || Settings.wouldUse("call_recording"))) {
            String strReplace = str2.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
            List<String[]> listRecent = recent();
            if (!listRecent.isEmpty() && listRecent.get(0)[0].equals(str) && listRecent.get(0)[1].equals(strReplace)) {
                return;
            }
            StringBuilder sbAppend = new StringBuilder(str).append('\t').append(strReplace);
            int i = 1;
            for (String[] strArr : listRecent) {
                if (!strArr[0].equals(str) && i < RECENT_LIMIT) {
                    sbAppend.append('\n').append(strArr[0]).append('\t').append(strArr[1]);
                    i++;
                }
            }
            sharedPreferences.edit().putString(RECENT, sbAppend.toString()).apply();
        }
    }

    static List<String[]> recent() {
        ArrayList arrayList = new ArrayList();
        SharedPreferences sharedPreferences = Settings.preferences;
        String string = sharedPreferences != null ? sharedPreferences.getString(RECENT, null) : null;
        if (string == null) {
            return arrayList;
        }
        for (String str : string.split("\n")) {
            String[] strArrSplit = str.split("\t", 2);
            if (strArrSplit.length == 2 && !strArrSplit[0].isEmpty()) {
                arrayList.add(strArrSplit);
            }
        }
        return arrayList;
    }

    static boolean chosen() {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null || !sharedPreferences.getBoolean(CHOSEN_ONLY, false)) {
            return true;
        }
        String str = ringingChat;
        return str != null && SystemClock.elapsedRealtime() - ringingAt <= PAIR_MILLIS && sharedPreferences.getBoolean(new StringBuilder().append(CHAT_PREFIX).append(str).toString(), false);
    }

    static String ringingChat() {
        String str = ringingChat;
        if (str == null || SystemClock.elapsedRealtime() - ringingAt > PAIR_MILLIS) {
            return null;
        }
        return str;
    }

    static String lastCallerName() {
        return lastName;
    }

    static void resetForTests() {
        ringingChat = null;
        ringingAt = 0L;
        waitingName = null;
        waitingAt = 0L;
        lastName = null;
    }
}
