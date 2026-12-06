package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2954LlG extends 1NX {
    public int A00;
    public int A01;
    public List A02;
    public Function0 A03;
    public boolean A04;

    public 1Jx render(2Gk r41) {
        csz.A0q(r41, 0);
        r41.A09(-381203078, 0);
        try {
            int iA00 = AbstractC5293Mln.A00(r41, MCS.SURFACE_PAGE);
            r41.A09(-381203077, 0);
            int iA01 = AbstractC5293Mln.A00(r41, MCS.ICON_SECONDARY);
            r41.A09(-381203076, 0);
            int iA02 = AbstractC5293Mln.A00(r41, MCS.SURFACE_INSET);
            boolean z = this.A04;
            String strA0I = z ? 2ZT.A0I(r41, 2132019110) : Fv4.A0o(r41, this.A00 - this.A01, 2132019108);
            C3457LtN c3457LtNA00 = AbstractC4984Met.A00(Integer.valueOf(iA00), this.A02);
            2JS r24 = 2JS.A04;
            20X r4 = 1Rt.A02;
            1Rt r19 = 2H1.A0C(2H1.A0V(r4, Fv5.A0r()), 2J6.A0D());
            ArrayList arrayListA0z = 001.A0z();
            2JR r31 = 2JR.A03;
            1Rt r7 = Fv4.A0S(r4, 2J6.A0K());
            long jA0G = 2J6.A0G();
            1Rt r26 = 20Y.A02(AbstractC4938Me8.A01(r41, iA02, jA0G), r7);
            ArrayList arrayListA0z2 = 001.A0z();
            C4744Maw c4744Maw = MWB.A06;
            Integer num = 0Rv.A00;
            Integer numValueOf = Integer.valueOf(iA01);
            C5136Mhb c5136Mhb = new C5136Mhb(c4744Maw, num, numValueOf, 104, jA0G);
            C3209LpN c3209LpN = new C3209LpN();
            c3209LpN.A00 = c5136Mhb;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3209LpN);
            arrayListA0z.add(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, r24, r31, (5tT) null, (String) null, arrayListA0z2, false));
            Integer num2 = 0Rv.A0j;
            MCS mcs = MCS.TEXT_TERTIARY;
            long jA09 = 2J6.A09();
            1Rt r1 = Fv6.A0T(r4, jA09);
            Float fA0d = 7Bs.A0d();
            Fv6.A1a(AbstractC5293Mln.A03(2QL.A0Q(r1, (1S9) null, fA0d, fA0d, (Float) null), mcs, strA0I, num2), c3457LtNA00, arrayListA0z);
            1Rt r27 = 20Y.A02(AbstractC4938Me8.A01(r41, iA02, 2J6.A0d(100)), 2H1.A09(2H1.A0E(Fv6.A0V(r4, jA09), 2J6.A0L()), 2J6.A0B()));
            ArrayList arrayListA0z3 = 001.A0z();
            C5136Mhb c5136Mhb2 = new C5136Mhb(z ? MWB.A03 : MWB.A02, num, numValueOf, 104, jA0G);
            C3209LpN c3209LpN2 = new C3209LpN();
            c3209LpN2.A00 = c5136Mhb2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c3209LpN2);
            arrayListA0z.add(new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, r24, r31, (5tT) null, (String) null, arrayListA0z3, false));
            2JV r18 = new 2JV(r19, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r24, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            EnumC4211MGe enumC4211MGe = EnumC4211MGe.A0O;
            C5288MlZ c5288MlZA00 = C5288MlZ.A00(enumC4211MGe, num, C5288MlZ.A01(enumC4211MGe));
            if (!z) {
                strA0I = Fv5.A0y(r41, strA0I, 2ZT.A0I(r41, 2132019109), 2132019089);
            }
            return AbstractC4938Me8.A00(r18, r41, null, c5288MlZA00, C4985Meu.A00, num, strA0I, C1612L7f.A03(this, 41), jA09, false);
        } catch (Throwable th) {
            r41.A07();
            throw th;
        }
    }
}
