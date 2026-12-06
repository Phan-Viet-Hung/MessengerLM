package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPB extends Vuw implements fum {
    public final int $t;
    public final double A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPB(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, double d, int i) {
        super(2);
        this.$t = i;
        this.A04 = obj2;
        this.A03 = obj3;
        this.A06 = obj5;
        this.A00 = d;
        this.A01 = obj4;
        this.A02 = obj6;
        this.A05 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i = this.$t;
        int iA00 = 001.A00(obj);
        if (i != 0) {
            C4843Mca c4843Mca = (C4843Mca) obj2;
            csz.A0o(c4843Mca);
            2Vu r0 = (2Vu) this.A04;
            Integer numValueOf = Integer.valueOf(iA00);
            r0.A02(numValueOf);
            Fv3.A1Y(this.A03, numValueOf);
            ((62i) this.A01).A04(0Rv.A0C, iA00, (iA00 == 0 || iA00 == 7Br.A08(this.A02) + (-1)) ? 0 : (int) this.A00);
            AoM aoMA00 = AoL.A00(C3606Lvn.A0M);
            AbstractC4953MeN.A01(aoMA00, "marker");
            AbstractC4953MeN.A00(aoMA00, c4843Mca.A00);
            AbstractC5256Mki.A02(aoMA00, this.A05);
            aoMA00.A05(((C3606Lvn) this.A06).A00);
            aoMA00.A03();
        } else {
            C4843Mca c4843Mca2 = (C4843Mca) obj2;
            csz.A0o(c4843Mca2);
            2Vu r1 = (2Vu) this.A04;
            Integer numValueOf2 = Integer.valueOf(iA00);
            r1.A02(numValueOf2);
            Fv3.A1Y(this.A03, numValueOf2);
            ((62i) this.A01).A04(0Rv.A0C, iA00, (iA00 == 0 || iA00 == 7Br.A08(this.A02) + (-1)) ? 0 : (int) this.A00);
            AoM aoMA01 = AoL.A00(C3446LtC.A0A);
            AbstractC4953MeN.A01(aoMA01, "marker");
            AbstractC4953MeN.A00(aoMA01, c4843Mca2.A00);
            AbstractC5256Mki.A02(aoMA01, this.A05);
            aoMA01.A03();
            Function1 function1 = ((C3446LtC) this.A06).A07;
            if (function1 != null) {
                function1.invoke(c4843Mca2.A0B);
            }
        }
        return Unit.INSTANCE;
    }
}
