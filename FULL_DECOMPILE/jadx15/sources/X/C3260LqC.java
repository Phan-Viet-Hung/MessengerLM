package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LqC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3260LqC extends 1NX {
    public static final long A02 = 2J6.A0d(52);
    public C4390MNr A00;
    public fum A01;

    public 1Jx render(2Gk r49) {
        csz.A0q(r49, 0);
        r49.A09(-1029630525, 0);
        try {
            String str = this.A00.A01;
            C5110MhA c5110MhA = (C5110MhA) C6563NMl.A00(r49, this, new Object[]{str}, 38);
            20X r5 = Fv3.A0R(r49);
            1Rt r31 = 2H1.A09(r5, A02);
            2JS r36 = 2JS.A04;
            2JR r37 = 2JR.A08;
            ArrayList arrayListA0z = 001.A0z();
            MGV mgv = MGV.A0l;
            arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            1Pz r4 = c5110MhA.A00;
            7HS r40 = 7HS.A1z;
            String strA0I = 2ZT.A0I(r49, 2132030191);
            Gad gad = new Gad(20Y.A0R(r5, c5110MhA.A01), r40, (Integer) null, AbstractC5346Mmq.A0N(r49, MGY.A2b, null), strA0I, C6615NOm.A04(c5110MhA, this, 93), 12, 1, true);
            ((1Jx) gad).mHandle = r4;
            arrayListA0z.add(gad);
            return new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r36, r37, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r49.A07();
            throw th;
        }
    }
}
