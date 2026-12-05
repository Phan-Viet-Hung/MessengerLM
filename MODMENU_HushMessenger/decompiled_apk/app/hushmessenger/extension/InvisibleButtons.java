package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inspector.WindowInspector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.LongSupplier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class InvisibleButtons {
    static final String HIDDEN = "invisible_buttons_hidden";
    static final String KEY = "invisible_buttons";
    static final String LEVELS = "invisible_buttons_levels";
    static final long LOOK_MS = 400;
    private static final int MAX_NAME = 60;
    private static final String OURS = "app.hushmessenger.";
    static final int REMEMBERED = 80;
    private static final String SEEN = "invisible_buttons_seen";
    private static volatile int generation;
    private static Application.ActivityLifecycleCallbacks screens;
    private static Application watching;
    static final int[] LEVELS_OFFERED = {0, 25, 50, 75, 100};
    private static final Map<View, Boolean> watched = new WeakHashMap();
    private static final Map<View, float[]> dimmed = new WeakHashMap();
    private static final Map<View, Long> lastLook = new WeakHashMap();
    private static final Map<View, Integer> lookedAt = new WeakHashMap();
    static LongSupplier clock = new InvisibleButtons$$ExternalSyntheticLambda1();

    private InvisibleButtons() {
    }

    static void resetForTests() {
        if (watching != null) {
            watching.unregisterActivityLifecycleCallbacks(screens);
        }
        watching = null;
        screens = null;
        watched.clear();
        dimmed.clear();
        lastLook.clear();
        lookedAt.clear();
        generation = 0;
        clock = new InvisibleButtons$$ExternalSyntheticLambda1();
    }

    static void register(Application application) {
        if (application == null || watching != null) {
            return;
        }
        screens = new Screens();
        watching = application;
        application.registerActivityLifecycleCallbacks(screens);
    }

    private static final class Screens implements Application.ActivityLifecycleCallbacks {
        private Screens() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) throws PackageManager.NameNotFoundException {
            InvisibleButtons.screenShown(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }
    }

    static void screenShown(Activity activity) throws PackageManager.NameNotFoundException {
        View viewPeekDecorView;
        if (activity == null) {
            return;
        }
        try {
            if (ours(activity) || activity.getWindow() == null || (viewPeekDecorView = activity.getWindow().peekDecorView()) == null) {
                return;
            }
            watch(viewPeekDecorView, false);
            if (viewPeekDecorView.isAttachedToWindow()) {
                look(viewPeekDecorView, true);
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't look over the screen's buttons", th);
        }
    }

    public static void chatShown(Object obj, View view) throws PackageManager.NameNotFoundException {
        if (view == null) {
            return;
        }
        try {
            watch(view, false);
            if (view.isAttachedToWindow()) {
                look(view, true);
            }
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't look over the chat's buttons", th);
        }
    }

    private static void watch(final View view, boolean z) {
        if (watched.containsKey(view)) {
            return;
        }
        watched.put(view, Boolean.valueOf(z));
        final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: app.hushmessenger.extension.InvisibleButtons$$ExternalSyntheticLambda2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws PackageManager.NameNotFoundException {
                InvisibleButtons.look(view, false);
            }
        };
        final ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: app.hushmessenger.extension.InvisibleButtons$$ExternalSyntheticLambda3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z2) {
                InvisibleButtons.lambda$3(view, z2);
            }
        };
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: app.hushmessenger.extension.InvisibleButtons.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) throws PackageManager.NameNotFoundException {
                InvisibleButtons.listen(view2, onGlobalLayoutListener, onWindowFocusChangeListener);
                InvisibleButtons.look(view2, true);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
                viewTreeObserver.removeOnWindowFocusChangeListener(onWindowFocusChangeListener);
                InvisibleButtons.give(view2);
            }
        });
        if (view.isAttachedToWindow()) {
            listen(view, onGlobalLayoutListener, onWindowFocusChangeListener);
        }
    }

    static /* synthetic */ void lambda$3(View view, boolean z) {
        if (!z) {
            view.post(new Runnable() { // from class: app.hushmessenger.extension.InvisibleButtons$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    InvisibleButtons.findMenus();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void listen(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        viewTreeObserver.addOnWindowFocusChangeListener(onWindowFocusChangeListener);
    }

    static void findMenus() throws PackageManager.NameNotFoundException {
        try {
            if (Build.VERSION.SDK_INT >= 29 && Settings.wouldUse(KEY)) {
                for (View view : WindowInspector.getGlobalWindowViews()) {
                    if (view != null && !watched.containsKey(view) && isMenu(view) && !ours(view.getContext())) {
                        watch(view, true);
                        if (view.isAttachedToWindow()) {
                            look(view, true);
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't look over Messenger's menus", th);
        }
    }

    static boolean isMenu(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams)) {
            return false;
        }
        int i = ((WindowManager.LayoutParams) layoutParams).type;
        if (i != 2) {
            return i >= 1000 && i <= 1999;
        }
        return true;
    }

    static boolean ours(Context context) {
        for (int i = 0; context != null && i < 16; i++) {
            if (context instanceof Activity) {
                return context.getClass().getName().startsWith(OURS);
            }
            if (!(context instanceof ContextWrapper)) {
                return false;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void look(View view, boolean z) throws PackageManager.NameNotFoundException {
        if (view == null) {
            return;
        }
        try {
            if (!Settings.wouldUse(KEY)) {
                give(view);
                return;
            }
            long asLong = clock.getAsLong();
            Long l = lastLook.get(view);
            Integer num = lookedAt.get(view);
            boolean zDim = false;
            boolean z2 = num == null || num.intValue() != generation;
            if (z || z2 || l == null || asLong - l.longValue() >= LOOK_MS) {
                lastLook.put(view, Long.valueOf(asLong));
                lookedAt.put(view, Integer.valueOf(generation));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                collect(view, linkedHashMap, Boolean.TRUE.equals(watched.get(view)));
                remember(linkedHashMap.values());
                Map<String, Integer> mapLevels = levels();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Integer num2 = mapLevels.get(entry.getValue());
                    if (num2 != null) {
                        zDim |= dim((View) entry.getKey(), num2.intValue() / 100.0f);
                    } else {
                        restore((View) entry.getKey());
                    }
                }
                if (zDim) {
                    Settings.enabled(KEY);
                }
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't look over the buttons", th);
        }
    }

    private static void collect(View view, Map<View, String> map, boolean z) {
        String strNameOf;
        if (view.getVisibility() != 0) {
            return;
        }
        if (!ChatJump.isList(view.getClass()) || (z && !scrolls(view))) {
            if ((view.isClickable() || view.isLongClickable()) && view.getWidth() > 0 && view.getHeight() > 0 && (strNameOf = nameOf(view)) != null) {
                map.put(view, strNameOf);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    collect(viewGroup.getChildAt(i), map, z);
                }
            }
        }
    }

    private static boolean scrolls(View view) {
        return view.canScrollVertically(1) || view.canScrollVertically(-1) || view.canScrollHorizontally(1) || view.canScrollHorizontally(-1);
    }

    static String nameOf(View view) {
        CharSequence contentDescription = view.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = view.createAccessibilityNodeInfo();
            if (accessibilityNodeInfoCreateAccessibilityNodeInfo == null) {
                return null;
            }
            try {
                contentDescription = accessibilityNodeInfoCreateAccessibilityNodeInfo.getContentDescription();
                accessibilityNodeInfoCreateAccessibilityNodeInfo.recycle();
            } catch (Throwable th) {
                accessibilityNodeInfoCreateAccessibilityNodeInfo.recycle();
                throw th;
            }
        }
        if (TextUtils.isEmpty(contentDescription)) {
            return null;
        }
        String strTrim = contentDescription.toString().replace('\n', ' ').replace('\r', ' ').trim();
        while (strTrim.contains("  ")) {
            strTrim = strTrim.replace("  ", " ");
        }
        if (strTrim.isEmpty() || strTrim.length() > MAX_NAME) {
            return null;
        }
        return strTrim;
    }

    private static boolean dim(View view, float f) {
        float[] fArr = dimmed.get(view);
        if (fArr == null) {
            Map<View, float[]> map = dimmed;
            float[] fArr2 = {view.getAlpha(), Float.NaN};
            map.put(view, fArr2);
            fArr = fArr2;
        } else if (view.getAlpha() != fArr[1]) {
            fArr[0] = view.getAlpha();
        }
        fArr[1] = fArr[0] * f;
        if (view.getAlpha() != fArr[1]) {
            view.setAlpha(fArr[1]);
        }
        return true;
    }

    private static void restore(View view) {
        float[] fArrRemove = dimmed.remove(view);
        if (fArrRemove == null || view.getAlpha() != fArrRemove[1]) {
            return;
        }
        view.setAlpha(fArrRemove[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void give(View view) {
        if (dimmed.isEmpty()) {
            return;
        }
        restore(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                give(viewGroup.getChildAt(i));
            }
        }
    }

    static List<String> seen() {
        return ChatMenuItems.split(Settings.preferences.getString(SEEN, ""));
    }

    static List<String> listed() {
        List<String> listSeen = seen();
        for (String str : levels().keySet()) {
            if (!listSeen.contains(str)) {
                listSeen.add(str);
            }
        }
        return listSeen;
    }

    static Map<String, Integer> levels() {
        Integer numPercent;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> it = ChatMenuItems.split(Settings.preferences.getString(HIDDEN, "")).iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), 0);
        }
        for (String str : ChatMenuItems.split(Settings.preferences.getString(LEVELS, ""))) {
            int iIndexOf = str.indexOf(9);
            if (iIndexOf > 0 && iIndexOf != str.length() - 1 && (numPercent = percent(str.substring(0, iIndexOf))) != null && numPercent.intValue() < 100) {
                linkedHashMap.put(str.substring(iIndexOf + 1), numPercent);
            }
        }
        return linkedHashMap;
    }

    private static Integer percent(String str) {
        if (str.isEmpty() || str.length() > 3) {
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) < '0' || str.charAt(i) > '9') {
                return null;
            }
        }
        return Integer.valueOf(Integer.parseInt(str));
    }

    static int level(String str) {
        Integer num = levels().get(str);
        if (num == null) {
            return 100;
        }
        return num.intValue();
    }

    static void setLevel(String str, int i) {
        Map<String, Integer> mapLevels = levels();
        Integer num = mapLevels.get(str);
        if (i >= 100) {
            if (num == null) {
                return;
            } else {
                mapLevels.remove(str);
            }
        } else {
            int iMax = Math.max(0, i);
            if (num != null && num.intValue() == iMax) {
                return;
            } else {
                mapLevels.put(str, Integer.valueOf(iMax));
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Integer> entry : mapLevels.entrySet()) {
            arrayList.add(String.valueOf(entry.getValue()) + "\t" + entry.getKey());
        }
        Settings.preferences.edit().putString(LEVELS, String.join("\n", arrayList)).remove(HIDDEN).apply();
        generation++;
    }

    private static void remember(Collection<String> collection) {
        List<String> listSeen = seen();
        int i = 0;
        boolean z = false;
        for (String str : collection) {
            if (!listSeen.contains(str)) {
                listSeen.add(str);
                z = true;
            }
        }
        if (z) {
            Map<String, Integer> mapLevels = levels();
            while (listSeen.size() > REMEMBERED && i < listSeen.size()) {
                if (mapLevels.containsKey(listSeen.get(i))) {
                    i++;
                } else {
                    listSeen.remove(i);
                }
            }
            SharedPreferences.Editor editorEdit = Settings.preferences.edit();
            editorEdit.putString(SEEN, String.join("\n", listSeen));
            editorEdit.apply();
        }
    }
}
