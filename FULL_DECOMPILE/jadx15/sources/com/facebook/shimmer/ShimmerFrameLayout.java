package com.facebook.shimmer;

import X.05s;
import X.0Hq;
import X.7Bs;
import X.7et;
import X.7eu;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.LAQ;
import X.M26;
import X.MVI;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class ShimmerFrameLayout extends FrameLayout {
    public boolean A00;
    public boolean A01;
    public final LAQ A02;
    public final Paint A03;

    public ShimmerFrameLayout(Context context) {
        super(context);
        this.A03 = AbstractC1600L6t.A0E();
        this.A02 = new LAQ();
        this.A00 = true;
        this.A01 = false;
        A00(context, null);
    }

    private void A00(Context context, AttributeSet attributeSet) {
        setWillNotDraw(false);
        this.A02.setCallback(this);
        if (attributeSet == null) {
            A02(new 7et().A00());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, MVI.A00, 0, 0);
        try {
            M26 m26 = (typedArrayObtainStyledAttributes.hasValue(4) && typedArrayObtainStyledAttributes.getBoolean(4, false)) ? new M26() : new 7et();
            m26.A06(typedArrayObtainStyledAttributes);
            A02(m26.A00());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void A01() {
        this.A01 = false;
        LAQ laq = this.A02;
        ValueAnimator valueAnimator = laq.A00;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        laq.A00.cancel();
    }

    public void A02(7eu r9) {
        int i;
        Paint paint;
        boolean zIsStarted;
        LAQ laq = this.A02;
        laq.A01 = r9;
        if (r9 != null) {
            7Bs.A1B(laq.A03, r9.A0G ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN);
        }
        LAQ.A00(laq);
        if (laq.A01 != null) {
            ValueAnimator valueAnimator = laq.A00;
            if (valueAnimator != null) {
                zIsStarted = valueAnimator.isStarted();
                laq.A00.cancel();
                laq.A00.removeAllUpdateListeners();
            } else {
                zIsStarted = false;
            }
            7eu r0 = laq.A01;
            ValueAnimator valueAnimatorA0J = AbstractC1602L6v.A0J(new float[]{0.0f, 0.0f}, (r0.A0E / r0.A0D) + 1.0f);
            laq.A00 = valueAnimatorA0J;
            AbstractC1601L6u.A1C(valueAnimatorA0J);
            laq.A00.setRepeatMode(laq.A01.A0B);
            laq.A00.setStartDelay(laq.A01.A0F);
            laq.A00.setRepeatCount(laq.A01.A0A);
            ValueAnimator valueAnimator2 = laq.A00;
            7eu r1 = laq.A01;
            valueAnimator2.setDuration(r1.A0D + r1.A0E);
            laq.A00.addUpdateListener(laq.A02);
            if (zIsStarted) {
                0Hq.A00(laq.A00);
            }
        }
        laq.invalidateSelf();
        if (r9 == null || !r9.A0I) {
            i = 0;
            paint = null;
        } else {
            i = 2;
            paint = this.A03;
        }
        setLayerType(i, paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.A00) {
            this.A02.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(-1571718851);
        super.onAttachedToWindow();
        if (this.A00) {
            this.A02.A01();
        }
        05s.A0C(542711130, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = 05s.A06(1986135573);
        super.onDetachedFromWindow();
        A01();
        05s.A0C(1362900648, iA06);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.A02.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        LAQ laq = this.A02;
        if (laq != null) {
            if (i != 0) {
                ValueAnimator valueAnimator = laq.A00;
                if (valueAnimator == null || !valueAnimator.isStarted()) {
                    return;
                }
                A01();
                z = true;
            } else {
                if (!this.A01) {
                    return;
                }
                laq.A01();
                z = false;
            }
            this.A01 = z;
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A02;
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = AbstractC1600L6t.A0E();
        this.A02 = new LAQ();
        this.A00 = true;
        this.A01 = false;
        A00(context, attributeSet);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.A03 = AbstractC1600L6t.A0E();
        this.A02 = new LAQ();
        this.A00 = true;
        this.A01 = false;
        A00(context, attributeSet);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A03 = AbstractC1600L6t.A0E();
        this.A02 = new LAQ();
        this.A00 = true;
        this.A01 = false;
        A00(context, attributeSet);
    }
}
