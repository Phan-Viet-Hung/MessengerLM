package X;

import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lrt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3365Lrt extends 1NX {
    public static final Integer A05 = 0Rv.A02;
    public C4813Mc5 A00;
    public LD6 A01;
    public List A02;
    public fum A03;
    public boolean A04;

    public 1Jx render(2Gk r34) {
        csz.A0q(r34, 0);
        r34.A09(-1081728074, 0);
        try {
            2Vu r6 = Fv5.A0H(r34, C1655L8w.A01(1));
            if (this.A04) {
                List list = this.A02;
                if (list.size() == 1) {
                    MOO moo = (MOO) QJb.A0x(list);
                    C4813Mc5 c4813Mc5 = this.A00;
                    L81 l81A0K = L81.A0K(r34, this, 67);
                    20X r0 = 1Rt.A02;
                    csz.A0q(moo, 0);
                    csz.A0q(c4813Mc5, 1);
                    C3029LmT c3029LmT = new C3029LmT();
                    c3029LmT.A01 = moo;
                    c3029LmT.A02 = c4813Mc5;
                    c3029LmT.A05 = false;
                    c3029LmT.A03 = l81A0K;
                    c3029LmT.A04 = true;
                    c3029LmT.A00 = r0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3029LmT;
                }
            }
            C6612NOj c6612NOjA03 = C6612NOj.A03(r6, 140);
            20X r4 = 1Rt.A02;
            1Rt r23 = 2QR.A04(Fv5.A0Q(r4, 100.0f), C6612NOj.A03(r34, 138));
            ArrayList arrayListA0z = 001.A0z();
            NPT nptA01 = NPT.A01(39);
            1Rt r11 = C6612NOj.A01(r4, c6612NOjA03, 139);
            C6615NOm c6615NOmA04 = C6615NOm.A04(r34, this, 138);
            long jA07 = ANS.A07();
            arrayListA0z.add(AbstractC5327MmX.A07(r34, r11, c6615NOmA04, nptA01, null, jA07, jA07, false, false, false, true));
            if (this.A00.A05) {
                1Rt r7 = AbstractC5346Mmq.A0H(r34, 2QL.A08(2QL.A06(2H1.A08(r4, 100.0f)), 1S9.A06(jA07)), MGY.A1t, null);
                ArrayList arrayListA0z2 = 001.A0z();
                if (4HX.A1X(r6)) {
                    arrayListA0z2.add(new iDQ(MGY.A3N, (MGX) null));
                }
                LD6 ld6 = this.A01;
                C2645LgH c2645LgH = new C2645LgH();
                c2645LgH.A00 = ld6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c2645LgH);
                arrayListA0z.add(new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            }
            return new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
