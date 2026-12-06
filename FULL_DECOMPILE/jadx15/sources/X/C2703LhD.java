package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LhD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2703LhD extends 1NX {
    public long A00;
    public Function0 A01;

    public 1Jx render(2Gk r79) {
        20X r5 = Fv3.A0S(r79, 0);
        1Rt r1 = 2H1.A02(r5);
        long jA0E = 2J6.A0E();
        1Rt r68 = 2H1.A0U(r1, 1S9.A06(jA0E));
        ArrayList arrayListA0z = 001.A0z();
        2JS r44 = 2JS.A04;
        2JR r56 = 2JR.A08;
        1Rt r50 = AbstractC5346Mmq.A0H(r79, 2H1.A0W(20Y.A0d(AbstractC1604L6x.A0F(r79, 2H1.A02(r5), this.A00), true), Fv5.A0m()), MGY.A0M, null);
        ArrayList arrayListA0z2 = 001.A0z();
        1Rt r58 = Fv6.A0Q(2QL.A0Q(r5, (1S9) null, (Float) null, 7Bs.A0d(), (Float) null), jA0E);
        ArrayList arrayListA0z3 = 001.A0z();
        String strA0I = 2ZT.A0I(r79, 2132029417);
        MGV mgv = MGV.A1k;
        MGY mgy = MGY.A2d;
        1QN r15 = 1QN.A07;
        1RT r17 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r15, null, r17, mgy, mgv, gqK, strA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        String strA0I2 = 2ZT.A0I(r79, 2132029416);
        arrayListA0z3.add(new C3489Ltt(null, null, null, r15, null, r17, MGY.A2p, MGV.A0y, gqK, strA0I2, null, null, null, null, null, 2, 0, 0, false, false, false, false));
        arrayListA0z2.add(new 2IP(r58, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        2JR r45 = 2JR.A03;
        1Rt r39 = C1612L7f.A00(Fv3.A0U(AbstractC5346Mmq.A0H(r79, Fv7.A0R(new G2i(Fv4.A01(r79, 50)), 2H1.A09(r5, 2J6.A0A())), MGY.A2U, null)), this, 160);
        ArrayList arrayListA0z4 = 001.A0z();
        String strA0I3 = 2ZT.A0I(r79, 2132029415);
        arrayListA0z4.add(new C3489Ltt(null, null, r5.A01(new 38n(2IF.A04, 6.0f)), r15, null, r17, MGY.A2X, mgv, gqK, strA0I3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        arrayListA0z2.add(new 2JV(r39, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r44, r45, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z.add(new 2JV(r50, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r44, r56, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r68, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
