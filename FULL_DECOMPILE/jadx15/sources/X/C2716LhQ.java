package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LhQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2716LhQ extends 1NX {
    public String A00;
    public fum A01;

    public 1Jx render(2Gk r49) {
        20X r4 = Fv3.A0S(r49, 0);
        1Rt r37 = Fv5.A0U(r4, 46);
        2JS r42 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        String str = this.A00;
        MGV mgv = MGV.A03;
        MGY mgy = MGY.A2p;
        arrayListA0z.add(new C3489Ltt(null, null, 2QL.A0Q(r4, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        if (this.A01 != null) {
            C5110MhA c5110MhAA00 = C5110MhA.A00("dep_section_feedback");
            1PS r8 = r49.A0D;
            1Pz r7 = c5110MhAA00.A00;
            C3288Lqe c3288Lqe = new C3288Lqe(C6605NOc.A00(Fv4.A0V(20Y.A0R(20Y.A0b(2H1.A0W(Fv5.A0W(r4, 2J6.A0d(30)), Fv5.A0t()), true), "dep_section_feedback"), r49, 2132029220), c5110MhAA00, this, r8, 3), 7HS.A1x, AbstractC5346Mmq.A0N(r49, mgy, null));
            ((1Jx) c3288Lqe).mHandle = r7;
            arrayListA0z.add(c3288Lqe);
        }
        return new 2JV(r37, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r42, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
