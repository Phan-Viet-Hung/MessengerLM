package app.hushmessenger.extension;

import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class InboxRefresh {
    static final String KEY = "people";
    static final long[] CHECKS_MS = {600, 1500, 3500, 8000};
    static final List<WeakReference<Object>> tracked = new ArrayList();

    private InboxRefresh() {
    }

    public static void onInboxItems(Object obj) throws PackageManager.NameNotFoundException {
        refresh(obj, HostScreens.inboxRefreshRoute());
    }

    static void refresh(Object obj, String str) throws PackageManager.NameNotFoundException {
        if (obj == null || str == null) {
            return;
        }
        try {
            if (!str.isEmpty() && Settings.wouldUse(KEY) && firstSight(obj)) {
                final Route routeOf = Route.of(str, obj.getClass());
                final WeakReference weakReference = new WeakReference(obj);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: app.hushmessenger.extension.InboxRefresh$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() throws PackageManager.NameNotFoundException {
                        InboxRefresh.check(weakReference, routeOf, 0);
                    }
                }, CHECKS_MS[0]);
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't schedule the chat list refresh", th);
        }
    }

    private static synchronized boolean firstSight(Object obj) {
        Iterator<WeakReference<Object>> it = tracked.iterator();
        while (it.hasNext()) {
            Object obj2 = it.next().get();
            if (obj2 == null) {
                it.remove();
            } else if (obj2 == obj) {
                return false;
            }
        }
        tracked.add(new WeakReference<>(obj));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void check(final WeakReference<Object> weakReference, final Route route, int i) throws PackageManager.NameNotFoundException {
        try {
            Object obj = weakReference.get();
            if (obj != null && route.listed(obj) == 0 && Settings.enabled(KEY)) {
                route.subscribe(obj);
                final int i2 = i + 1;
                if (i2 < CHECKS_MS.length) {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: app.hushmessenger.extension.InboxRefresh$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() throws PackageManager.NameNotFoundException {
                            InboxRefresh.check(weakReference, route, i2);
                        }
                    }, CHECKS_MS[i2] - CHECKS_MS[i]);
                }
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't refresh the chat list", th);
        }
    }

    static final class Route {
        private final Field listed;
        private final Method subscribe;

        private Route(Method method, Field field) {
            this.subscribe = method;
            this.listed = field;
        }

        static Route of(String str, Class<?> cls) throws ReflectiveOperationException {
            String str2 = "L" + cls.getName().replace('.', '/') + ";";
            String[] strArrSplit = str.split("\\|", -1);
            String str3 = "(" + str2 + "Z)V";
            if (strArrSplit.length != 2 || !strArrSplit[0].startsWith(str2 + "->") || !strArrSplit[0].endsWith(str3) || !strArrSplit[1].startsWith(str2 + "->") || !strArrSplit[1].endsWith(":I")) {
                throw new IllegalStateException("The chat list route doesn't name this supplier");
            }
            String strSubstring = strArrSplit[0].substring(str2.length() + 2, strArrSplit[0].length() - str3.length());
            String strSubstring2 = strArrSplit[1].substring(str2.length() + 2, strArrSplit[1].length() - 2);
            Method declaredMethod = cls.getDeclaredMethod(strSubstring, cls, Boolean.TYPE);
            Field declaredField = cls.getDeclaredField(strSubstring2);
            if (!Modifier.isStatic(declaredMethod.getModifiers()) || declaredMethod.getReturnType() != Void.TYPE || Modifier.isStatic(declaredField.getModifiers()) || declaredField.getType() != Integer.TYPE) {
                throw new IllegalStateException("The chat list route has the wrong shape");
            }
            declaredMethod.setAccessible(true);
            declaredField.setAccessible(true);
            return new Route(declaredMethod, declaredField);
        }

        int listed(Object obj) throws IllegalAccessException {
            return this.listed.getInt(obj);
        }

        void subscribe(Object obj) throws Throwable {
            try {
                this.subscribe.invoke(null, obj, true);
            } catch (InvocationTargetException e) {
                if (e.getCause() == null) {
                    throw e;
                }
                throw e.getCause();
            }
        }
    }
}
