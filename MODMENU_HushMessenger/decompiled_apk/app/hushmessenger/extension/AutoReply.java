package app.hushmessenger.extension;

import android.app.PendingIntent;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BooleanSupplier;
import java.util.function.LongSupplier;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class AutoReply {
    static final long COOLDOWN_MS = 300000;
    static final long FIRST_MS = 150;
    static final long GIVE_UP_MS = 4500;
    static final String GROUPS = "auto_reply_groups";
    static final String KEY = "auto_reply";
    static final int MAX_PENDING = 20;
    static final int MAX_REPLY_CHARS = 1000;
    static final int MAX_RULES = 20;
    private static final int MAX_SEEN = 200;
    static final int MAX_TEXT_CHARS = 8000;
    static final int MAX_WHEN_CHARS = 200;
    static final long PICTURE_DELAY_MS = 2000;
    static final long RECHECK_MS = 250;
    static final String RULES = "auto_reply_rules";
    private static volatile Parsed parsed;
    private static volatile SharedPreferences watched;
    private static final ScheduledExecutorService WORKER = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return AutoReply.lambda$0(runnable);
        }
    });
    static volatile Scheduler scheduler = new Scheduler() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda2
        @Override // app.hushmessenger.extension.AutoReply.Scheduler
        public final void schedule(Runnable runnable, long j) {
            AutoReply.WORKER.schedule(runnable, j, TimeUnit.MILLISECONDS);
        }
    };
    static final ConcurrentHashMap<String, Long> lastReply = new ConcurrentHashMap<>();
    static volatile LongSupplier clock = new LongSupplier() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda3
        @Override // java.util.function.LongSupplier
        public final long getAsLong() {
            return SystemClock.elapsedRealtime();
        }
    };
    private static final AtomicLong GENERATION = new AtomicLong();
    private static final AtomicInteger PENDING = new AtomicInteger();
    private static final LinkedHashMap<String, Long> SEEN = new LinkedHashMap<>();
    private static final SharedPreferences.OnSharedPreferenceChangeListener CHANGES = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda4
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            AutoReply.lambda$3(sharedPreferences, str);
        }
    };

    enum Outcome {
        SENT,
        SKIPPED,
        NO_NOTIFICATION;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Outcome[] valuesCustom() {
            Outcome[] outcomeArrValuesCustom = values();
            int length = outcomeArrValuesCustom.length;
            Outcome[] outcomeArr = new Outcome[length];
            System.arraycopy(outcomeArrValuesCustom, 0, outcomeArr, 0, length);
            return outcomeArr;
        }
    }

    interface Scheduler {
        void schedule(Runnable runnable, long j);
    }

    private AutoReply() {
    }

    static final class Rule {
        final String picture;
        final String reply;
        private volatile List<Pattern> terms;
        final String when;

        Rule(String str, String str2) {
            this(str, str2, null);
        }

        Rule(String str, String str2, String str3) {
            this.when = str == null ? "" : str.trim();
            this.reply = str2 != null ? str2.trim() : "";
            this.picture = AutoReplyPicture.validName(str3) ? str3 : null;
        }

        List<Pattern> terms() {
            List<Pattern> list = this.terms;
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : this.when.split(",")) {
                String strTrim = str.trim();
                if (!strTrim.isEmpty()) {
                    arrayList.add(Pattern.compile("(?<![\\p{L}\\p{N}])" + Pattern.quote(strTrim) + "(?![\\p{L}\\p{N}])", 66));
                }
            }
            this.terms = arrayList;
            return arrayList;
        }
    }

    private static final class Parsed {
        final List<Rule> rules;
        final String saved;

        Parsed(String str, List<Rule> list) {
            this.saved = str;
            this.rules = list;
        }
    }

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMAutoReply");
        thread.setDaemon(true);
        return thread;
    }

    static /* synthetic */ void lambda$3(SharedPreferences sharedPreferences, String str) {
        if (str == null || KEY.equals(str) || RULES.equals(str) || GROUPS.equals(str) || "paused".equals(str) || "safe_mode".equals(str)) {
            GENERATION.incrementAndGet();
        }
    }

    static boolean wanted() {
        SharedPreferences sharedPreferences = Settings.preferences;
        return (sharedPreferences == null || !Settings.wouldUse(KEY) || rules(sharedPreferences).isEmpty()) ? false : true;
    }

    static void received(String str, final String str2, final String str3) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            if (str2.isEmpty()) {
                return;
            }
            SharedPreferences sharedPreferences = Settings.preferences;
            if (sharedPreferences != null && watched != sharedPreferences) {
                sharedPreferences.registerOnSharedPreferenceChangeListener(CHANGES);
                watched = sharedPreferences;
            }
            if (sharedPreferences != null && Settings.wouldUse(KEY)) {
                if (oneToOne(str2) || sharedPreferences.getBoolean(GROUPS, false)) {
                    long asLong = clock.getAsLong();
                    final String strClip = MessageLog.clip(str, MAX_TEXT_CHARS);
                    if (!seen(str2, str3, asLong) && answerable(sharedPreferences, strClip, str2, asLong)) {
                        if (PENDING.incrementAndGet() > 20) {
                            PENDING.decrementAndGet();
                            Log.w("MessengerLM", "auto_reply: too many messages waiting, one was skipped");
                            return;
                        }
                        final long j = GENERATION.get();
                        final long j2 = asLong + GIVE_UP_MS;
                        try {
                            scheduler.schedule(new Runnable() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AutoReply.run(strClip, str2, str3, j, j2);
                                }
                            }, FIRST_MS);
                        } catch (RuntimeException e) {
                            PENDING.decrementAndGet();
                            Settings.hookFailedPrivately(KEY, "Can't queue the auto reply", e);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't read the message for an auto reply", th);
        }
    }

    private static boolean answerable(SharedPreferences sharedPreferences, String str, String str2, long j) {
        Long l = lastReply.get(str2);
        if (l != null && j - l.longValue() < COOLDOWN_MS && l.longValue() <= j) {
            return false;
        }
        List<Rule> listRules = rules(sharedPreferences);
        return (echoesAReply(listRules, str) || match(listRules, str) == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void run(final String str, final String str2, final String str3, final long j, final long j2) {
        boolean z;
        try {
            try {
                if (j != GENERATION.get()) {
                    PENDING.decrementAndGet();
                    return;
                }
                if (attempt(str, str2, str3, j) != Outcome.NO_NOTIFICATION || clock.getAsLong() >= j2) {
                    z = false;
                } else {
                    scheduler.schedule(new Runnable() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda9
                        @Override // java.lang.Runnable
                        public final void run() {
                            AutoReply.run(str, str2, str3, j, j2);
                        }
                    }, RECHECK_MS);
                    z = true;
                }
                if (z) {
                    return;
                }
                PENDING.decrementAndGet();
            } catch (RuntimeException e) {
                Settings.hookFailedPrivately(KEY, "Can't queue the auto reply", e);
            }
        } catch (Throwable th) {
            PENDING.decrementAndGet();
            throw th;
        }
    }

    private static boolean seen(String str, String str2, final long j) {
        if (str2 == null || str2.isEmpty()) {
            return false;
        }
        synchronized (SEEN) {
            SEEN.values().removeIf(new Predicate() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda5
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return AutoReply.lambda$6(j, (Long) obj);
                }
            });
            String str3 = str + " " + str2;
            if (SEEN.containsKey(str3)) {
                return true;
            }
            SEEN.put(str3, Long.valueOf(j));
            while (SEEN.size() > 200) {
                Iterator<String> it = SEEN.keySet().iterator();
                it.next();
                it.remove();
            }
            return false;
        }
    }

    static /* synthetic */ boolean lambda$6(long j, Long l) {
        return j - l.longValue() > 60000 || l.longValue() > j;
    }

    static int pending() {
        return PENDING.get();
    }

    static void forgetQueued() {
        synchronized (SEEN) {
            SEEN.clear();
        }
        lastReply.clear();
        PENDING.set(0);
        GENERATION.incrementAndGet();
    }

    static boolean answer(String str, String str2, String str3) {
        return attempt(str, str2, str3, GENERATION.get()) == Outcome.SENT;
    }

    private static Outcome attempt(String str, String str2, String str3, long j) throws PackageManager.NameNotFoundException {
        Rule ruleMatch;
        try {
            SharedPreferences sharedPreferences = Settings.preferences;
            Context context = Settings.appContext;
            if (sharedPreferences != null && context != null && Settings.wouldUse(KEY)) {
                if (!oneToOne(str2) && !sharedPreferences.getBoolean(GROUPS, false)) {
                    return Outcome.SKIPPED;
                }
                List<Rule> listRules = rules(sharedPreferences);
                if (!echoesAReply(listRules, str) && (ruleMatch = match(listRules, str)) != null) {
                    final long asLong = clock.getAsLong();
                    lastReply.values().removeIf(new Predicate() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda6
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return AutoReply.lambda$7(asLong, (Long) obj);
                        }
                    });
                    if (lastReply.containsKey(str2)) {
                        return Outcome.SKIPPED;
                    }
                    StatusBarNotification statusBarNotificationFind = ChatNotifications.find(context, str2);
                    if (statusBarNotificationFind == null) {
                        return Outcome.NO_NOTIFICATION;
                    }
                    if (j != GENERATION.get()) {
                        return Outcome.SKIPPED;
                    }
                    lastReply.put(str2, Long.valueOf(asLong));
                    MessageLog.noteNames(str2, str3, str, statusBarNotificationFind.getNotification());
                    try {
                        if (!ChatNotifications.reply(context, statusBarNotificationFind.getNotification(), ruleMatch.reply)) {
                            lastReply.remove(str2, Long.valueOf(asLong));
                            Log.w("MessengerLM", "auto_reply: the chat's notification has no Reply action");
                            return Outcome.SKIPPED;
                        }
                        Settings.enabled(KEY);
                        if (ruleMatch.picture != null) {
                            queuePicture(context, str2, ruleMatch.picture, j);
                        }
                        return Outcome.SENT;
                    } catch (PendingIntent.CanceledException e) {
                        lastReply.remove(str2, Long.valueOf(asLong));
                        Log.w("MessengerLM", "auto_reply: the chat's Reply action was canceled before it was sent");
                        return Outcome.NO_NOTIFICATION;
                    }
                }
                return Outcome.SKIPPED;
            }
            return Outcome.SKIPPED;
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't send the auto reply", th);
            return Outcome.SKIPPED;
        }
    }

    static /* synthetic */ boolean lambda$7(long j, Long l) {
        return j - l.longValue() >= COOLDOWN_MS || l.longValue() > j;
    }

    private static void queuePicture(final Context context, final String str, final String str2, final long j) throws PackageManager.NameNotFoundException {
        try {
            scheduler.schedule(new Runnable() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    AutoReply.sendPicture(context, str, str2, j);
                }
            }, PICTURE_DELAY_MS);
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Can't queue the auto reply picture", e);
        }
    }

    static /* synthetic */ boolean lambda$9(long j) {
        return j == GENERATION.get() && Settings.wouldUse(KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendPicture(Context context, String str, String str2, final long j) throws PackageManager.NameNotFoundException {
        String strSend;
        try {
            BooleanSupplier booleanSupplier = new BooleanSupplier() { // from class: app.hushmessenger.extension.AutoReply$$ExternalSyntheticLambda7
                @Override // java.util.function.BooleanSupplier
                public final boolean getAsBoolean() {
                    return AutoReply.lambda$9(j);
                }
            };
            if (booleanSupplier.getAsBoolean() && (strSend = AutoReplyPicture.send(context, str, str2, booleanSupplier)) != null) {
                Log.w("MessengerLM", "auto_reply: sent the text without the picture, " + strSend);
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't send the auto reply picture", th);
        }
    }

    static boolean oneToOne(String str) {
        return ChatNotifications.oneToOne(str);
    }

    static Rule match(List<Rule> list, String str) {
        for (Rule rule : list) {
            if (!rule.reply.isEmpty()) {
                if (rule.when.isEmpty()) {
                    return rule;
                }
                Iterator<Pattern> it = rule.terms().iterator();
                while (it.hasNext()) {
                    if (it.next().matcher(str).find()) {
                        return rule;
                    }
                }
            }
        }
        return null;
    }

    static boolean echoesAReply(List<Rule> list, String str) {
        String lowerCase = str.trim().toLowerCase(Locale.ROOT);
        for (Rule rule : list) {
            if (!rule.reply.isEmpty() && rule.reply.toLowerCase(Locale.ROOT).equals(lowerCase)) {
                return true;
            }
        }
        return false;
    }

    static List<Rule> rules(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString(RULES, null);
        if (string == null || string.isEmpty()) {
            return Collections.emptyList();
        }
        Parsed parsed2 = parsed;
        if (parsed2 != null && parsed2.saved.equals(string)) {
            return parsed2.rules;
        }
        List<Rule> list = parse(string);
        if (list == null) {
            return Collections.emptyList();
        }
        List<Rule> listUnmodifiableList = Collections.unmodifiableList(list);
        parsed = new Parsed(string, listUnmodifiableList);
        return listUnmodifiableList;
    }

    private static List<Rule> parse(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length() && arrayList.size() < 20; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    Rule rule = new Rule(jSONObjectOptJSONObject.optString("when", ""), jSONObjectOptJSONObject.optString("reply", ""), jSONObjectOptJSONObject.optString("picture", null));
                    if (rule.reply.isEmpty()) {
                        continue;
                    } else {
                        arrayList.add(rule);
                    }
                }
            }
            return arrayList;
        } catch (JSONException e) {
            return null;
        }
    }

    static String clean(String str) {
        List<Rule> list = str == null ? null : parse(str);
        if (list == null) {
            return null;
        }
        return encode(list).toString();
    }

    static boolean hasReplies(String str) {
        List<Rule> list = str == null ? null : parse(str);
        return (list == null || list.isEmpty()) ? false : true;
    }

    static int save(SharedPreferences sharedPreferences, List<Rule> list, boolean z) {
        JSONArray jSONArrayEncode = encode(list);
        sharedPreferences.edit().putString(RULES, jSONArrayEncode.toString()).putBoolean(GROUPS, z).apply();
        return jSONArrayEncode.length();
    }

    private static JSONArray encode(List<Rule> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (Rule rule : list) {
                if (!rule.reply.isEmpty()) {
                    if (jSONArray.length() >= 20) {
                        break;
                    }
                    JSONObject jSONObjectPut = new JSONObject().put("when", MessageLog.clip(rule.when, 200)).put("reply", MessageLog.clip(rule.reply, MAX_REPLY_CHARS));
                    if (rule.picture != null) {
                        jSONObjectPut.put("picture", rule.picture);
                    }
                    jSONArray.put(jSONObjectPut);
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }
}
