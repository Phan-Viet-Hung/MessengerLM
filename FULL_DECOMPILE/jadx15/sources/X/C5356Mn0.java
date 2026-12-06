package X;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: X.Mn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5356Mn0 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final Object A04;
    public final Object A05;

    public C5356Mn0(1PX r1, 1PX r2, float f, float f2, float f3, float f4, int i) {
        this.$t = i;
        this.A04 = r1;
        this.A00 = f;
        this.A02 = f2;
        this.A05 = r2;
        this.A01 = f3;
        this.A03 = f4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        csz.A0n(valueAnimator);
        float animatedFraction = valueAnimator.getAnimatedFraction();
        Fv4.A1G((1PX) this.A04, Dhj.A00(this.A02, this.A00, animatedFraction));
        Fv4.A1G((1PX) this.A05, Dhj.A00(this.A03, this.A01, animatedFraction));
    }
}
