package X;

import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6537NLl extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6537NLl(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, float f, int i) {
        super(0);
        this.$t = i;
        this.A00 = f;
        this.A03 = obj2;
        this.A07 = obj3;
        this.A01 = obj4;
        this.A04 = obj5;
        this.A05 = obj;
        this.A02 = obj6;
        this.A06 = obj7;
        this.A08 = obj8;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.$t != 0) {
            float f = this.A00;
            ValueAnimator valueAnimatorA0J = AbstractC1602L6v.A0J(AbstractC1600L6t.A1b(f, 2), 0.0f);
            1PX r5 = (1PX) this.A03;
            1PX r6 = (1PX) this.A07;
            2np r7 = (2np) this.A01;
            2np r8 = (2np) this.A04;
            0J1 r4 = (0J1) this.A05;
            2Vu r9 = (2Vu) this.A02;
            2Vu r10 = (2Vu) this.A06;
            C3241Lpt c3241Lpt = (C3241Lpt) this.A08;
            AbstractC1601L6u.A1C(valueAnimatorA0J);
            valueAnimatorA0J.setDuration(750L);
            valueAnimatorA0J.addUpdateListener(new RsX(r5, r6, f, 6));
            valueAnimatorA0J.addListener(new C1673L9p(r4, r5, r6, r7, r8, r9, r10, c3241Lpt, f));
            return valueAnimatorA0J;
        }
        2np r11 = (2np) this.A01;
        Dhj.A14(r11);
        float f2 = this.A00;
        C2519LdU c2519LdU = ((C3605Lvm) this.A08).A07;
        boolean z = c2519LdU.A0B;
        boolean z2 = c2519LdU.A0G;
        float fA01 = Dhh.A01(z ? 1 : 0);
        if (z2 && Fv7.A1a((2np) this.A07) && Fv7.A1a((2np) this.A02) != z) {
            1PX r12 = (1PX) this.A03;
            ValueAnimator valueAnimatorA0J2 = AbstractC1602L6v.A0J(AbstractC1600L6t.A1b(AbstractC1602L6v.A05(r12), 2), fA01);
            Object obj = this.A04;
            Object obj2 = this.A05;
            Object obj3 = this.A06;
            valueAnimatorA0J2.setDuration(220L);
            valueAnimatorA0J2.addUpdateListener(new C5355Mmz(r12, obj, obj2, obj3, f2, 2));
            0Hq.A00(valueAnimatorA0J2);
            r11.A03(valueAnimatorA0J2);
        } else {
            Fv4.A1G((1PX) this.A03, fA01);
            float f3 = 1.0f - fA01;
            Fv4.A1G((1PX) this.A04, f2 * f3);
            Fv4.A1G((1PX) this.A05, f3);
            Fv4.A1G((1PX) this.A06, f2 * fA01);
        }
        AbstractC1601L6u.A1Q((2np) this.A02, z);
        AbstractC1601L6u.A1Q((2np) this.A07, z2);
        return C6559NMh.A00(r11, 125);
    }
}
