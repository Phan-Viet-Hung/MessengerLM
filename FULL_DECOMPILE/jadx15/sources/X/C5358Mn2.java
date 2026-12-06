package X;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: X.Mn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5358Mn2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ float A02;
    public final /* synthetic */ float A03;
    public final /* synthetic */ float A04;
    public final /* synthetic */ float A05;
    public final /* synthetic */ float A06;
    public final /* synthetic */ float A07;
    public final /* synthetic */ float A08;
    public final /* synthetic */ float A09;
    public final /* synthetic */ float A0A;
    public final /* synthetic */ ValueAnimator A0B;
    public final /* synthetic */ ValueAnimator A0C;
    public final /* synthetic */ 1X4 A0D;

    public C5358Mn2(ValueAnimator valueAnimator, ValueAnimator valueAnimator2, 1X4 r3, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        this.A0B = valueAnimator;
        this.A0C = valueAnimator2;
        this.A09 = f;
        this.A03 = f2;
        this.A05 = f3;
        this.A07 = f4;
        this.A0A = f5;
        this.A06 = f6;
        this.A01 = f7;
        this.A08 = f8;
        this.A04 = f9;
        this.A02 = f10;
        this.A0D = r3;
        this.A00 = f11;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Number number;
        csz.A0n(valueAnimator);
        float fA00 = AbstractC1603L6w.A00(valueAnimator);
        Object animatedValue = this.A0B.getAnimatedValue();
        Number number2 = animatedValue instanceof Float ? (Number) animatedValue : null;
        float fFloatValue = 0.0f;
        float fFloatValue2 = number2 != null ? number2.floatValue() : 0.0f;
        Object animatedValue2 = this.A0C.getAnimatedValue();
        if ((animatedValue2 instanceof Float) && (number = (Number) animatedValue2) != null) {
            fFloatValue = number.floatValue();
        }
        float f = this.A09;
        float f2 = this.A03;
        float f3 = this.A05 * fA00;
        float f4 = this.A07;
        this.A0D.invoke(Float.valueOf(f + (((float) Math.sin(f3 + f4)) * f2)), Float.valueOf(this.A0A + (f2 * ((float) Math.cos((this.A06 * fA00) + f4)))), Float.valueOf(this.A01 + (this.A08 * ((float) Math.sin((this.A04 * fFloatValue2) + f4)))), Float.valueOf(this.A00), Float.valueOf(this.A02 + (((float) Math.sin(fFloatValue)) * 15.0f)));
    }
}
