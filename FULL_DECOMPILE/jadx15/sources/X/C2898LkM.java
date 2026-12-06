package X;

import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LkM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2898LkM extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public C6403NEb A02;
    public NEW A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r73) throws 0S4 {
        N00 n00;
        csz.A0q(r73, 0);
        C6403NEb c6403NEb = this.A02;
        String str = c6403NEb.A0S;
        C6042Mzq c6042Mzq = new C6042Mzq();
        c6042Mzq.A01 = new C6046Mzu(MGY.A2d, MGV.A1l, null, str, false, false);
        MGV mgv = MGV.A0D;
        MGY mgy = MGY.A2p;
        c6042Mzq.A00 = new C6046Mzu(mgy, mgv, null, str, false, false);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        1Rt r62 = 2H1.A02(this.A00);
        ArrayList arrayListA0z = 001.A0z();
        NEW r4 = this.A03;
        String str2 = r4.A00;
        if (str2 != null) {
            MGV mgv2 = MGV.A0C;
            20X r8 = 1Rt.A02;
            long jA0G = 2J6.A0G();
            arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0s(r8, 1S9.A06(jA0G), 1S9.A06(jA0G), Fv5.A0l()), 1QN.A07, null, 1RT.A03, mgy, mgv2, GqK.A00, str2, null, null, null, null, str, 0, 0, 0, false, false, false, false));
        }
        20X r18 = 1Rt.A02;
        1Rt r52 = 20Y.A0d(20Y.A05(new G2g(0Rv.A00, Fv3.A00(r73, 2J6.A0H())), AbstractC5346Mmq.A0H(r73, 2H1.A02(r18), MGY.A3K, str)), true);
        ArrayList arrayListA0z2 = 001.A0z();
        List list = r4.A02;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            MP2 mp2 = (MP2) obj;
            String str3 = mp2.A02;
            C6046Mzu c6046Mzu = c6042Mzq.A01;
            1Rt r25 = 2H1.A02(r18);
            C6553NMb c6553NMb = null;
            C3893M3c c3893M3c = C3893M3c.A00;
            1QN r26 = 1QN.A07;
            1RT r28 = 1RT.A03;
            C3487Ltr c3487Ltr = new C3487Ltr(null, null, null, r25, r26, null, r28, c6046Mzu, c3893M3c, str3, null, null, null, 0, 0, 0, false, false);
            String str4 = mp2.A01;
            C3487Ltr c3487Ltr2 = str4 != null ? new C3487Ltr(null, null, null, 2H1.A02(r18), r26, null, r28, c6042Mzq.A00, c3893M3c, str4, null, null, null, 0, 0, 0, false, false) : null;
            List list2 = mp2.A03;
            csz.A0q(list2, 0);
            C2724LhY c2724LhY = new C2724LhY();
            c2724LhY.A01 = list2;
            c2724LhY.A00 = c6403NEb;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            N00 n01 = new N00();
            n01.A00 = c2724LhY;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            String str5 = mp2.A00;
            if (str5 != null) {
                C3288Lqe c3288Lqe = new C3288Lqe(Fv7.A0V(r18), 7HS.A0y, AbstractC5346Mmq.A0N(r73, mgy, str));
                n00 = new N00();
                n00.A00 = c3288Lqe;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6553NMb = new C6553NMb(r73, this, str5, 28);
            } else {
                n00 = null;
            }
            String strA0o = str3;
            if (str4 != null) {
                strA0o = 0SF.A0o(str3, ", ", str4);
            }
            arrayListA0z2.add(new C3626Lw8(c3487Ltr, c3487Ltr2, r18, c6042Mzq, n01, n00, str3, str4, null, strA0o, str5 != null ? "android.widget.Button" : null, c6553NMb));
            if (i != 18k.A0C(list)) {
                arrayListA0z2.add(new 2JV(AbstractC5346Mmq.A0H(r73, 2H1.A0Y(Fv5.A0U(r18, 1), Fv6.A0u(68), Fv5.A0m()), MGY.A1N, str), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            }
            i = i2;
        }
        arrayListA0z.add(new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r62, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
