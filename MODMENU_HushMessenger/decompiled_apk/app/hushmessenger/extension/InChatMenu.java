package app.hushmessenger.extension;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class InChatMenu implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    static final int STILL_FRAMES = 2;
    static final long WAIT_MS = 1500;
    private final boolean blur;
    private final boolean card;
    private final FrameLayout chat;
    private View floating;
    private Lift lift;
    private final View menu;
    private ViewTreeObserver observer;
    private View raised;
    private float raisedTo;
    private View row;
    private int still;
    static final int SHADE = Color.argb(Math.round(63.75f), 0, 0, 0);
    static final Set<View> up = Collections.newSetFromMap(new WeakHashMap());
    private final List<View> blurred = new ArrayList();
    private boolean waiting = true;
    private final Rect seen = new Rect();
    private final long deadline = SystemClock.uptimeMillis() + WAIT_MS;

    private InChatMenu(View view, FrameLayout frameLayout, boolean z, boolean z2) {
        this.menu = view;
        this.chat = frameLayout;
        this.blur = z;
        this.card = z2;
    }

    static boolean isUp(View view) {
        View rootView = view.getRootView();
        for (View view2 : up) {
            if (view2.isAttachedToWindow() && view2.getRootView() == rootView) {
                return true;
            }
        }
        return false;
    }

    static void shown(View view) throws PackageManager.NameNotFoundException {
        if (view != null) {
            try {
                if (!(view.getParent() instanceof FrameLayout)) {
                    return;
                }
                boolean z = Build.VERSION.SDK_INT >= 31 && Settings.enabled("menu_blur");
                boolean zWanted = FloatingMenu.wanted();
                if (z || zWanted) {
                    InChatMenu inChatMenu = new InChatMenu(view, (FrameLayout) view.getParent(), z, zWanted);
                    inChatMenu.observer = view.getViewTreeObserver();
                    inChatMenu.observer.addOnPreDrawListener(inChatMenu);
                    view.addOnAttachStateChangeListener(inChatMenu);
                }
            } catch (Throwable th) {
                Settings.hookFailedPrivately("menu_blur", "Couldn't blur behind a message's menu", th);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() throws PackageManager.NameNotFoundException {
        try {
            if (!this.waiting) {
                keepRaised();
                return true;
            }
            if (this.menu.isAttachedToWindow() && SystemClock.uptimeMillis() <= this.deadline) {
                if (!settled()) {
                    this.menu.postInvalidateOnAnimation();
                    return true;
                }
                this.waiting = false;
                dress();
                if (this.raised == null) {
                    stop();
                }
                return false;
            }
            stop();
            return true;
        } catch (Throwable th) {
            stop();
            undo();
            Settings.hookFailedPrivately("menu_blur", "Couldn't blur behind a message's menu", th);
            return true;
        }
    }

    private boolean settled() {
        ViewGroup viewGroupActionBar;
        View viewEmojiRow;
        if (this.menu.getParent() != this.chat || this.menu.getWidth() <= 0 || this.chat.getWidth() <= 0 || (viewGroupActionBar = FloatingMenu.actionBar(this.menu)) == null || (viewEmojiRow = FloatingMenu.emojiRow(this.menu, viewGroupActionBar, FloatingMenu.bounds.apply(this.chat))) == null) {
            return false;
        }
        Rect rectResting = FloatingMenu.resting(viewEmojiRow);
        this.still = (viewEmojiRow == this.row && rectResting.equals(this.seen)) ? this.still + 1 : 0;
        this.row = viewEmojiRow;
        this.seen.set(rectResting);
        return this.still >= 2;
    }

    private void dress() {
        IntConsumer intConsumer;
        up.add(this.menu);
        float f = this.chat.getResources().getDisplayMetrics().density;
        if (this.blur) {
            View viewPressed = FloatingMenu.pressed(this.chat, this.menu, this.seen, f);
            float fRound = Math.round(f * 24.0f);
            for (int i = 0; i < this.chat.getChildCount(); i++) {
                View childAt = this.chat.getChildAt(i);
                if (childAt != this.menu) {
                    MenuBlur.screenEffect.accept(childAt, Float.valueOf(fRound));
                    this.blurred.add(childAt);
                }
            }
            this.lift = new Lift(this.chat.getContext(), viewPressed);
            this.chat.addView(this.lift, this.chat.indexOfChild(this.menu), new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.card) {
            View view = this.menu;
            FrameLayout frameLayout = this.chat;
            if (this.lift == null) {
                intConsumer = null;
            } else {
                final Lift lift = this.lift;
                lift.getClass();
                intConsumer = new IntConsumer() { // from class: app.hushmessenger.extension.InChatMenu$$ExternalSyntheticLambda1
                    @Override // java.util.function.IntConsumer
                    public final void accept(int i2) {
                        lift.raise(i2);
                    }
                };
            }
            this.floating = FloatingMenu.dress(view, frameLayout, intConsumer);
            if (this.lift == null || this.lift.rise <= 0) {
                return;
            }
            this.raised = this.row;
            this.raisedTo = this.row.getTranslationY();
        }
    }

    private void keepRaised() {
        View view = this.raised;
        if (view == null || view.getTranslationY() == this.raisedTo) {
            return;
        }
        view.setTranslationY(this.raisedTo);
    }

    private void stop() {
        this.waiting = false;
        ViewTreeObserver viewTreeObserver = (this.observer == null || !this.observer.isAlive()) ? this.menu.getViewTreeObserver() : this.observer;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) throws PackageManager.NameNotFoundException {
        view.removeOnAttachStateChangeListener(this);
        try {
            stop();
            undo();
        } catch (Throwable th) {
            Settings.hookFailedPrivately("menu_blur", "Couldn't clear the blur behind a message's menu", th);
        }
    }

    private void undo() {
        up.remove(this.menu);
        if (this.raised != null) {
            this.raised.setTranslationY(0.0f);
        }
        this.raised = null;
        Iterator<View> it = this.blurred.iterator();
        while (it.hasNext()) {
            MenuBlur.screenEffect.accept(it.next(), Float.valueOf(0.0f));
        }
        this.blurred.clear();
        final Lift lift = this.lift;
        final View view = this.floating;
        this.lift = null;
        this.floating = null;
        if (lift == null && view == null) {
            return;
        }
        if (lift != null) {
            lift.setVisibility(8);
        }
        if (view != null) {
            view.setVisibility(8);
        }
        this.chat.post(new Runnable() { // from class: app.hushmessenger.extension.InChatMenu$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m139lambda$1$apphushmessengerextensionInChatMenu(lift, view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-InChatMenu, reason: not valid java name */
    /* synthetic */ void m139lambda$1$apphushmessengerextensionInChatMenu(View view, View view2) {
        if (view != null && view.getParent() == this.chat) {
            this.chat.removeView(view);
        }
        if (view2 == null || view2.getParent() != this.chat) {
            return;
        }
        this.chat.removeView(view2);
    }

    static final class Lift extends View {
        private final int[] at;
        final View message;
        private final int[] origin;
        int rise;
        private final Rect showing;

        Lift(Context context, View view) {
            super(context);
            this.at = new int[2];
            this.origin = new int[2];
            this.showing = new Rect();
            this.message = view;
            setImportantForAccessibility(2);
        }

        void raise(int i) {
            this.rise = i;
            invalidate();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            Canvas canvas2;
            canvas.drawColor(InChatMenu.SHADE);
            if (this.message != null && this.message.isAttachedToWindow() && this.message.getVisibility() == 0 && this.message.getLocalVisibleRect(this.showing)) {
                this.message.getLocationInWindow(this.at);
                getLocationInWindow(this.origin);
                int iSave = canvas.save();
                canvas.translate(this.at[0] - this.origin[0], (this.at[1] - this.origin[1]) - this.rise);
                canvas.clipRect(this.showing);
                if (this.message.getLayerType() == 0) {
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    canvas2.saveLayer(this.showing.left, this.showing.top, this.showing.right, this.showing.bottom, null);
                }
                this.message.draw(canvas2);
                canvas2.restoreToCount(iSave);
            }
        }
    }
}
