package X;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBY extends View {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public ValueAnimator A05;
    public 1PX A06;
    public 1PX A07;
    public Function0 A08;
    public boolean A09;
    public long A0A;

    private final void A00(boolean z) {
        1PX r5;
        1PX r4 = this.A06;
        if (r4 == null || (r5 = this.A07) == null) {
            return;
        }
        ValueAnimator valueAnimator = this.A05;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float fA05 = AbstractC1602L6v.A05(r4);
        float fA06 = AbstractC1602L6v.A05(r5);
        float f = 1.0f;
        float f2 = 1.0f;
        if (z) {
            f = 0.8f;
            f2 = 0.98f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(new C5356Mn0(r4, r5, fA05, f, fA06, f2, 1));
        0Hq.A00(valueAnimatorOfFloat);
        this.A05 = valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(1583434384);
        ValueAnimator valueAnimator = this.A05;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.A05 = null;
        super.onDetachedFromWindow();
        05s.A0C(1322998346, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA05 = 05s.A05(-1892520224);
        csz.A0q(motionEvent, 0);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A00 = motionEvent.getX();
            this.A01 = motionEvent.getY();
            this.A02 = motionEvent.getX();
            this.A03 = motionEvent.getY();
            this.A0A = SystemClock.uptimeMillis();
            A00(true);
            i = -168266719;
        } else if (actionMasked == 1) {
            A00(false);
            if (((float) Math.hypot(this.A02 - this.A00, this.A03 - this.A01)) <= this.A04) {
                performClick();
            }
            i = -1974792925;
        } else if (actionMasked == 2) {
            this.A02 = motionEvent.getX();
            this.A03 = motionEvent.getY();
            i = -1746455830;
        } else {
            if (actionMasked != 3) {
                boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
                05s.A0B(-432990740, iA05);
                return zOnTouchEvent;
            }
            A00(false);
            long jUptimeMillis = SystemClock.uptimeMillis() - this.A0A;
            if (this.A09 && ((float) Math.hypot(this.A02 - this.A00, this.A03 - this.A01)) <= this.A04 && jUptimeMillis <= 400) {
                performClick();
            }
            i = 1255358844;
        }
        05s.A0B(i, iA05);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        Function0 function0 = this.A08;
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }
}
