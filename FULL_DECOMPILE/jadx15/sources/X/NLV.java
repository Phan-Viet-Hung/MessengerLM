package X;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLV extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLV(Object obj, Object obj2, Object obj3, Object obj4, float f, int i, boolean z) {
        super(0);
        this.$t = i;
        this.A04 = obj4;
        this.A01 = obj;
        this.A05 = z;
        this.A00 = f;
        this.A02 = obj2;
        this.A03 = obj3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$t == 0) {
            HDD hdd = (HDD) this.A01;
            float f = this.A00;
            Function0 function0 = (Function0) this.A02;
            Function0 function1 = (Function0) this.A03;
            WYv wYv = (WYv) this.A04;
            return new HG9(hdd, function0, function1, wYv.A07, f, this.A05 ? 78.0f * f : 0.0f, wYv.A0O, wYv.A0N);
        }
        C3230Lpi c3230Lpi = (C3230Lpi) this.A04;
        C2402LbP c2402LbP = c3230Lpi.A01;
        int i = c2402LbP != null ? c2402LbP.A02 : 0;
        2np r1 = (2np) this.A01;
        boolean zA1T = ANS.A1T(i, AbstractC1602L6v.A0C(r1));
        AbstractC1600L6t.A1T(r1, i);
        if (!zA1T || c2402LbP == null || this.A05) {
            return null;
        }
        Vll vll = c3230Lpi.A00;
        float f2 = this.A00;
        float f3 = c2402LbP.A00;
        float f4 = c2402LbP.A01;
        csz.A0q(vll, 0);
        long andIncrement = C5046Mfx.A0G.getAndIncrement();
        float fA00 = C5046Mfx.A00(140.0f, 0.35f) * f2;
        1KD r5 = 1KD.A01;
        float fA02 = ((r5.A02() * 2.0f) - 1.0f) * 44.0f * 0.78f * f2;
        float fA03 = ((r5.A02() * 2.0f) - 1.0f) * 25.0f * 0.78f;
        float fA01 = C5046Mfx.A00(1.0f, 0.2f);
        long jA00 = (long) C5046Mfx.A00(1600.0f, 0.2f);
        C5046Mfx c5046Mfx = new C5046Mfx();
        c5046Mfx.A07 = andIncrement;
        c5046Mfx.A0E = vll;
        c5046Mfx.A02 = f3;
        c5046Mfx.A03 = f4;
        c5046Mfx.A04 = fA00;
        c5046Mfx.A00 = fA02;
        c5046Mfx.A05 = fA03;
        c5046Mfx.A01 = fA01;
        c5046Mfx.A06 = jA00;
        Float fA0i = ANR.A0i();
        c5046Mfx.A0C = new 1PX(fA0i);
        c5046Mfx.A0D = new 1PX(fA0i);
        c5046Mfx.A0B = Fv6.A0H(0.3f);
        c5046Mfx.A0A = new 1PX(fA0i);
        c5046Mfx.A09 = Fv6.A0H(1.0f);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        2np r2 = (2np) this.A02;
        if (7Br.A08(Fv3.A0u(r2)) >= 12) {
            C5046Mfx c5046Mfx2 = (C5046Mfx) ((List) Fv3.A0u(r2)).remove(0);
            c5046Mfx2.A0F = true;
            ValueAnimator valueAnimator = c5046Mfx2.A08;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        ((List) Fv3.A0u(r2)).add(c5046Mfx);
        2Vu r3 = (2Vu) this.A03;
        C6614NOl.A04(r3, c5046Mfx, 55);
        C6571NMt c6571NMtA02 = C6571NMt.A02(c5046Mfx, r2, r3, 29);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        long j = c5046Mfx.A06;
        valueAnimatorOfFloat.setDuration(j);
        AbstractC1601L6u.A1C(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addUpdateListener(new C5355Mmz(new AccelerateDecelerateInterpolator(), new DecelerateInterpolator(), new OvershootInterpolator(3.0f), c5046Mfx, 1Zw.A03(260.0f / j, 0.05f, 0.5f), 0));
        valueAnimatorOfFloat.addListener(new C1675L9r(c5046Mfx, c6571NMtA02, 3));
        0Hq.A00(valueAnimatorOfFloat);
        c5046Mfx.A08 = valueAnimatorOfFloat;
        return null;
    }
}
