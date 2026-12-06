package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2788Lia extends 1NX {
    public MDP A00;
    public Long A01;
    public Function1 A02;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r56) throws 0Up {
        int i;
        int i2;
        EnumC4211MGe enumC4211MGe;
        csz.A0q(r56, 0);
        r56.A09(-1713037989, 0);
        try {
            int iA00 = AbstractC5293Mln.A00(r56, MCS.SURFACE_CHIP);
            long jA0M = 2J6.A0M();
            r56.A09(-1713037988, 0);
            Long l = this.A01;
            MDP mdp = this.A00;
            List<MDP> listA15 = Fv6.A15(r56, L7G.A03(this, 110), new Object[]{l, mdp, false});
            if (listA15.isEmpty()) {
                return null;
            }
            2JR r28 = 2JR.A06;
            2JS r27 = 2JS.A04;
            20X r5 = 1Rt.A02;
            1Rt r22 = 2H1.A0U(r5, Fv5.A0l());
            ArrayList arrayListA0z = 001.A0z();
            for (MDP mdp2 : listA15) {
                boolean zA1W = 001.A1W(mdp2, mdp);
                int iOrdinal = mdp2.ordinal();
                if (iOrdinal == 0) {
                    i = 2132019135;
                } else if (iOrdinal == 1) {
                    i = 2132019137;
                } else if (iOrdinal == 2) {
                    i = 2132019136;
                } else if (iOrdinal == 3) {
                    i = 2132019134;
                } else {
                    if (iOrdinal != 4) {
                        throw 18k.A1A();
                    }
                    i = 2132019138;
                }
                String strA0I = 2ZT.A0I(r56, i);
                if (iOrdinal == 0) {
                    i2 = 2132019091;
                } else if (iOrdinal == 1) {
                    i2 = 2132019093;
                } else if (iOrdinal != 2) {
                    i2 = iOrdinal != 3 ? 2132019094 : 2132019090;
                } else {
                    i2 = 2132019092;
                }
                String strA0I2 = 2ZT.A0I(r56, i2);
                long jA0d = 2J6.A0d(56);
                1Rt r14 = 2H1.A0V(2H1.A0E(r5, jA0d), Fv5.A0r());
                if (zA1W) {
                    r14 = 20Y.A02(AbstractC4938Me8.A01(r56, iA00, jA0M), r14);
                }
                2JR r45 = 2JR.A03;
                1Rt r40 = 2H1.A09(2H1.A0E(r5, jA0d), 2J6.A0D());
                ArrayList arrayListA0z2 = 001.A0z();
                ArrayList arrayListA0z3 = 001.A0z();
                arrayListA0z3.add(AbstractC5293Mln.A03(r5, zA1W ? MCS.TEXT_PRIMARY : MCS.TEXT_SECONDARY, strA0I, 0Rv.A1G));
                arrayListA0z2.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, r27, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                2IP r39 = new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, r27, r45, (5tT) null, (String) null, arrayListA0z2, false);
                if (iOrdinal == 0) {
                    enumC4211MGe = EnumC4211MGe.A0K;
                } else if (iOrdinal == 1) {
                    enumC4211MGe = EnumC4211MGe.A0M;
                } else if (iOrdinal != 2) {
                    enumC4211MGe = iOrdinal != 3 ? EnumC4211MGe.A0F : EnumC4211MGe.A03;
                } else {
                    enumC4211MGe = EnumC4211MGe.A0L;
                }
                Integer num = 0Rv.A00;
                arrayListA0z.add(AbstractC4938Me8.A00(r39, r56, EnumC4121MCq.DATE_RANGE_SELECTOR, C5288MlZ.A00(enumC4211MGe, num, C5288MlZ.A01(enumC4211MGe)), C4985Meu.A00, num, strA0I2, C6615NOm.A04(mdp2, this, 24), jA0M, zA1W));
            }
            return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
