package app.hushmessenger.extension;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Display;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.ToIntBiFunction;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class ChatAnimation {
    static final String BUSINESS_CHAT_ACTIVITY = "com.facebook.orca.threadview.ThreadViewActivity";
    static final int CHAT = 1;
    static final String CHAT_ACTIVITY = "com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity";
    static final long FRAME = 17;
    static final String HOLD = "hush_chat_hold";
    static final String IN = "hush_chat_in";
    static final int INBOX = 2;
    static final long KEEP = 68;
    static final String KEY = "chat_animation";
    static final long LATE = 25;
    static final String OUT = "hush_chat_out";
    static final long PENDING = 1000;
    static final String RTL = "_rtl";
    static final long SAME_PASS = 50;
    static final long SLACK = 2;
    static final long SLIDE_IN = 300;
    static final long SLIDE_OUT = 250;
    static final int SWITCH_FADE = 17432576;
    static final long WAIT = 250;
    static volatile long slidingInUntil;
    static final Map<Object, Boolean> slidIn = Collections.synchronizedMap(new WeakHashMap());
    static volatile long slidOutAt = -4611686018427387904L;
    static volatile long switchedAt = -4611686018427387904L;
    static volatile ToIntBiFunction<Context, String> animations = new ToIntBiFunction() { // from class: app.hushmessenger.extension.ChatAnimation$$ExternalSyntheticLambda0
        @Override // java.util.function.ToIntBiFunction
        public final int applyAsInt(Object obj, Object obj2) {
            Context context = (Context) obj;
            return context.getResources().getIdentifier((String) obj2, "anim", context.getPackageName());
        }
    };
    static final Map<Activity, Boolean> slidActivities = Collections.synchronizedMap(new WeakHashMap());

    private ChatAnimation() {
    }

    public static Animation create(Object obj, int i, boolean z, int i2) throws PackageManager.NameNotFoundException {
        try {
            if (i == 1) {
                return z ? open(obj, i2) : close(obj);
            }
            if (i == 2) {
                return inbox(z);
            }
            return null;
        } catch (RuntimeException e) {
            Settings.hookFailed(KEY, "Can't animate a chat", e);
            return null;
        }
    }

    static Animation open(Object obj, int i) {
        if (i == 17432576) {
            switchedAt = SystemClock.uptimeMillis();
        }
        if (i == 0 || i == 17432576 || !on()) {
            return null;
        }
        slidIn.put(obj, Boolean.TRUE);
        slidingInUntil = SystemClock.uptimeMillis() + PENDING;
        return slide(true);
    }

    static Animation close(Object obj) {
        if (slidIn.remove(obj) == null || !on() || SystemClock.uptimeMillis() - switchedAt < SAME_PASS) {
            return null;
        }
        slidOutAt = SystemClock.uptimeMillis();
        return slide(false);
    }

    static Animation inbox(boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (!z ? jUptimeMillis >= slidingInUntil : !(!slidIn.isEmpty() || jUptimeMillis - slidOutAt <= 250)) {
            return null;
        }
        if (!on()) {
            return null;
        }
        Hold hold = new Hold();
        hold.setDuration(SLIDE_IN);
        return hold;
    }

    static boolean on() {
        return ValueAnimator.areAnimatorsEnabled() && Settings.enabled(KEY);
    }

    static boolean rightToLeft() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    static Animation slide(boolean z) {
        Slide slide = new Slide(z, rightToLeft() ? -1.0f : 1.0f);
        slide.setDuration(z ? SLIDE_IN : 250L);
        slide.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f));
        return slide;
    }

    static long frame() {
        try {
            Context context = Settings.appContext;
            Display display = null;
            DisplayManager displayManager = context == null ? null : (DisplayManager) context.getSystemService(DisplayManager.class);
            if (displayManager != null) {
                display = displayManager.getDisplay(0);
            }
            float refreshRate = display == null ? 0.0f : display.getRefreshRate();
            if (refreshRate >= 30.0f && refreshRate <= 500.0f) {
                return Math.min(FRAME, Math.round(1000.0f / refreshRate));
            }
        } catch (RuntimeException e) {
        }
        return FRAME;
    }

    static long steady(Animation animation, long j, long j2, long j3) {
        if (j > 0 && animation.hasStarted() && j2 - j > (j3 * SLACK) + SLACK) {
            animation.setStartTime(((animation.getStartTime() + j2) - j) - j3);
        }
        return j2;
    }

    static boolean underWay(Animation animation, long j, long j2, long j3, long j4) {
        if (j <= 0) {
            return false;
        }
        if (j2 - j <= LATE) {
            steady(animation, j, j2, j4);
            return true;
        }
        animation.setStartTime(j2);
        return j2 - j3 >= 250;
    }

    static final class Slide extends TranslateAnimation {
        private long firstFrame;
        private final long frame;
        private final boolean in;
        private long lastFrame;
        private boolean underWay;

        Slide(boolean z, float f) {
            super(1, z ? f : 0.0f, 1, z ? 0.0f : f, 0, 0.0f, 0, 0.0f);
            this.frame = ChatAnimation.frame();
            this.in = z;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            Slide slide;
            long j2;
            if (this.underWay) {
                slide = this;
                j2 = j;
                slide.lastFrame = ChatAnimation.steady(slide, this.lastFrame, j2, this.frame);
            } else {
                slide = this;
                j2 = j;
                if (slide.lastFrame <= 0) {
                    slide.firstFrame = j2;
                }
                slide.underWay = ChatAnimation.underWay(slide, slide.lastFrame, j2, slide.firstFrame, slide.frame);
                slide.lastFrame = j2;
            }
            boolean transformation2 = super.getTransformation(j2, transformation);
            if (slide.in) {
                ChatAnimation.slidingInUntil = transformation2 ? j2 + ChatAnimation.KEEP : 0L;
            }
            return transformation2;
        }
    }

    static final class Hold extends AlphaAnimation {
        private final long frame;
        private long lastFrame;

        Hold() {
            super(1.0f, 1.0f);
            this.frame = ChatAnimation.frame();
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.lastFrame = ChatAnimation.steady(this, this.lastFrame, j, this.frame);
            return super.getTransformation(j, transformation) | (j < ChatAnimation.slidingInUntil);
        }
    }

    public static void register(Application application) {
        application.registerActivityLifecycleCallbacks(new ChatActivities());
    }

    static int[] transitions(Context context) {
        String str = rightToLeft() ? RTL : "";
        int[] iArr = {animations.applyAsInt(context, IN + str), animations.applyAsInt(context, OUT + str), animations.applyAsInt(context, HOLD)};
        for (int i = 0; i < 3; i++) {
            if (iArr[i] == 0) {
                throw new IllegalStateException("The chat slide's resources are missing");
            }
        }
        return iArr;
    }

    static boolean chatActivity(Activity activity) {
        String name = activity.getClass().getName();
        return CHAT_ACTIVITY.equals(name) || BUSINESS_CHAT_ACTIVITY.equals(name);
    }

    static final class ChatActivities implements Application.ActivityLifecycleCallbacks {
        ChatActivities() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) throws PackageManager.NameNotFoundException {
            if (bundle != null || !ChatAnimation.chatActivity(activity)) {
                return;
            }
            try {
                if (ChatAnimation.on()) {
                    int[] iArrTransitions = ChatAnimation.transitions(activity);
                    if (Build.VERSION.SDK_INT >= 34) {
                        activity.overrideActivityTransition(0, iArrTransitions[0], iArrTransitions[2]);
                    } else {
                        activity.overridePendingTransition(iArrTransitions[0], iArrTransitions[2]);
                    }
                    ChatAnimation.slidActivities.put(activity, Boolean.TRUE);
                }
            } catch (RuntimeException e) {
                Settings.hookFailed(ChatAnimation.KEY, "Can't animate a chat", e);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) throws PackageManager.NameNotFoundException {
            if (Build.VERSION.SDK_INT < 34 || !ChatAnimation.slidActivities.containsKey(activity)) {
                return;
            }
            try {
                if (ChatAnimation.on()) {
                    int[] iArrTransitions = ChatAnimation.transitions(activity);
                    activity.overrideActivityTransition(1, iArrTransitions[2], iArrTransitions[1]);
                } else {
                    activity.clearOverrideActivityTransition(1);
                }
            } catch (RuntimeException e) {
                Settings.hookFailed(ChatAnimation.KEY, "Can't animate a chat", e);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) throws PackageManager.NameNotFoundException {
            if (Build.VERSION.SDK_INT >= 34 || !activity.isFinishing() || !ChatAnimation.slidActivities.containsKey(activity)) {
                return;
            }
            try {
                if (ChatAnimation.on()) {
                    int[] iArrTransitions = ChatAnimation.transitions(activity);
                    activity.overridePendingTransition(iArrTransitions[2], iArrTransitions[1]);
                }
            } catch (RuntimeException e) {
                Settings.hookFailed(ChatAnimation.KEY, "Can't animate a chat", e);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            ChatAnimation.slidActivities.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
