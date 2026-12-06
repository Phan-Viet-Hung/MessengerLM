package app.hushmessenger.extension;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
public final class TabSwipe {
    private static final float COMMIT_DP = 56.0f;
    private static final float COMMIT_WIDTH = 0.15f;
    static final String KEY = "tab_swipe";
    private static final float SIDEWAYS = 1.5f;
    private static final int TAKE_SLOPS = 3;

    private TabSwipe() {
    }

    public static View wrap(View view, Object obj) {
        return InboxLook.attach(wrap(view, obj, HostScreens.tabSwipeRoute()));
    }

    static View wrap(View view, Object obj, String str) {
        SwipeFrame swipeFrame = null;
        ViewGroup.LayoutParams layoutParams = view == null ? null : view.getLayoutParams();
        if (view != null && obj != null) {
            try {
                if (view.getParent() == null && (Settings.tabSwipe() || Build.VERSION.SDK_INT >= 33) && str != null && !str.isEmpty()) {
                    Route routeOf = Route.of(str, obj.getClass());
                    SwipeFrame swipeFrame2 = new SwipeFrame(view.getContext(), routeOf, obj);
                    try {
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        if (layoutParams2 != null) {
                            swipeFrame2.setLayoutParams(layoutParams2);
                            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                        }
                        swipeFrame2.addView(view);
                        if (Build.VERSION.SDK_INT >= 33 && "X.1jY".equals(obj.getClass().getName())) {
                            swipeFrame2.glass = new StudioTabs(swipeFrame2, view, obj, routeOf);
                        }
                        return swipeFrame2;
                    } catch (Throwable th) {
                        th = th;
                        swipeFrame = swipeFrame2;
                        if (swipeFrame != null && view != null && view.getParent() == swipeFrame) {
                            swipeFrame.removeView(view);
                            view.setLayoutParams(layoutParams);
                        }
                        Settings.hookFailedPrivately(KEY, "Can't watch the home screen for a swipe", th);
                        return view;
                    }
                }
                return view;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return view;
    }

    static final class SwipeFrame extends FrameLayout {
        private boolean dockGesture;
        private float downX;
        private float downY;
        private StudioTabs glass;
        private final Object home;
        private final Route route;
        private final ScrollLabelPolicy scrollPolicy;
        private final int slop;
        private boolean taken;

        @Override // android.view.View
        protected void onWindowVisibilityChanged(int i) {
            super.onWindowVisibilityChanged(i);
            if (this.glass != null) {
                this.glass.windowVisibilityChanged(i);
            }
        }

        @Override // android.view.View
        public void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (!z || !isAttachedToWindow()) {
                return;
            }
            post(new Runnable() { // from class: app.hushmessenger.extension.TabSwipe$SwipeFrame$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m89lambda$0$apphushmessengerextensionTabSwipe$SwipeFrame();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-TabSwipe$SwipeFrame, reason: not valid java name */
        /* synthetic */ void m89lambda$0$apphushmessengerextensionTabSwipe$SwipeFrame() {
            HostScreens.studioHomeReady(this);
        }

        SwipeFrame(Context context, Route route, Object obj) {
            super(context);
            this.route = route;
            this.home = obj;
            this.slop = ViewConfiguration.get(context).getScaledTouchSlop();
            this.scrollPolicy = new ScrollLabelPolicy(getResources().getDisplayMetrics().density * 16.0f);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            int iMove;
            if (this.glass != null) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    this.scrollPolicy.down(motionEvent.getX(), motionEvent.getY(), true ^ this.glass.ownsTouch(motionEvent.getX(), motionEvent.getY()));
                } else if (motionEvent.getPointerCount() != 1 || actionMasked == TabSwipe.TAKE_SLOPS || actionMasked == 1) {
                    this.scrollPolicy.cancel();
                } else if (actionMasked == 2 && (iMove = this.scrollPolicy.move(motionEvent.getX(), motionEvent.getY())) >= 0) {
                    this.glass.setCollapsed(iMove == 0);
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            try {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    this.dockGesture = this.glass != null && this.glass.ownsTouch(motionEvent.getX(), motionEvent.getY());
                    this.downX = motionEvent.getX();
                    this.downY = motionEvent.getY();
                    this.taken = false;
                } else if (actionMasked == 2 && !this.dockGesture && !this.taken && motionEvent.getPointerCount() == 1 && Settings.enabled(TabSwipe.KEY)) {
                    float fAbs = Math.abs(motionEvent.getX() - this.downX);
                    this.taken = fAbs >= ((float) (((long) this.slop) * 3)) && fAbs > Math.abs(motionEvent.getY() - this.downY) * TabSwipe.SIDEWAYS;
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(TabSwipe.KEY, "Can't read the swipe", th);
                this.taken = false;
            }
            return this.taken || super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!this.taken) {
                return super.onTouchEvent(motionEvent);
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1) {
                this.taken = false;
                float x = motionEvent.getX() - this.downX;
                if (Math.abs(x) >= Math.max(getWidth() * TabSwipe.COMMIT_WIDTH, getResources().getDisplayMetrics().density * TabSwipe.COMMIT_DP)) {
                    step(x < 0.0f ? 1 : -1);
                }
            } else if (actionMasked == TabSwipe.TAKE_SLOPS) {
                this.taken = false;
            }
            return true;
        }

        private void step(int i) {
            try {
                Object objCurrent = this.route.current(this.home);
                List<?> listTabs = this.route.tabs(this.home);
                if (objCurrent != null && listTabs != null && !listTabs.isEmpty()) {
                    List listVisibleTabs = Settings.visibleTabs(new ArrayList(listTabs));
                    int iAt = at(listVisibleTabs, objCurrent);
                    if (iAt < 0) {
                        listVisibleTabs = new ArrayList(listTabs);
                        iAt = at(listVisibleTabs, objCurrent);
                    }
                    int i2 = i + iAt;
                    if (iAt >= 0 && i2 >= 0 && i2 < listVisibleTabs.size()) {
                        this.route.select(this.home, listVisibleTabs.get(i2));
                    }
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(TabSwipe.KEY, "Can't change the tab", th);
            }
        }

        private static int at(List<?> list, Object obj) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) == obj) {
                    return i;
                }
            }
            return -1;
        }
    }

    static final class Route {
        private final Field config;
        private final Method current;
        private final Method select;
        private final Field tabs;

        private Route(Method method, Field field, Field field2, Method method2) {
            this.current = method;
            this.config = field;
            this.tabs = field2;
            this.select = method2;
        }

        static Route of(String str, Class<?> cls) throws ReflectiveOperationException {
            String[] strArrSplit = str.split("\\|", -1);
            if (strArrSplit.length != 4) {
                throw new IllegalStateException("The tab route doesn't name four members");
            }
            String[] strArrMember = member(strArrSplit[0]);
            String[] strArrMember2 = member(strArrSplit[1]);
            String[] strArrMember3 = member(strArrSplit[2]);
            String[] strArrMember4 = member(strArrSplit[TabSwipe.TAKE_SLOPS]);
            String strDescriptor = descriptor(cls);
            if (strDescriptor.equals(strArrMember[0]) && strDescriptor.equals(strArrMember2[0]) && strDescriptor.equals(strArrMember4[0])) {
                Method declaredMethod = cls.getDeclaredMethod(strArrMember[1], new Class[0]);
                Field declaredField = cls.getDeclaredField(strArrMember2[1]);
                Class<?> returnType = declaredMethod.getReturnType();
                Method declaredMethod2 = cls.getDeclaredMethod(strArrMember4[1], returnType);
                Field declaredField2 = declaredField.getType().getDeclaredField(strArrMember3[1]);
                if (!strArrMember[2].equals("()" + descriptor(returnType)) || !strArrMember2[2].equals(":" + descriptor(declaredField.getType())) || !strArrMember3[0].equals(descriptor(declaredField.getType())) || !strArrMember3[2].equals(":Ljava/util/List;") || !strArrMember4[2].equals("(" + descriptor(returnType) + ")V") || declaredField2.getType() != List.class || Modifier.isStatic(declaredMethod.getModifiers()) || Modifier.isStatic(declaredMethod2.getModifiers()) || Modifier.isStatic(declaredField.getModifiers()) || Modifier.isStatic(declaredField2.getModifiers())) {
                    throw new IllegalStateException("The tab route has the wrong shape");
                }
                declaredMethod.setAccessible(true);
                declaredMethod2.setAccessible(true);
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                return new Route(declaredMethod, declaredField, declaredField2, declaredMethod2);
            }
            throw new IllegalStateException("The tab route doesn't name this home screen");
        }

        private static String[] member(String str) {
            int iIndexOf = str.indexOf("->");
            String strSubstring = iIndexOf < 0 ? "" : str.substring(iIndexOf + 2);
            int iIndexOf2 = strSubstring.indexOf(58);
            int iIndexOf3 = strSubstring.indexOf(40);
            if (iIndexOf2 < 0) {
                iIndexOf2 = iIndexOf3;
            } else if (iIndexOf3 >= 0) {
                iIndexOf2 = Math.min(iIndexOf2, iIndexOf3);
            }
            if (iIndexOf <= 0 || iIndexOf2 <= 0) {
                throw new IllegalStateException("The tab route isn't made of members");
            }
            return new String[]{str.substring(0, iIndexOf), strSubstring.substring(0, iIndexOf2), strSubstring.substring(iIndexOf2)};
        }

        private static String descriptor(Class<?> cls) {
            return "L" + cls.getName().replace('.', '/') + ";";
        }

        Object current(Object obj) throws Throwable {
            return call(this.current, obj, new Object[0]);
        }

        List<?> tabs(Object obj) throws IllegalAccessException {
            Object obj2 = this.config.get(obj);
            if (obj2 == null) {
                return null;
            }
            return (List) this.tabs.get(obj2);
        }

        void select(Object obj, Object obj2) throws Throwable {
            call(this.select, obj, obj2);
        }

        private static Object call(Method method, Object obj, Object... objArr) throws Throwable {
            try {
                return method.invoke(obj, objArr);
            } catch (InvocationTargetException e) {
                if (e.getCause() != null) {
                    throw e.getCause();
                }
                throw e;
            }
        }
    }
}
