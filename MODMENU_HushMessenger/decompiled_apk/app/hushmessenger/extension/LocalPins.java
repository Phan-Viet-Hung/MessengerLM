package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class LocalPins {
    static final String KEY = "pinned_chats";
    private static final long RELOAD_MILLIS = 2000;
    static final String SAVED = "local_pins_";
    private static long noAccountUntil;
    private static LinkedHashSet<String> pins;
    static Route route;
    private static String savedUnder;
    private static final Set<String> offered = new HashSet();
    private static final List<WeakReference<Object>> marked = new ArrayList();
    private static final List<WeakReference<Object>> suppliers = new ArrayList();
    private static final List<WeakReference<Object>> reloaded = new ArrayList();

    private LocalPins() {
    }

    static synchronized void resetForTests() {
        route = null;
        pins = null;
        savedUnder = null;
        noAccountUntil = 0L;
        offered.clear();
        marked.clear();
        suppliers.clear();
        reloaded.clear();
    }

    public static void arrange(final Object obj) throws PackageManager.NameNotFoundException {
        try {
            final Route route2 = route();
            if (route2 != null && obj != null) {
                synchronized (LocalPins.class) {
                    try {
                        remember(suppliers, obj);
                        Set<String> setSaved = saved();
                        if (setSaved.isEmpty() || !Settings.enabled(KEY)) {
                            setSaved = Collections.emptySet();
                        }
                        settle(route2, obj, setSaved);
                        if (!setSaved.isEmpty() && reorder(route2, obj, setSaved) && remember(reloaded, obj)) {
                            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: app.hushmessenger.extension.LocalPins$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() throws PackageManager.NameNotFoundException {
                                    LocalPins.subscribe(route2, obj);
                                }
                            }, RELOAD_MILLIS);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            Settings.hookFailedPrivately(KEY, "Can't arrange pinned chats", th2);
        }
    }

    private static void settle(Route route2, Object obj, Set<String> set) throws ReflectiveOperationException {
        List list = (List) route2.list.get(obj);
        Iterator<WeakReference<Object>> it = marked.iterator();
        while (it.hasNext()) {
            Object obj2 = it.next().get();
            if (obj2 == null) {
                it.remove();
            } else if (!set.contains(route2.key(obj2)) && holds(list, obj2)) {
                route2.flag.setBoolean(obj2, false);
                it.remove();
            }
        }
    }

    private static boolean holds(List<?> list, Object obj) {
        if (list == null) {
            return false;
        }
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == obj) {
                return true;
            }
        }
        return false;
    }

    private static boolean reorder(final Route route2, Object obj, Set<String> set) throws ReflectiveOperationException {
        List list = (List) route2.list.get(obj);
        if (list == null || list.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (!route2.summary.isInstance(obj2)) {
                arrayList2.add(obj2);
            } else if (set.contains(route2.key(obj2))) {
                arrayList3.add(obj2);
                if (!route2.flag.getBoolean(obj2)) {
                    route2.flag.setBoolean(obj2, true);
                    marked.add(new WeakReference<>(obj2));
                }
            } else if (route2.flag.getBoolean(obj2) || route2.otherFlag.getBoolean(obj2)) {
                arrayList.add(obj2);
            } else {
                arrayList2.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            return false;
        }
        final ArrayList arrayList4 = new ArrayList(set);
        ArrayList arrayList5 = new ArrayList(arrayList3);
        Collections.sort(arrayList5, new Comparator() { // from class: app.hushmessenger.extension.LocalPins$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj3, Object obj4) {
                return LocalPins.lambda$1(arrayList4, route2, obj3, obj4);
            }
        });
        List<Object> arrayList6 = new ArrayList<>(list.size());
        arrayList6.addAll(arrayList);
        arrayList6.addAll(arrayList5);
        arrayList6.addAll(arrayList2);
        if (!arrayList6.equals(list)) {
            route2.list.set(obj, route2.copyOf(arrayList6));
        }
        return true;
    }

    static /* synthetic */ int lambda$1(List list, Route route2, Object obj, Object obj2) {
        try {
            return list.indexOf(route2.key(obj)) - list.indexOf(route2.key(obj2));
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    public static boolean pinRow(boolean z, Object obj) throws PackageManager.NameNotFoundException {
        try {
            Route route2 = route();
            if (route2 != null && route2.summary.isInstance(obj) && Settings.wouldUse(KEY)) {
                String strKey = route2.key(obj);
                synchronized (LocalPins.class) {
                    if (asked().contains(strKey)) {
                        return false;
                    }
                    if (z) {
                        offered.remove(strKey);
                        return true;
                    }
                    if (!route2.flag.getBoolean(obj) && !route2.otherFlag.getBoolean(obj)) {
                        offered.add(strKey);
                        Settings.enabled(KEY);
                        return true;
                    }
                    return false;
                }
            }
            return z;
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't check a chat's Pin row", th);
            return z;
        }
    }

    public static boolean unpinRow(boolean z, Object obj) throws PackageManager.NameNotFoundException {
        boolean zContains;
        try {
            Route route2 = route();
            if (!z && route2 != null && route2.summary.isInstance(obj) && Settings.wouldUse(KEY)) {
                String strKey = route2.key(obj);
                synchronized (LocalPins.class) {
                    zContains = asked().contains(strKey);
                }
                return zContains;
            }
            return z;
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't check a chat's Unpin row", th);
            return z;
        }
    }

    public static boolean pinning(Object obj) throws PackageManager.NameNotFoundException {
        try {
            Route route2 = route();
            if (route2 != null && obj != null && Settings.enabled(KEY)) {
                String strValueOf = String.valueOf(obj);
                synchronized (LocalPins.class) {
                    if (!offered.remove(strValueOf)) {
                        return false;
                    }
                    return keep(route2, strValueOf);
                }
            }
            return false;
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't pin this chat", th);
            return false;
        }
    }

    public static boolean pinFull(Object obj) throws PackageManager.NameNotFoundException {
        try {
            Route route2 = route();
            if (route2 != null && obj != null && Settings.enabled(KEY)) {
                return keep(route2, String.valueOf(obj));
            }
            return false;
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't pin this chat", th);
            return false;
        }
    }

    public static boolean unpinning(Object obj) throws PackageManager.NameNotFoundException {
        try {
            Route route2 = route();
            if (route2 != null && obj != null && Settings.enabled(KEY)) {
                synchronized (LocalPins.class) {
                    if (!asked().remove(String.valueOf(obj))) {
                        return false;
                    }
                    save();
                    changed(route2, "local_pin_removed");
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't unpin this chat", th);
            return false;
        }
    }

    private static boolean keep(Route route2, String str) throws Throwable {
        synchronized (LocalPins.class) {
            asked();
            if (savedUnder == null) {
                return false;
            }
            pins.add(str);
            save();
            changed(route2, "local_pin_kept");
            return true;
        }
    }

    private static void changed(final Route route2, final String str) {
        final ArrayList arrayList = new ArrayList();
        synchronized (LocalPins.class) {
            Iterator<WeakReference<Object>> it = suppliers.iterator();
            while (it.hasNext()) {
                Object obj = it.next().get();
                if (obj == null) {
                    it.remove();
                } else {
                    arrayList.add(obj);
                }
            }
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: app.hushmessenger.extension.LocalPins$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                LocalPins.lambda$2(arrayList, route2, str);
            }
        });
    }

    static /* synthetic */ void lambda$2(List list, Route route2, String str) throws PackageManager.NameNotFoundException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            subscribe(route2, it.next());
        }
        Context context = Settings.appContext;
        if (context != null) {
            Toast.makeText(context, new SettingsText(context).get(str, new Object[0]), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void subscribe(Route route2, Object obj) throws PackageManager.NameNotFoundException {
        try {
            InboxRefresh.Route.of(route2.refresh, obj.getClass()).subscribe(obj);
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't refresh the chat list", th);
        }
    }

    private static boolean remember(List<WeakReference<Object>> list, Object obj) {
        Iterator<WeakReference<Object>> it = list.iterator();
        while (it.hasNext()) {
            Object obj2 = it.next().get();
            if (obj2 == null) {
                it.remove();
            } else if (obj2 == obj) {
                return false;
            }
        }
        list.add(new WeakReference<>(obj));
        return true;
    }

    private static Set<String> asked() {
        noAccountUntil = 0L;
        return saved();
    }

    static synchronized void forget() {
        pins = null;
        savedUnder = null;
        noAccountUntil = 0L;
    }

    private static Set<String> saved() {
        if (pins != null) {
            return pins;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis < noAccountUntil) {
            return new LinkedHashSet();
        }
        Context context = Settings.appContext;
        String strCurrentUser = context == null ? null : LocalSearchStore.currentUser(context.getDatabasePath(KEY).getParentFile());
        if (strCurrentUser == null || Settings.preferences == null) {
            noAccountUntil = jUptimeMillis + RELOAD_MILLIS;
            return new LinkedHashSet();
        }
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        for (String str : Settings.preferences.getString(SAVED + strCurrentUser, "").split("\n")) {
            if (!str.isEmpty()) {
                linkedHashSet.add(str);
            }
        }
        savedUnder = strCurrentUser;
        pins = linkedHashSet;
        return linkedHashSet;
    }

    private static void save() {
        if (savedUnder != null) {
            Settings.preferences.edit().putString(SAVED + savedUnder, String.join("\n", pins)).apply();
        }
    }

    private static Route route() throws ReflectiveOperationException {
        if (route != null) {
            return route;
        }
        String strPinnedChatRoute = HostScreens.pinnedChatRoute();
        if (strPinnedChatRoute == null || strPinnedChatRoute.isEmpty()) {
            return null;
        }
        route = Route.of(strPinnedChatRoute, LocalPins.class.getClassLoader());
        return route;
    }

    static final class Route {
        private final Method copyOf;
        final Field flag;
        final Field key;
        final Field list;
        final Field otherFlag;
        final String refresh;
        final Class<?> summary;

        private Route(Field field, Field field2, Field field3, Field field4, String str) throws NoSuchMethodException {
            this.summary = field.getDeclaringClass();
            this.key = field;
            this.flag = field2;
            this.otherFlag = field3;
            this.list = field4;
            this.refresh = str;
            this.copyOf = field4.getType().getMethod("copyOf", Collection.class);
        }

        static Route of(String str, ClassLoader classLoader) throws ReflectiveOperationException {
            String[] strArrSplit = str.split("\\|", -1);
            if (strArrSplit.length != 6) {
                throw new IllegalStateException("The pinned chat route has the wrong shape");
            }
            return new Route(field(strArrSplit[0], classLoader), field(strArrSplit[1], classLoader), field(strArrSplit[2], classLoader), field(strArrSplit[3], classLoader), strArrSplit[4] + "|" + strArrSplit[5]);
        }

        private static Field field(String str, ClassLoader classLoader) throws ReflectiveOperationException {
            int iIndexOf = str.indexOf(";->");
            int iIndexOf2 = str.indexOf(58, iIndexOf);
            if (!str.startsWith("L") || iIndexOf < 0 || iIndexOf2 < 0) {
                throw new IllegalStateException("The pinned chat route has the wrong shape");
            }
            Field declaredField = Class.forName(str.substring(1, iIndexOf).replace('/', '.'), false, classLoader).getDeclaredField(str.substring(iIndexOf + 3, iIndexOf2));
            declaredField.setAccessible(true);
            return declaredField;
        }

        String key(Object obj) throws IllegalAccessException {
            return String.valueOf(this.key.get(obj));
        }

        Object copyOf(List<Object> list) throws ReflectiveOperationException {
            try {
                return this.copyOf.invoke(null, list);
            } catch (InvocationTargetException e) {
                if (e.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e.getCause());
                }
                throw e;
            }
        }
    }
}
