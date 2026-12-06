package X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LBT extends View {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public ValueAnimator A0A;
    public Paint.Style A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public boolean A0F;

    public final void A00() {
        ValueAnimator valueAnimator = this.A0A;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            this.A08 = 0;
            float f = this.A0E;
            float f2 = f * this.A04;
            float f3 = f * this.A00;
            float f4 = f * this.A01;
            ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], f2, f3, 1);
            this.A0A = valueAnimatorA09;
            valueAnimatorA09.setDuration(2000L);
            AbstractC1601L6u.A1C(valueAnimatorA09);
            valueAnimatorA09.addListener(new L8Z(this, 9));
            valueAnimatorA09.addUpdateListener(new C5354Mmy(this, f3, f4, f2, 1));
            int i = this.A07;
            if (i <= 0) {
                i = -1;
            }
            valueAnimatorA09.setRepeatCount(i);
            valueAnimatorA09.setStartDelay(100L);
            0Hq.A00(valueAnimatorA09);
        }
    }

    public final void A01() {
        ValueAnimator valueAnimator = this.A0A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.A02 = 0.0f;
        this.A03 = 0.0f;
        this.A0F = false;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = 05s.A06(402458607);
        super.onAttachedToWindow();
        05s.A0C(-1098996074, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        csz.A0n(canvas);
        if (this.A02 != 0.0f) {
            Paint paintA0A = AbstractC1601L6u.A0A();
            paintA0A.setStyle(this.A0B);
            paintA0A.setStrokeWidth(((int) AbstractC1602L6v.A02(this)) * 2);
            paintA0A.setColor(this.A05);
            paintA0A.setAlpha(this.A06);
            canvas.drawCircle(this.A0C, this.A0D, this.A02, paintA0A);
            paintA0A.setAlpha(this.A09);
            canvas.drawCircle(this.A0C, this.A0D, this.A03, paintA0A);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int iA06 = 05s.A06(610518235);
        if (i == 0 && i2 == 0) {
            i5 = 767163146;
        } else {
            this.A0E = Math.min(getWidth(), getHeight());
            this.A0C = getWidth() / 2;
            this.A0D = getHeight() / 2;
            A01();
            A00();
            i5 = 1314119710;
        }
        05s.A0C(i5, iA06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        csz.A0q(view, 0);
        if (i != 0) {
            ValueAnimator valueAnimator = this.A0A;
            if (valueAnimator != null && valueAnimator.isStarted()) {
                A01();
                this.A0F = true;
            }
        } else if (this.A0F) {
            A00();
            this.A0F = false;
        }
        super.onVisibilityChanged(view, i);
    }
}
