package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LkP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2901LkP extends 1NX {
    public InterfaceC6707NSb A00;
    public N66 A01;
    public Function0 A02;
    public Function0 A03;

    public 1Jx render(2Gk r51) {
        csz.A0q(r51, 0);
        N66 n66 = this.A01;
        MOU mou = (MOU) QJb.A0y(n66.A04);
        String str = n66.A03;
        String str2 = n66.A01;
        r51.A09(-736867485, 0);
        try {
            2Vu r12 = Fv5.A0H(r51, C1655L8w.A01(9));
            20X r1 = 1Rt.A02;
            1Rt r33 = 2QR.A07(2H1.A0m(r1, Fv5.A0m(), 1S9.A06(2J6.A0E())), C6615NOm.A04(r12, this, 140), 0.0f, 0.0f);
            2JS r38 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            Float fA0d = 7Bs.A0d();
            1Rt r40 = 2QL.A0Q(r1, (1S9) null, fA0d, fA0d, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            if (str != null) {
                MGV mgv = MGV.A0i;
                arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            if (str2 != null) {
                MGV mgv2 = MGV.A0D;
                arrayListA0z2.add(new C3489Ltt(null, null, 2H1.A0R(r1, Fv6.A0u(30)), 1QN.A07, null, 1RT.A03, MGY.A2p, mgv2, GqK.A00, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            arrayListA0z.add(new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (mou != null) {
                1Rt r41 = 2QL.A0Q(2H1.A0T(r1, Fv5.A0t()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                ArrayList arrayListA0z3 = 001.A0z();
                String str3 = mou.A02;
                Integer num = 0Rv.A00;
                MGT mgt = MGT.A0Y;
                NMJ nmj = new NMJ(0, r51, this, mou);
                Integer numA0w = AbstractC1600L6t.A0w();
                arrayListA0z3.add(new C3485Ltp(null, null, null, null, null, null, mgt, null, str3, num, num, num, numA0w, numA0w, nmj, true, false));
                arrayListA0z.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            return new 2JV(r33, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r38, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r51.A07();
            throw th;
        }
    }
}
