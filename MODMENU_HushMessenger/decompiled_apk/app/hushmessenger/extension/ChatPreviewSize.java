package app.hushmessenger.extension;

import android.animation.ValueAnimator;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Predicate;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class ChatPreviewSize {
    static final String KEY = "chat_preview_size";
    static final float SHARE = 0.65f;
    private static long pendingUntil;
    private static final Map<View, Long> previews = new WeakHashMap();

    public static boolean blocked(boolean z) {
        return z && !Settings.wouldUse("chat_preview");
    }

    public static boolean skipPrewarm(boolean z) {
        return z && Settings.wouldUse("chat_preview");
    }

    public static synchronized void begin() {
        if (Settings.running() && Settings.wouldUse("chat_preview")) {
            pendingUntil = SystemClock.uptimeMillis() + 3000;
        }
    }

    private ChatPreviewSize() {
    }

    static synchronized boolean privatePreview() {
        if (Settings.running() && Settings.wouldUse("chat_preview")) {
            final long jUptimeMillis = SystemClock.uptimeMillis();
            previews.entrySet().removeIf(new Predicate() { // from class: app.hushmessenger.extension.ChatPreviewSize$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ChatPreviewSize.lambda$0(jUptimeMillis, (Map.Entry) obj);
                }
            });
            return jUptimeMillis < pendingUntil || !previews.isEmpty();
        }
        return false;
    }

    static /* synthetic */ boolean lambda$0(long j, Map.Entry entry) {
        return !((View) entry.getKey()).isAttachedToWindow() && j - ((Long) entry.getValue()).longValue() > 1500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void released(View view) {
        previews.remove(view);
        if (previews.isEmpty()) {
            pendingUntil = 0L;
        }
    }

    private static void watchPreview(View view) {
        synchronized (ChatPreviewSize.class) {
            previews.put(view, Long.valueOf(SystemClock.uptimeMillis()));
            pendingUntil = 0L;
        }
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: app.hushmessenger.extension.ChatPreviewSize.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
                synchronized (ChatPreviewSize.class) {
                    ChatPreviewSize.previews.put(view2, Long.valueOf(SystemClock.uptimeMillis()));
                    ChatPreviewSize.pendingUntil = 0L;
                }
                if (ValueAnimator.areAnimatorsEnabled()) {
                    ViewParent parent = view2.getParent();
                    View view3 = parent instanceof ViewGroup ? (ViewGroup) parent : view2;
                    ViewParent parent2 = view2.getParent();
                    int i = 0;
                    while (parent2 instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) parent2;
                        int i2 = i + 1;
                        if (i < 4) {
                            if ((viewGroup instanceof LinearLayout) && viewGroup.getChildCount() > 1) {
                                view3 = viewGroup;
                                break;
                            } else {
                                parent2 = viewGroup.getParent();
                                i = i2;
                            }
                        } else {
                            break;
                        }
                    }
                    view3.animate().cancel();
                    view3.setAlpha(0.0f);
                    view3.setScaleX(0.94f);
                    view3.setScaleY(0.94f);
                    view3.setTranslationY(view2.getResources().getDisplayMetrics().density * 14.0f);
                    view3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setDuration(280L).setInterpolator(new PathInterpolator(0.2f, 1.0f, 0.3f, 1.0f)).start();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                ChatPreviewSize.released(view2);
            }
        });
    }

    public static int height(int i, int i2) throws PackageManager.NameNotFoundException {
        if (i2 > 0) {
            try {
                if (Settings.enabled(KEY)) {
                    return Math.max(i, Math.round(i2 * SHARE));
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Couldn't size the chat preview", th);
                return i;
            }
        }
        return i;
    }

    public static int least(int i, int i2) throws PackageManager.NameNotFoundException {
        try {
            return Settings.wouldUse(KEY) ? i2 : i;
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Couldn't size the chat preview", th);
            return i;
        }
    }

    public static void tapLayer(View view) throws PackageManager.NameNotFoundException {
        if (view != null) {
            try {
                if (!Settings.enabled(KEY) && !Settings.enabled("chat_preview")) {
                    return;
                }
                watchPreview(view);
                view.setOnTouchListener(new Drag(ViewConfiguration.get(view.getContext()).getScaledTouchSlop()));
            } catch (Throwable th) {
                Settings.hookFailedPrivately(KEY, "Couldn't let the chat preview scroll", th);
            }
        }
    }

    static final class Drag implements View.OnTouchListener {
        private MotionEvent down;
        private boolean dragging;
        private final int slop;
        private View target;

        Drag(int i) {
            this.slop = i;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws PackageManager.NameNotFoundException {
            try {
                return handle(view, motionEvent);
            } catch (Throwable th) {
                reset();
                Settings.hookFailedPrivately(ChatPreviewSize.KEY, "Couldn't scroll the chat preview", th);
                return false;
            }
        }

        private boolean handle(View view, MotionEvent motionEvent) {
            switch (motionEvent.getActionMasked()) {
                case 0:
                    reset();
                    this.down = MotionEvent.obtain(motionEvent);
                    return false;
                case TonePalette.NEUTRAL /* 1 */:
                case 3:
                    boolean z = this.dragging;
                    if (z) {
                        forward(view, motionEvent);
                    } else if (motionEvent.getActionMasked() == 1) {
                        ChatPreviewSize.released(view);
                    }
                    reset();
                    return z;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    if (!this.dragging && !start(view, motionEvent)) {
                        return false;
                    }
                    forward(view, motionEvent);
                    return true;
                default:
                    if (!this.dragging) {
                        return false;
                    }
                    forward(view, motionEvent);
                    return true;
            }
        }

        private boolean start(View view, MotionEvent motionEvent) {
            View viewChatUnder;
            if (this.down == null || Math.hypot(motionEvent.getX() - this.down.getX(), motionEvent.getY() - this.down.getY()) <= this.slop || (viewChatUnder = chatUnder(view, this.down)) == null) {
                return false;
            }
            this.target = viewChatUnder;
            this.dragging = true;
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            try {
                view.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                ViewParent parent = view.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                forward(view, this.down);
                return true;
            } catch (Throwable th) {
                motionEventObtain.recycle();
                throw th;
            }
        }

        static View chatUnder(View view, MotionEvent motionEvent) {
            if (!(view.getParent() instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int iIndexOfChild = viewGroup.indexOfChild(view) - 1; iIndexOfChild >= 0; iIndexOfChild--) {
                View childAt = viewGroup.getChildAt(iIndexOfChild);
                if (childAt != null && childAt.getVisibility() == 0) {
                    float x = (motionEvent.getX() + view.getX()) - childAt.getX();
                    float y = (motionEvent.getY() + view.getY()) - childAt.getY();
                    if (x < 0.0f || y < 0.0f || x >= childAt.getWidth() || y >= childAt.getHeight()) {
                        return null;
                    }
                    return childAt;
                }
            }
            return null;
        }

        private void forward(View view, MotionEvent motionEvent) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.offsetLocation(view.getX() - this.target.getX(), view.getY() - this.target.getY());
            try {
                this.target.dispatchTouchEvent(motionEventObtain);
            } finally {
                motionEventObtain.recycle();
            }
        }

        private void reset() {
            if (this.down != null) {
                this.down.recycle();
            }
            this.down = null;
            this.target = null;
            this.dragging = false;
        }
    }
}
