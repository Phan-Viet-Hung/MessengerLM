package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LkA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2886LkA extends 1NX {
    public int A00;
    public MPx A01;
    public fum A02;
    public fum A03;

    public 1Jx render(2Gk r45) {
        1NX c3248Lq0;
        csz.A0q(r45, 0);
        r45.A09(665910592, 0);
        try {
            float fA01 = Fv8.A01(r45, FwJ.A00(r45, 34), new Object[0]);
            r45.A09(665910593, 0);
            float fA02 = Fv8.A01(r45, FwJ.A00(r45, 35), new Object[0]);
            MEJ mej = MEJ.Default;
            r45.A09(665910594, 0);
            1Oi r1 = (1Oi) 2Gp.A00(r45, new NMG(mej, r45, fA02, 13), new Object[0]);
            20X r5 = Fv3.A0R(r45);
            1Rt r2 = Fv5.A0U(2QL.A05(r5), 76);
            MPx mPx = this.A01;
            Object objValueOf = mPx.A06;
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(this.A00);
            }
            1Rt r34 = 2QR.A04(Fvp.A01(20Y.A0R(r5, 002.A0N("meta_ai_imagine_suggestion_item_", objValueOf)), this, 115), new Fvp(this, 116));
            2JS r38 = 2JS.A04;
            2JR r39 = 2JR.A03;
            ArrayList arrayListA0z = 001.A0z();
            boolean z = mPx.A07;
            if (z) {
                c3248Lq0 = new C3322LrC(Fv6.A0X(2QL.A00(r1, r2), 2J6.A06()), null, new C6552NMa(this, fA01, 15), Fv3.A03(fA02));
            } else {
                c3248Lq0 = new C3248Lq0(mej, new NMG(r2, this, fA02, 12));
            }
            arrayListA0z.add(c3248Lq0);
            String str = mPx.A00;
            MGV mgv = MGV.A0v;
            MGY mgy = z ? MGY.A2d : MGY.A2p;
            1QN r15 = 1QN.A01;
            long jA07 = 2J6.A07();
            long jA09 = 2J6.A09();
            arrayListA0z.add(new C3489Ltt(null, null, ANS.A0P(r5, jA09), r15, null, 1RT.A03, mgy, mgv, new C4035M9g(jA07, jA09), str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            return new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, r38, r39, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
