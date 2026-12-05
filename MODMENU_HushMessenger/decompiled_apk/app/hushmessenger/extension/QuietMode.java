package app.hushmessenger.extension;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Person;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.format.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class QuietMode {
    static final String CHANNEL = "hush_quiet_mode";
    static final String DAILY = "quiet_mode_daily";
    static final int DAY = 1440;
    static final int DEFAULT_FROM = 1320;
    static final int DEFAULT_TO = 420;
    static final String FROM = "quiet_mode_from";
    static final String KEY = "quiet_mode";
    static final String SENDER = "sender";
    static final String SENDER_PERSON = "sender_person";
    static final String TO = "quiet_mode_to";
    static final String UNTIL = "quiet_mode_until";
    private static volatile boolean channelMade;
    static final int[] BREAKS = {15, 60, 120, 480, 0};
    static LongSupplier clock = new QuietMode$$ExternalSyntheticLambda0();

    private QuietMode() {
    }

    static void resetForTests() {
        clock = new QuietMode$$ExternalSyntheticLambda0();
        channelMade = false;
    }

    static long until() {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null) {
            return 0L;
        }
        return sharedPreferences.getLong(UNTIL, 0L);
    }

    static boolean daily() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return sharedPreferences != null && sharedPreferences.getBoolean(DAILY, false);
    }

    static int from() {
        return minute(FROM, DEFAULT_FROM);
    }

    static int to() {
        return minute(TO, DEFAULT_TO);
    }

    private static int minute(String str, int i) {
        SharedPreferences sharedPreferences = Settings.preferences;
        int i2 = sharedPreferences == null ? i : sharedPreferences.getInt(str, i);
        return (i2 < 0 || i2 >= DAY) ? i : i2;
    }

    static boolean onBreak() {
        long jUntil = until();
        if (jUntil <= 0) {
            return !daily();
        }
        return clock.getAsLong() < jUntil;
    }

    static boolean inWindow(int i) {
        int iFrom = from();
        int i2 = to();
        if (iFrom == i2) {
            return false;
        }
        if (iFrom < i2) {
            if (i < iFrom || i >= i2) {
                return false;
            }
        } else if (i < iFrom && i >= i2) {
            return false;
        }
        return true;
    }

    static int nowMinutes() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(clock.getAsLong());
        return (calendar.get(11) * 60) + calendar.get(12);
    }

    static boolean quietNow() {
        if (!Settings.wouldUse(KEY)) {
            return false;
        }
        if (onBreak()) {
            return true;
        }
        return daily() && inWindow(nowMinutes());
    }

    public static Notification message(Notification notification) throws PackageManager.NameNotFoundException {
        Context context;
        if (notification == null) {
            return notification;
        }
        try {
            if (!quietNow()) {
                return notification;
            }
            SpecialContacts.checkSoon();
            if (!isSpecial(senderName(notification)) && (context = Settings.appContext) != null && !CHANNEL.equals(notification.getChannelId())) {
                channel(context);
                Notification notificationBuild = Notification.Builder.recoverBuilder(context, notification.clone()).setChannelId(CHANNEL).build();
                Settings.enabled(KEY);
                return notificationBuild;
            }
            return notification;
        } catch (RuntimeException e) {
            Settings.hookFailed(KEY, "Couldn't quiet the notification", e);
            return notification;
        }
    }

    static boolean call() throws PackageManager.NameNotFoundException {
        try {
            if (!quietNow()) {
                return false;
            }
            SpecialContacts.checkSoon();
            if (!isSpecial(QuietCalls.lastCallerName()) && !isTracked(QuietCalls.ringingChat())) {
                Settings.enabled(KEY);
                return true;
            }
            return false;
        } catch (RuntimeException e) {
            Settings.hookFailed(KEY, "Couldn't tell whether the call is a quiet one", e);
            return false;
        }
    }

    static String senderName(Notification notification) {
        Parcelable[] parcelableArray;
        String strClean;
        if (notification.extras == null) {
            return null;
        }
        try {
            parcelableArray = notification.extras.getParcelableArray("android.messages");
        } catch (RuntimeException e) {
            parcelableArray = null;
        }
        for (int length = parcelableArray == null ? -1 : parcelableArray.length - 1; length >= 0; length--) {
            if (parcelableArray[length] instanceof Bundle) {
                Bundle bundle = (Bundle) parcelableArray[length];
                try {
                    Object obj = bundle.get(SENDER_PERSON);
                    strClean = clean(obj instanceof Person ? ((Person) obj).getName() : null);
                    if (strClean == null) {
                        strClean = clean(bundle.getCharSequence(SENDER));
                    }
                } catch (RuntimeException e2) {
                    strClean = null;
                }
                if (strClean != null) {
                    return strClean;
                }
            }
        }
        return clean(notification.extras.getCharSequence("android.title"));
    }

    private static String clean(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String strTrim = charSequence.toString().trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        return strTrim;
    }

    static boolean isSpecial(String str) {
        if (str == null) {
            return false;
        }
        Set<String> setNames = SpecialContacts.names();
        return !setNames.isEmpty() && setNames.contains(str.toLowerCase(Locale.ROOT));
    }

    private static boolean isTracked(String str) {
        return str != null && SpecialContacts.tracked.contains(str);
    }

    private static void channel(Context context) {
        NotificationManager notificationManager;
        if (channelMade || (notificationManager = (NotificationManager) context.getSystemService("notification")) == null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL, new SettingsText(context).get("quiet_mode_channel", new Object[0]), 2);
        notificationChannel.setSound(null, null);
        notificationChannel.enableVibration(false);
        notificationManager.createNotificationChannel(notificationChannel);
        channelMade = true;
    }

    static void startBreak(int i) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putLong(UNTIL, i <= 0 ? 0L : clock.getAsLong() + (((long) i) * 60000)).apply();
    }

    static void endBreak() {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putLong(UNTIL, clock.getAsLong()).apply();
    }

    static void setWindow(int i, int i2) {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null || i < 0 || i >= DAY || i2 < 0 || i2 >= DAY) {
            return;
        }
        sharedPreferences.edit().putInt(FROM, i).putInt(TO, i2).apply();
    }

    static boolean breakRunning() {
        return Settings.wouldUse(KEY) && onBreak();
    }

    static String breakLabel(Context context, SettingsText settingsText) {
        if (!breakRunning()) {
            return settingsText.get("quiet_mode_break", new Object[0]);
        }
        long jUntil = until();
        return jUntil <= 0 ? settingsText.get("quiet_mode_open", new Object[0]) : settingsText.get(UNTIL, time(context, jUntil));
    }

    static String breakChoice(SettingsText settingsText, int i) {
        if (i <= 0) {
            return settingsText.get("quiet_mode_no_end", new Object[0]);
        }
        if (i < 60) {
            return settingsText.get("quiet_mode_minutes", Integer.toString(i));
        }
        if (i == 60) {
            return settingsText.get("quiet_mode_hour", new Object[0]);
        }
        return settingsText.get("quiet_mode_hours", Integer.toString(i / 60));
    }

    static String time(Context context, long j) {
        return DateFormat.getTimeFormat(context).format(new Date(j));
    }

    static String minuteLabel(Context context, int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(clock.getAsLong());
        calendar.set(11, i / 60);
        calendar.set(12, i % 60);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return time(context, calendar.getTimeInMillis());
    }
}
