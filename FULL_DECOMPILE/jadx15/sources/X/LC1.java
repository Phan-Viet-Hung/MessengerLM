package X;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.facebook.resources.compat.RedexResourcesCompat;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LC1 extends FrameLayout {
    public int A00;
    public Animator.AnimatorListener A01;
    public Animator.AnimatorListener A02;
    public Handler A03;
    public GestureDetector A04;
    public NS8 A05;
    public NS9 A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public Runnable A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public static final int A00(Context context) {
        int identifier = RedexResourcesCompat.getIdentifier(context.getResources(), "navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static final void A01(LC1 lc1) {
        if (lc1.A00 != 0) {
            Handler handler = lc1.A03;
            if (handler == null) {
                handler = new Handler();
                lc1.A03 = handler;
            }
            Runnable runnable = lc1.A0A;
            handler.removeCallbacks(runnable);
            Handler handler2 = lc1.A03;
            if (handler2 == null) {
                throw 001.A0Q("Required value was null.");
            }
            handler2.postDelayed(runnable, lc1.A00);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    private final boolean A02() throws 0Up {
        if (!this.A0C) {
            if (getTranslationY() <= AbstractC1600L6t.A01(getHeight())) {
                A04(null, AbstractC4469MQu.A00(this.A07));
                return true;
            }
            A03(AbstractC4469MQu.A00(this.A08));
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final void A03(int i) throws 0Up {
        ViewPropertyAnimator duration;
        7YF r0;
        Context context = getContext();
        if (context == null || !isAttachedToWindow()) {
            NS8 ns8 = this.A05;
            if (ns8 != null) {
                ns8.EZk();
                return;
            }
            return;
        }
        int iIntValue = this.A09.intValue();
        if (iIntValue == 1) {
            duration = animate().setDuration(i);
            r0 = 7YF.A07;
        } else {
            if (iIntValue != 0) {
                throw 18k.A1A();
            }
            duration = animate().setDuration(i).translationY(getHeight() + A00(context));
            r0 = 7YF.A03;
        }
        duration.setInterpolator(r0.value).alpha(0.0f).setListener(this.A01);
    }

    public final void A04(Animator.AnimatorListener animatorListener, int i) {
        animate().setDuration(i).translationY(0.0f).setInterpolator(7YF.A02.value).alpha(1.0f).setListener(animatorListener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if (r4.getAction() == 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        if (r4.getAction() == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        A03(X.AbstractC4469MQu.A00(r3.A08));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        return true;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchKeyEvent(android.view.KeyEvent r4) throws X.0Up {
        /*
            r3 = this;
            X.csz.A0n(r4)
            r2 = 1
            int r1 = r4.getKeyCode()
            r0 = 4
            if (r1 == r0) goto L36
            r0 = 111(0x6f, float:1.56E-43)
            if (r1 == r0) goto L3d
            int r1 = r4.getKeyCode()
            r0 = 66
            if (r1 == r0) goto L23
            r0 = 160(0xa0, float:2.24E-43)
            if (r1 == r0) goto L23
            r0 = 23
            if (r1 == r0) goto L23
            r0 = 62
            if (r1 != r0) goto L31
        L23:
            android.view.View r1 = r3.findFocus()
            if (r1 == 0) goto L31
            if (r1 == r3) goto L31
            boolean r0 = r1.onCheckIsTextEditor()
            if (r0 == 0) goto L4f
        L31:
            boolean r0 = super.dispatchKeyEvent(r4)
            return r0
        L36:
            int r0 = r4.getAction()
            if (r0 != r2) goto L6c
            goto L43
        L3d:
            int r0 = r4.getAction()
            if (r0 != 0) goto L6c
        L43:
            java.lang.Integer r0 = r3.A08
            int r0 = X.AbstractC4469MQu.A00(r0)
            r3.A03(r0)
            return r2
        L4d:
            if (r1 == 0) goto L31
        L4f:
            if (r1 == r3) goto L31
            boolean r0 = r1.isClickable()
            if (r0 == 0) goto L6d
            boolean r0 = r1.isEnabled()
            if (r0 == 0) goto L31
            boolean r0 = r1.onCheckIsTextEditor()
            if (r0 != 0) goto L31
            int r0 = r4.getAction()
            if (r0 != r2) goto L6c
            r1.performClick()
        L6c:
            return r2
        L6d:
            android.view.ViewParent r1 = r1.getParent()
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L31
            android.view.View r1 = (android.view.View) r1
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.LC1.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(-1107027562);
        super.onAttachedToWindow();
        if (this.A0B && 4nZ.A00(getContext())) {
            2Jt.A05(this, 500L);
        }
        05s.A0C(1483833911, iA06);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws 0Up {
        csz.A0n(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            Handler handler = this.A03;
            if (handler != null) {
                handler.removeCallbacks(this.A0A);
            }
        } else if (action == 1 || action == 3) {
            A01(this);
            A02();
        }
        return this.A04.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws 0Up {
        boolean zA02;
        int i;
        int iA05 = 05s.A05(1009828243);
        csz.A0q(motionEvent, 0);
        boolean zOnTouchEvent = this.A04.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A0C = false;
            05s.A0B(-2109900857, iA05);
            return true;
        }
        if (action == 1 || action == 3) {
            A01(this);
            zA02 = A02();
            i = -566536513;
        } else {
            zA02 = zOnTouchEvent || super.onTouchEvent(motionEvent);
            i = -1298432180;
        }
        05s.A0B(i, iA05);
        return zA02;
    }
}
