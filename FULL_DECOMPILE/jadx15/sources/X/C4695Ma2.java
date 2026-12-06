package X;

import android.animation.ValueAnimator;
import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.Ma2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4695Ma2 {
    public boolean A00;
    public ValueAnimator A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final 1PX A05;

    @NeverInline
    public C4695Ma2(Context context, long j, long j2, long j3) {
        csz.A0n(context);
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(2132410470);
        this.A03 = dimensionPixelSize;
        float f = dimensionPixelSize / j;
        this.A04 = f;
        this.A02 = j3 * f;
        this.A05 = Fv6.A0H(j2 * f);
    }

    public final void A00(fum fumVar, float f, boolean z) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        float f2 = this.A03 - this.A02;
        if (f > f2) {
            f = f2;
        }
        ValueAnimator valueAnimator = this.A01;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.A01 = null;
        1PX r0 = this.A05;
        if (!z) {
            Float fValueOf = Float.valueOf(f);
            r0.A00(fValueOf);
            if (fumVar != null) {
                fumVar.invoke(fValueOf, true);
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], AbstractC1602L6v.A05(r0), f, 1);
        valueAnimatorA09.setDuration(350L);
        valueAnimatorA09.setInterpolator(new 1ja());
        valueAnimatorA09.addUpdateListener(new C5352Mmw(this, fumVar, 6));
        valueAnimatorA09.addListener(new C5348Mms(valueAnimatorA09, fumVar, 5));
        valueAnimatorA09.addListener(new C5348Mms(valueAnimatorA09, fumVar, 4));
        0Hq.A00(valueAnimatorA09);
        this.A01 = valueAnimatorA09;
    }
}
