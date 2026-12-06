package X;

import android.view.animation.AccelerateDecelerateInterpolator;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Llc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2976Llc extends 1NX {
    public 1Rt A00;
    public MOO A01;
    public C4813Mc5 A02;
    public fum A03;
    public boolean A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:10:0x0091  */
    public 1Jx render(2Gk r74) throws 0Up {
        boolean z;
        2JS r47;
        csz.A0q(r74, 0);
        r74.A09(860479668, 0);
        try {
            2mN r4 = Fv3.A0X("TRANSITION_ALPHA");
            float fA01 = Fv6.A01(r4, 2ae.A00);
            Fv3.A1F(new AccelerateDecelerateInterpolator(), r4, this.A02.A01.A01);
            2mc.A00(r74, r4);
            r74.A07();
            boolean zA0P = AbstractC5346Mmq.A0P(r74, MGU.A0J);
            boolean zA0P2 = AbstractC5346Mmq.A0P(r74, MGU.A0L);
            r74.A09(860479669, 0);
            MOO moo = this.A01;
            2Vu r19 = Fv5.A0I(r74, C6565NMn.A00(this, 47, zA0P2), new Object[]{moo});
            1Rt r63 = 4bK.A01(r74.A0D, this.A00, "TRANSITION_ALPHA");
            ArrayList arrayListA0z = 001.A0z();
            20X r1 = 1Rt.A02;
            1Rt r53 = 2H1.A0m(r1, AbstractC5346Mmq.A0K(r74, MGX.A0b), AbstractC5346Mmq.A0K(r74, MGX.A0d));
            ArrayList arrayListA0z2 = 001.A0z();
            boolean zA1X = 4HX.A1X(r19);
            C6524NKy c6524NKy = new C6524NKy(25, r19, this, zA0P);
            if (zA0P) {
                z = this.A01.A02.isEmpty() ? false : true;
            }
            C4813Mc5 c4813Mc5 = this.A02;
            Integer num = c4813Mc5.A02;
            Integer num2 = c4813Mc5.A03;
            boolean zA1W = 001.A1W(num, 0Rv.A01);
            MGY mgy = this.A01.A00 == EnumC4101MBv.COMPLETED ? MGY.A0v : MGY.A0w;
            2JR r48 = 2JR.A06;
            int iIntValue = c4813Mc5.A04.intValue();
            if (iIntValue == 0) {
                r47 = 2JS.A07;
            } else {
                if (iIntValue != 1) {
                    throw 18k.A1A();
                }
                r47 = 2JS.A04;
            }
            MGX mgx = MGX.A0a;
            1S9 r43 = AbstractC5346Mmq.A0K(r74, mgx);
            ArrayList arrayListA0z3 = 001.A0z();
            MOO moo2 = this.A01;
            EnumC4101MBv enumC4101MBv = moo2.A00;
            1Rt r13 = 2QL.A0Q(r1, (1S9) null, (Float) null, Float.valueOf(fA01), (Float) null);
            csz.A0o(num2);
            C2899LkN c2899LkN = new C2899LkN();
            c2899LkN.A01 = enumC4101MBv;
            c2899LkN.A02 = num2;
            c2899LkN.A03 = true;
            c2899LkN.A00 = r13;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c2899LkN);
            arrayListA0z3.add(new C3489Ltt(null, null, 2QL.A0Q(r1, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), 1QN.A07, null, 1RT.A03, mgy, MGV.A0Q, GqK.A00, moo2.A01, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            if (z) {
                C2644LgG c2644LgG = new C2644LgG();
                c2644LgG.A00 = zA1X;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z3.add(c2644LgG);
            }
            WYh wYhA00 = new 2JV(r1, r43, (1S9) null, (1S9) null, (2JS) null, r47, r48, (5tT) null, (String) null, arrayListA0z3, zA1W);
            if (zA0P) {
                wYhA00 = MU6.A00(wYhA00, this.A01.A01, c6524NKy, null);
            }
            arrayListA0z2.add(wYhA00);
            if (4HX.A1X(r19)) {
                C4813Mc5 c4813Mc6 = this.A02;
                arrayListA0z2.add(new iDK(2H1.A0T(r1, 4HX.A0R(c4813Mc6.A02 == 0Rv.A00 ? AbstractC5346Mmq.A02(r74, MGW.A0X) + AbstractC5346Mmq.A03(r74, mgx) : 0.0d)), moo, c4813Mc6, this.A03));
            }
            arrayListA0z.add(new 2IP(r53, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (this.A04) {
                arrayListA0z.add(new iDQ(MGY.A3N, MGX.A0O));
            }
            return new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r74.A07();
            throw th;
        }
    }
}
