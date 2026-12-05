package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.Toast;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class StoryEye {
    static final int END_DP = 12;
    static final String KEY = "story_seen_button";
    static final String OWNER = "anonymous_stories";
    static final int SIZE_DP = 40;
    static final int TOP_DP = 64;
    static final String VIEW_TAG = "hush_story_eye";
    static volatile Held held;
    private static Handler main;
    static WeakReference<Eye> shownEye;
    static WeakReference<Object> shownViewer;
    static final Map<Object, Held> heldCards = new WeakHashMap();
    static final Map<Object, Boolean> sent = new WeakHashMap();
    static final Map<Class<?>, Method> pageMethods = new WeakHashMap();
    static final Map<Class<?>, Field> cardFields = new WeakHashMap();
    static final Object UNKNOWN = new Object();
    private static final ViewTreeObserver.OnScrollChangedListener SCROLLED = new ViewTreeObserver.OnScrollChangedListener() { // from class: app.hushmessenger.extension.StoryEye$$ExternalSyntheticLambda1
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() throws PackageManager.NameNotFoundException {
            StoryEye.scrolled();
        }
    };
    private static final ThreadLocal<Boolean> replaying = new ThreadLocal<>();

    private StoryEye() {
    }

    static final class Held {
        final WeakReference<Object> card;
        final boolean flag;
        final WeakReference<Object> handler;

        Held(Object obj, Object obj2, boolean z) {
            this.handler = new WeakReference<>(obj);
            this.card = new WeakReference<>(obj2);
            this.flag = z;
        }
    }

    static boolean shown() {
        return Settings.wouldUse(OWNER) && Settings.preferences != null && Settings.preferences.getBoolean(KEY, false);
    }

    static boolean replaying() {
        return Boolean.TRUE.equals(replaying.get());
    }

    static void hold(Object obj, Object obj2, boolean z) {
        if (obj == null || obj2 == null || !shown()) {
            return;
        }
        Held held2 = new Held(obj, obj2, z);
        synchronized (heldCards) {
            heldCards.put(obj2, held2);
        }
        held = held2;
        onMain(new Runnable() { // from class: app.hushmessenger.extension.StoryEye$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                StoryEye.refresh();
            }
        });
    }

    static Held current() {
        Held held2;
        Held held3 = held;
        Object obj = held3 == null ? null : held3.card.get();
        if (obj == null) {
            return null;
        }
        Object obj2 = shownViewer == null ? null : shownViewer.get();
        Object objOnScreen = obj2 == null ? UNKNOWN : onScreen(obj2, obj.getClass());
        if (objOnScreen == UNKNOWN) {
            return held3;
        }
        if (objOnScreen == null) {
            return null;
        }
        synchronized (heldCards) {
            held2 = heldCards.get(objOnScreen);
        }
        return held2;
    }

    static Object onScreen(Object obj, Class<?> cls) throws PackageManager.NameNotFoundException {
        try {
            Method methodPageMethod = pageMethod(obj.getClass());
            if (methodPageMethod == null) {
                return UNKNOWN;
            }
            Object objInvoke = methodPageMethod.invoke(null, obj);
            if (objInvoke == null) {
                return null;
            }
            Field fieldCardField = cardField(objInvoke.getClass(), cls);
            return fieldCardField == null ? UNKNOWN : fieldCardField.get(objInvoke);
        } catch (ReflectiveOperationException | RuntimeException e) {
            Settings.hookFailedPrivately(OWNER, "Can't tell which story is on screen", e);
            return UNKNOWN;
        }
    }

    static Method pageMethod(Class<?> cls) throws PackageManager.NameNotFoundException {
        synchronized (pageMethods) {
            if (pageMethods.containsKey(cls)) {
                return pageMethods.get(cls);
            }
            Method method = null;
            boolean z = false;
            for (Class<?> superclass = cls; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Method method2 : superclass.getDeclaredMethods()) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    if (Modifier.isStatic(method2.getModifiers()) && !method2.isSynthetic() && parameterTypes.length == 1 && parameterTypes[0].isAssignableFrom(cls) && method2.getReturnType().getName().endsWith(".Fragment")) {
                        z = (method != null) | z;
                        method = method2;
                    }
                }
            }
            Method method3 = z ? null : method;
            if (method3 != null) {
                method3.setAccessible(true);
            } else {
                Settings.hookFailedPrivately(OWNER, "Can't tell which story is on screen", new NoSuchMethodException(cls.getName() + (z ? " has several pages on screen" : " has no page on screen")));
            }
            synchronized (pageMethods) {
                pageMethods.put(cls, method3);
            }
            return method3;
        }
    }

    static Field cardField(Class<?> cls, Class<?> cls2) throws PackageManager.NameNotFoundException {
        synchronized (cardFields) {
            if (cardFields.containsKey(cls)) {
                return cardFields.get(cls);
            }
            Field field = null;
            boolean z = false;
            for (Class<?> superclass = cls; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field2 : superclass.getDeclaredFields()) {
                    if (!Modifier.isStatic(field2.getModifiers()) && field2.getType() == cls2) {
                        z = (field != null) | z;
                        field = field2;
                    }
                }
            }
            Field field3 = z ? null : field;
            if (field3 != null) {
                field3.setAccessible(true);
            } else {
                Settings.hookFailedPrivately(OWNER, "Can't tell which story is on screen", new NoSuchFieldException(cls.getName() + (z ? " has several cards" : " has no card")));
            }
            synchronized (cardFields) {
                cardFields.put(cls, field3);
            }
            return field3;
        }
    }

    public static void viewerCreated(Object obj, View view) throws PackageManager.NameNotFoundException {
        if (view == null) {
            return;
        }
        try {
            if (Settings.installed.contains(OWNER)) {
                view.addOnAttachStateChangeListener(new AnonymousClass1(obj));
                if (view.isAttachedToWindow()) {
                    attach(view, obj);
                }
            }
        } catch (LinkageError | RuntimeException e) {
            Settings.hookFailed(OWNER, "Can't add the Mark as seen button", e);
        }
    }

    /* JADX INFO: renamed from: app.hushmessenger.extension.StoryEye$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnAttachStateChangeListener {
        private final /* synthetic */ Object val$viewer;

        AnonymousClass1(Object obj) {
            this.val$viewer = obj;
        }

        static /* synthetic */ void lambda$0(View view, Object obj) throws PackageManager.NameNotFoundException {
            if (view.isAttachedToWindow()) {
                StoryEye.attach(view, obj);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(final View view) {
            final Object obj = this.val$viewer;
            view.post(new Runnable() { // from class: app.hushmessenger.extension.StoryEye$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    StoryEye.AnonymousClass1.lambda$0(view, obj);
                }
            });
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) throws PackageManager.NameNotFoundException {
            StoryEye.detach(view);
        }
    }

    static void attach(View view, Object obj) throws PackageManager.NameNotFoundException {
        try {
            View rootView = view.getRootView();
            if (rootView instanceof FrameLayout) {
                FrameLayout frameLayout = (FrameLayout) rootView;
                shownViewer = obj == null ? null : new WeakReference<>(obj);
                ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(SCROLLED);
                    viewTreeObserver.addOnScrollChangedListener(SCROLLED);
                }
                Eye eye = (Eye) frameLayout.findViewWithTag(VIEW_TAG);
                if (eye == null) {
                    eye = new Eye(frameLayout.getContext());
                    eye.setTag(VIEW_TAG);
                    eye.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.StoryEye$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) throws PackageManager.NameNotFoundException {
                            StoryEye.clicked(view2);
                        }
                    });
                    float f = frameLayout.getResources().getDisplayMetrics().density;
                    int iRound = Math.round(40.0f * f);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iRound, iRound, 8388661);
                    WindowInsets rootWindowInsets = frameLayout.getRootWindowInsets();
                    layoutParams.topMargin = (rootWindowInsets == null ? 0 : rootWindowInsets.getSystemWindowInsetTop()) + Math.round(64.0f * f);
                    layoutParams.setMarginEnd(Math.round(f * 12.0f));
                    frameLayout.addView(eye, layoutParams);
                }
                shownEye = new WeakReference<>(eye);
                refresh();
            }
        } catch (RuntimeException e) {
            Settings.hookFailed(OWNER, "Can't add the Mark as seen button", e);
        }
    }

    static void detach(View view) throws PackageManager.NameNotFoundException {
        try {
            View rootView = view.getRootView();
            final Eye eye = rootView == null ? null : (Eye) rootView.findViewWithTag(VIEW_TAG);
            Eye eye2 = shownEye == null ? null : shownEye.get();
            if (eye2 == null || eye2 == eye) {
                shownEye = null;
                shownViewer = null;
                held = null;
                synchronized (heldCards) {
                    heldCards.clear();
                }
            }
            ViewTreeObserver viewTreeObserver = rootView != null ? rootView.getViewTreeObserver() : null;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnScrollChangedListener(SCROLLED);
            }
            if (eye == null) {
                return;
            }
            eye.setVisibility(8);
            mainHandler().post(new Runnable() { // from class: app.hushmessenger.extension.StoryEye$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StoryEye.lambda$3(eye);
                }
            });
        } catch (RuntimeException e) {
            Settings.hookFailed(OWNER, "Can't take the Mark as seen button off", e);
        }
    }

    static /* synthetic */ void lambda$3(Eye eye) {
        if ((shownEye == null ? null : shownEye.get()) == eye || !(eye.getParent() instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) eye.getParent()).removeView(eye);
    }

    static void refresh() {
        boolean zContainsKey;
        Eye eye = shownEye == null ? null : shownEye.get();
        if (eye == null) {
            return;
        }
        Held heldCurrent = current();
        Object obj = heldCurrent != null ? heldCurrent.card.get() : null;
        if (obj == null || !shown()) {
            eye.setVisibility(8);
            return;
        }
        synchronized (sent) {
            zContainsKey = sent.containsKey(obj);
        }
        eye.show(zContainsKey, label(eye.getContext(), zContainsKey ? "story_seen_done" : "story_seen"));
        eye.setVisibility(0);
    }

    static void clicked(View view) throws PackageManager.NameNotFoundException {
        try {
            boolean zMarkSeen = markSeen();
            refresh();
            Context context = view.getContext();
            Toast.makeText(context, label(context, zMarkSeen ? "story_seen_done" : "story_seen_nothing"), 0).show();
        } catch (Throwable th) {
            Settings.hookFailed(OWNER, "Can't mark the story seen", th);
        }
    }

    static void scrolled() throws PackageManager.NameNotFoundException {
        try {
            refresh();
        } catch (RuntimeException e) {
            Settings.hookFailed(OWNER, "Can't show the Mark as seen button", e);
        }
    }

    static boolean markSeen() throws ReflectiveOperationException {
        Held heldCurrent = current();
        Object obj = heldCurrent == null ? null : heldCurrent.handler.get();
        Object obj2 = heldCurrent != null ? heldCurrent.card.get() : null;
        if (obj == null || obj2 == null) {
            return false;
        }
        synchronized (sent) {
            if (sent.containsKey(obj2)) {
                return false;
            }
            Method methodMarkRead = markRead(obj.getClass(), obj2);
            if (methodMarkRead == null) {
                return false;
            }
            replaying.set(Boolean.TRUE);
            try {
                methodMarkRead.invoke(obj, obj2, Boolean.valueOf(heldCurrent.flag));
                replaying.remove();
                synchronized (sent) {
                    sent.put(obj2, Boolean.TRUE);
                }
                return true;
            } catch (Throwable th) {
                replaying.remove();
                throw th;
            }
        }
    }

    static Method markRead(Class<?> cls, Object obj) {
        Method method = null;
        while (cls != null && cls != Object.class) {
            for (Method method2 : cls.getDeclaredMethods()) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                if (!Modifier.isStatic(method2.getModifiers()) && !method2.isSynthetic() && method2.getReturnType() == Void.TYPE && parameterTypes.length == 2 && parameterTypes[0].isInstance(obj) && parameterTypes[1] == Boolean.TYPE) {
                    if (method != null) {
                        return null;
                    }
                    method = method2;
                }
            }
            cls = cls.getSuperclass();
        }
        if (method != null) {
            method.setAccessible(true);
        }
        return method;
    }

    static String label(Context context, String str) {
        return context == null ? SettingsText.ENGLISH.get(str) : new SettingsText(context).get(str, new Object[0]);
    }

    private static Handler mainHandler() {
        Handler handler = main;
        if (handler == null) {
            Handler handler2 = new Handler(Looper.getMainLooper());
            main = handler2;
            return handler2;
        }
        return handler;
    }

    private static void onMain(final Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            mainHandler().post(new Runnable() { // from class: app.hushmessenger.extension.StoryEye$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    StoryEye.lambda$4(runnable);
                }
            });
        }
    }

    static /* synthetic */ void lambda$4(Runnable runnable) throws PackageManager.NameNotFoundException {
        try {
            runnable.run();
        } catch (RuntimeException e) {
            Settings.hookFailed(OWNER, "Can't show the Mark as seen button", e);
        }
    }

    static final class Eye extends View {
        private final Paint back;
        boolean done;
        private final Paint line;
        private final Path outline;
        private final Paint pupil;

        Eye(Context context) {
            super(context);
            this.back = new Paint(1);
            this.line = new Paint(1);
            this.pupil = new Paint(1);
            this.outline = new Path();
            this.back.setColor(1711276032);
            this.line.setColor(-1);
            this.line.setStyle(Paint.Style.STROKE);
            this.line.setStrokeCap(Paint.Cap.ROUND);
            this.line.setStrokeJoin(Paint.Join.ROUND);
            this.pupil.setColor(-1);
            setClickable(true);
            setFocusable(true);
            setImportantForAccessibility(1);
        }

        void show(boolean z, String str) {
            this.done = z;
            setContentDescription(str);
            setAlpha(z ? 0.6f : 1.0f);
            invalidate();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            float fMin = Math.min(width, height) / 2.0f;
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            canvas.drawCircle(f, f2, fMin, this.back);
            float f3 = 0.58f * fMin;
            float f4 = 0.62f * fMin;
            this.line.setStrokeWidth(0.11f * fMin);
            this.outline.reset();
            float f5 = f - f3;
            this.outline.moveTo(f5, f2);
            this.outline.quadTo(f, f2 - f4, f + f3, f2);
            this.outline.quadTo(f, f4 + f2, f5, f2);
            this.outline.close();
            canvas.drawPath(this.outline, this.line);
            canvas.drawCircle(f, f2, fMin * 0.17f, this.pupil);
            if (!this.done) {
                float f6 = f3 * 0.8f;
                canvas.drawLine(f - f6, f2 - f6, f + f6, f2 + f6, this.line);
            }
        }
    }
}
