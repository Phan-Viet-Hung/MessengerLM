package X;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: X.Mn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5357Mn1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ float A02;
    public final /* synthetic */ 1PX A03;
    public final /* synthetic */ 1PX A04;
    public final /* synthetic */ 1PX A05;
    public final /* synthetic */ 1PX A06;
    public final /* synthetic */ 1PX A07;
    public final /* synthetic */ 1PX A08;
    public final /* synthetic */ 1PX A09;
    public final /* synthetic */ C3565Lv8 A0A;
    public final /* synthetic */ boolean A0B;

    public C5357Mn1(1PX r1, 1PX r2, 1PX r3, 1PX r4, 1PX r5, 1PX r6, 1PX r7, C3565Lv8 c3565Lv8, float f, float f2, float f3, boolean z) {
        this.A07 = r1;
        this.A01 = f;
        this.A08 = r2;
        this.A02 = f2;
        this.A04 = r3;
        this.A0A = c3565Lv8;
        this.A00 = f3;
        this.A05 = r4;
        this.A06 = r5;
        this.A03 = r6;
        this.A0B = z;
        this.A09 = r7;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        csz.A0n(valueAnimator);
        float fA00 = AbstractC1603L6w.A00(valueAnimator);
        Fv4.A1G(this.A07, this.A01 * fA00);
        Fv4.A1G(this.A08, this.A02 * fA00);
        Fv4.A1G(this.A04, Dhj.A00(this.A00, 0.0f, fA00));
        1PX r3 = this.A05;
        Float fValueOf = Float.valueOf(1.0f - (0.19999999f * fA00));
        r3.A00(fValueOf);
        this.A06.A00(fValueOf);
        1PX r0 = this.A03;
        Float fValueOf2 = Float.valueOf(1.0f - fA00);
        r0.A00(fValueOf2);
        if (this.A0B) {
            this.A09.A00(fValueOf2);
        }
    }
}
