package app.hushmessenger.extension;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.format.DateUtils;
import android.widget.Toast;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class SpecialContacts {
    private static final long ACCOUNT_CHECK_MILLIS = 30000;
    private static final String FOLDER = "hush_special_contacts";
    static final String KEY = "special_contacts";
    private static final long NAMES_MILLIS = 60000;
    static final int ROW_ID = 1213530114;
    private static final String ROW_NAME = "hush_track_person";
    private static final String USER_KEY = "com.facebook.user.model.UserKey";
    private static volatile long nextCheck;
    private static volatile long nextNames;
    private static volatile SpecialContactsStore store;
    private static volatile Field userId;
    private static final ExecutorService WORK = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda6
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return SpecialContacts.lambda$0(runnable);
        }
    });
    static Executor work = WORK;
    static LongSupplier clock = new QuietMode$$ExternalSyntheticLambda0();
    static volatile Set<String> tracked = Collections.emptySet();

    /* JADX INFO: Access modifiers changed from: private */
    interface Change {
        boolean apply(SpecialContactsStore specialContactsStore) throws Exception;
    }

    static /* synthetic */ Thread lambda$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMSpecialContacts");
        thread.setDaemon(true);
        return thread;
    }

    private SpecialContacts() {
    }

    static synchronized void resetForTests() {
        store = null;
        tracked = Collections.emptySet();
        nextCheck = 0L;
        nextNames = 0L;
        userId = null;
        work = WORK;
        clock = new QuietMode$$ExternalSyntheticLambda0();
    }

    public static void presence(Object obj, Long l, Long l2, String str, String str2, int i, final long j, int i2) throws PackageManager.NameNotFoundException {
        final String strIdOf;
        try {
            checkSoon();
            Set<String> set = tracked;
            if (!set.isEmpty() && (strIdOf = idOf(obj)) != null && set.contains(strIdOf) && Settings.enabled(KEY)) {
                final long asLong = clock.getAsLong();
                final boolean z = i2 != 0;
                work.execute(new Runnable() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() throws PackageManager.NameNotFoundException {
                        SpecialContacts.record(SpecialContacts.people(), new SpecialContacts.Change() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda9
                            @Override // app.hushmessenger.extension.SpecialContacts.Change
                            public final boolean apply(SpecialContactsStore specialContactsStore) {
                                return specialContactsStore.presence(str, z, j, j);
                            }
                        });
                    }
                });
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't read presence", th);
        }
    }

    public static void typing(Intent intent) throws PackageManager.NameNotFoundException {
        Bundle extras;
        try {
            checkSoon();
            if (tracked.isEmpty() || intent == null || (extras = intent.getExtras()) == null) {
                return;
            }
            extras.setClassLoader(SpecialContacts.class.getClassLoader());
            if (isTyping(extras.getInt("extra_new_state", -1))) {
                final String strIdOf = idOf(extras.get("extra_user_key"));
                if (strIdOf == null) {
                    Iterator<String> it = extras.keySet().iterator();
                    while (it.hasNext() && (strIdOf = idOf(extras.get(it.next()))) == null) {
                    }
                }
                if (strIdOf != null && tracked.contains(strIdOf) && Settings.enabled(KEY)) {
                    final long asLong = clock.getAsLong();
                    work.execute(new Runnable() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() throws PackageManager.NameNotFoundException {
                            SpecialContacts.record(SpecialContacts.people(), new SpecialContacts.Change() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda0
                                @Override // app.hushmessenger.extension.SpecialContacts.Change
                                public final boolean apply(SpecialContactsStore specialContactsStore) {
                                    return specialContactsStore.typing(str, j);
                                }
                            });
                        }
                    });
                }
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't read typing", th);
        }
    }

    static boolean isTyping(int i) {
        return i == 1 || i == 2 || i == 5 || i == 6 || i == 11 || i == 12;
    }

    static void menuRow(ChatHiding.Route route, Object obj, ArrayList<Object> arrayList) {
        try {
            if (Settings.wouldUse(KEY)) {
                SpecialContactsStore specialContactsStoreCurrent = current();
                String[] strArrOther = specialContactsStoreCurrent == null ? null : route.other(obj, specialContactsStoreCurrent.account);
                if (strArrOther == null) {
                    return;
                }
                Object objRow = specialContactsStoreCurrent.ids().contains(strArrOther[0]) ? route.row(ROW_ID, ROW_NAME, label("special_contacts_untrack"), "STAR_CROSS", "EYE_CROSS") : route.row(ROW_ID, ROW_NAME, label("special_contacts_track"), "STAR", "EYE");
                if (objRow == null) {
                    return;
                }
                ChatHiding.place(arrayList, objRow);
                Settings.enabled(KEY);
            }
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't add Track this person", th);
        }
    }

    static void menuTapped(ChatHiding.Route route, Object obj) throws PackageManager.NameNotFoundException {
        try {
            if (route.menu.isInstance(obj) && Settings.enabled(KEY)) {
                Object obj2 = route.menuSummary.get(obj);
                if (route.summary.isInstance(obj2)) {
                    final SpecialContactsStore specialContactsStoreCurrent = current();
                    final String[] strArrOther = specialContactsStoreCurrent == null ? null : route.other(obj2, specialContactsStoreCurrent.account);
                    if (strArrOther == null) {
                        toast("special_contacts_failed");
                    } else {
                        final long asLong = clock.getAsLong();
                        work.execute(new Runnable() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() throws PackageManager.NameNotFoundException {
                                SpecialContacts.lambda$7(specialContactsStoreCurrent, strArrOther, asLong);
                            }
                        });
                    }
                }
            }
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't track this person", th);
        }
    }

    static /* synthetic */ void lambda$7(SpecialContactsStore specialContactsStore, String[] strArr, long j) throws PackageManager.NameNotFoundException {
        String str;
        String str2 = "special_contacts_failed";
        try {
            if (specialContactsStore.untrack(strArr[0])) {
                str = "special_contacts_untracked";
            } else {
                SpecialContactsStore.Result resultTrack = specialContactsStore.track(strArr[0], strArr[1], j);
                if (resultTrack == SpecialContactsStore.Result.FULL) {
                    str = "special_contacts_full";
                } else {
                    str = resultTrack == SpecialContactsStore.Result.FAILED ? "special_contacts_failed" : "special_contacts_tracked";
                }
            }
            published(specialContactsStore);
            str2 = str;
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't track this person", th);
        }
        toast(str2);
    }

    static void chats(ChatHiding.Route route, List<?> list) throws PackageManager.NameNotFoundException {
        final SpecialContactsStore specialContactsStorePeople;
        String[] strArrOther;
        try {
            if (tracked.isEmpty()) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis < nextNames) {
                return;
            }
            nextNames = jUptimeMillis + NAMES_MILLIS;
            if (Settings.wouldUse(KEY) && (specialContactsStorePeople = people()) != null) {
                Set<String> setIds = specialContactsStorePeople.ids();
                final ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (route.summary.isInstance(obj) && (strArrOther = route.other(obj, specialContactsStorePeople.account)) != null && setIds.contains(strArrOther[0]) && !strArrOther[1].isEmpty()) {
                        arrayList.add(strArrOther);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                final long asLong = clock.getAsLong();
                work.execute(new Runnable() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() throws PackageManager.NameNotFoundException {
                        SpecialContacts.record(specialContactsStorePeople, new SpecialContacts.Change() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda7
                            @Override // app.hushmessenger.extension.SpecialContacts.Change
                            public final boolean apply(SpecialContactsStore specialContactsStore) {
                                return SpecialContacts.lambda$9(list, j, specialContactsStore);
                            }
                        });
                    }
                });
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't read a special contact's name", th);
        }
    }

    static /* synthetic */ boolean lambda$9(List list, long j, SpecialContactsStore specialContactsStore) throws Exception {
        Iterator it = list.iterator();
        boolean zNamed = false;
        while (it.hasNext()) {
            String[] strArr = (String[]) it.next();
            zNamed |= specialContactsStore.named(strArr[0], strArr[1], j);
        }
        return zNamed;
    }

    static Set<String> names() {
        SpecialContactsStore specialContactsStore = store;
        return specialContactsStore == null ? Collections.emptySet() : specialContactsStore.names();
    }

    static List<SpecialContactsStore.Person> list() {
        SpecialContactsStore specialContactsStoreCurrent = current();
        return specialContactsStoreCurrent == null ? Collections.emptyList() : specialContactsStoreCurrent.people();
    }

    static List<SpecialContactsStore.Event> history(String str) {
        SpecialContactsStore specialContactsStoreCurrent = current();
        return specialContactsStoreCurrent == null ? Collections.emptyList() : specialContactsStoreCurrent.history(str);
    }

    static boolean stopTracking(String str) {
        SpecialContactsStore specialContactsStoreCurrent = current();
        if (specialContactsStoreCurrent == null || !specialContactsStoreCurrent.untrack(str)) {
            return false;
        }
        published(specialContactsStoreCurrent);
        return true;
    }

    static boolean clearHistory(String str) {
        SpecialContactsStore specialContactsStoreCurrent = current();
        return specialContactsStoreCurrent != null && specialContactsStoreCurrent.clearHistory(str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static String describe(Context context, SettingsText settingsText, SpecialContactsStore.Event event) {
        String strWhen = when(context, event.at);
        String str = event.kind;
        switch (str.hashCode()) {
            case -1067395286:
                if (str.equals("tracked")) {
                    return settingsText.get("special_contacts_since", strWhen);
                }
                break;
            case -1012222381:
                if (str.equals("online")) {
                    return settingsText.get("special_contacts_online", strWhen);
                }
                break;
            case -858798729:
                if (str.equals("typing")) {
                    return settingsText.get("special_contacts_typing", strWhen);
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    int iIndexOf = event.detail.indexOf(10);
                    return settingsText.get("special_contacts_renamed", strWhen, iIndexOf < 0 ? event.detail : event.detail.substring(iIndexOf + 1));
                }
                break;
        }
        long j = parse(event.detail);
        return j > 0 ? settingsText.get("special_contacts_offline_at", strWhen, when(context, j)) : settingsText.get("special_contacts_offline", strWhen);
    }

    static String when(Context context, long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(clock.getAsLong());
        return DateUtils.formatDateTime(context, j, (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6) ? 0 : 65552) | 1);
    }

    private static long parse(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void record(SpecialContactsStore specialContactsStore, Change change) throws PackageManager.NameNotFoundException {
        if (specialContactsStore != null) {
            try {
                change.apply(specialContactsStore);
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Can't save a special contact's history", th);
            }
        }
    }

    static String idOf(Object obj) throws ReflectiveOperationException {
        if (obj == null) {
            return null;
        }
        Field declaredField = userId;
        if (declaredField == null || declaredField.getDeclaringClass() != obj.getClass()) {
            if (!USER_KEY.equals(obj.getClass().getName())) {
                return null;
            }
            declaredField = obj.getClass().getDeclaredField("id");
            if (declaredField.getType() != String.class) {
                return null;
            }
            declaredField.setAccessible(true);
            userId = declaredField;
        }
        Object obj2 = declaredField.get(obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return null;
    }

    private static SpecialContactsStore people() {
        synchronized (SpecialContacts.class) {
            if (store == null) {
                return current();
            }
            return store;
        }
    }

    static SpecialContactsStore current() {
        Context context = Settings.appContext;
        File parentFile = context == null ? null : context.getDatabasePath(KEY).getParentFile();
        String strCurrentUser = parentFile == null ? null : LocalSearchStore.currentUser(parentFile);
        synchronized (SpecialContacts.class) {
            try {
                if (strCurrentUser == null) {
                    store = null;
                    tracked = Collections.emptySet();
                    return null;
                }
                if (store == null || !strCurrentUser.equals(store.account)) {
                    SpecialContactsStore specialContactsStore = new SpecialContactsStore(new File(folder(context), strCurrentUser));
                    specialContactsStore.load();
                    store = specialContactsStore;
                }
                tracked = store.ids();
                return store;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void published(SpecialContactsStore specialContactsStore) {
        synchronized (SpecialContacts.class) {
            if (store == specialContactsStore) {
                tracked = specialContactsStore.ids();
            }
        }
    }

    static File folder(Context context) {
        return new File(context.getNoBackupFilesDir(), FOLDER);
    }

    static List<String> accounts(Context context) {
        String[] list = folder(context).list();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (String str : list) {
                if (SpecialContactsStore.validId(str)) {
                    arrayList.add(str);
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    static SpecialContactsStore store(Context context, String str) {
        synchronized (SpecialContacts.class) {
            if (store != null && store.account.equals(str)) {
                return store;
            }
            SpecialContactsStore specialContactsStoreCurrent = current();
            return (specialContactsStoreCurrent == null || !specialContactsStoreCurrent.account.equals(str)) ? new SpecialContactsStore(new File(folder(context), str)) : specialContactsStoreCurrent;
        }
    }

    static void restored(SpecialContactsStore specialContactsStore) {
        published(specialContactsStore);
    }

    static void checkSoon() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis < nextCheck) {
            return;
        }
        nextCheck = jUptimeMillis + ACCOUNT_CHECK_MILLIS;
        if (Settings.wouldUse(KEY)) {
            work.execute(new Runnable() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    SpecialContacts.lambda$10();
                }
            });
        }
    }

    static /* synthetic */ void lambda$10() throws PackageManager.NameNotFoundException {
        try {
            current();
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't read special contacts", th);
        }
    }

    private static String label(String str) {
        Context context = Settings.appContext;
        return context == null ? SettingsText.ENGLISH.get(str) : new SettingsText(context).get(str, new Object[0]);
    }

    private static void toast(final String str) {
        final Context context = Settings.appContext;
        if (context == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: app.hushmessenger.extension.SpecialContacts$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                Toast.makeText(context2, new SettingsText(context2).get(str, new Object[0]), 0).show();
            }
        });
    }
}
