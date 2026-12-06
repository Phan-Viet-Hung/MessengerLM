package X;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: X.Lwq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3670Lwq extends 579 {
    public 2L5 A08(2Ks r6) {
        csz.A0q(r6, 0);
        r6.A09(271214099, 0);
        try {
            1PX r4 = Fv7.A0Q(r6, 1.0f);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(1000L);
            L7F.A01(valueAnimatorOfFloat, r4, 13);
            0Hq.A00(valueAnimatorOfFloat);
            return AbstractC1600L6t.A0Q(2QL.A0D(2QL.A06(5H5.A00(r4, Fv7.A0W(1Rt.A02))), Fv8.A0o()), C5951MyC.A00, AbstractC1602L6v.A0o(r6, AbstractC1603L6w.A0Z(C5870Mwt.A00), C6608NOf.A01(110)));
        } catch (Throwable th) {
            r6.A07();
            throw th;
        }
    }
}
