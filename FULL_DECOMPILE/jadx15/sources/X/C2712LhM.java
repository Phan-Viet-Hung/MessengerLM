package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LhM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2712LhM extends 1NX {
    public 1Rt A00;
    public LCo A01;

    public 1Jx render(2Gk r55) {
        csz.A0q(r55, 0);
        r55.A09(162885011, 0);
        try {
            LCo lCo = this.A01;
            C5169Mi8 c5169Mi8 = (C5169Mi8) 4a9.A01(r55, lCo.A0F);
            r55.A07();
            r55.A09(162885012, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r55);
            r55.A09(162885013, 0);
            C6570NMs.A01(r55, l9pA00, c5169Mi8, new Object[]{c5169Mi8.A07}, 71);
            r55.A07();
            2JS r46 = 2JS.A04;
            2JR r48 = 2JR.A03;
            1Rt r0 = this.A00;
            ArrayList arrayListA0z = 001.A0z();
            NIY niyA13 = AbstractC1600L6t.A13(lCo, 76);
            NIY niyA14 = AbstractC1600L6t.A13(lCo, 77);
            NIY niyA15 = AbstractC1600L6t.A13(lCo, 78);
            NIY niyA16 = AbstractC1600L6t.A13(lCo, 79);
            20X r7 = 1Rt.A02;
            1Rt r1 = 2QL.A0Q(r7, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            csz.A0q(l9pA00, 3);
            C3400LsS c3400LsS = new C3400LsS();
            c3400LsS.A02 = c5169Mi8;
            c3400LsS.A03 = niyA13;
            c3400LsS.A01 = l9pA00;
            c3400LsS.A05 = niyA14;
            c3400LsS.A04 = niyA15;
            c3400LsS.A06 = niyA16;
            c3400LsS.A00 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3400LsS);
            1Rt r11 = AbstractC1604L6x.A0H(2H1.A08(r7, 100.0f));
            long jA0G = 2J6.A0G();
            1Rt r42 = Fv6.A0a(r11, 1S9.A06(jA0G), jA0G);
            ArrayList arrayListA0z2 = 001.A0z();
            if (c5169Mi8.A0E) {
                boolean z = c5169Mi8.A0F;
                String str = c5169Mi8.A06;
                T1F t1f = T1F.A05;
                C5468MqN c5468MqN = new C5468MqN(l9pA00, this, 4);
                1Rt r16 = C6607NOe.A00(Fv6.A0L(Fv5.A0Q(r7, 100.0f), jA0G));
                7HS r28 = 7HS.A19;
                MGW mgw = MGW.A2C;
                Integer numA0M = AbstractC5346Mmq.A0M(r55);
                Integer num = 0Rv.A0u;
                C6570NMs c6570NMsA00 = C6570NMs.A00(l9pA00, this, 72);
                MGY mgy = MGY.A3Y;
                MGY mgy2 = MGY.A3Z;
                MGT mgt = MGT.A0m;
                MGX mgx = MGX.A2N;
                arrayListA0z2.add(new C3490Ltu(c5468MqN, r16, l9pA00, t1f, MGY.A07, null, null, null, MGT.A0l, MGW.A2D, C6050Mzy.A0G, C6050Mzy.A0H, new C4036M9h(r28, mgy, mgy2, mgt, MGU.A1D, mgw, MGW.A2B, mgx, mgx, num, numA0M, "Search Images", c6570NMsA00, true), null, str, "", null, null, null, null, 3, z));
            }
            arrayListA0z.add(new 2JV(r42, (1S9) null, (1S9) null, (1S9) null, r46, r46, r48, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r0, (1S9) null, (1S9) null, (2JS) null, r46, r48, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r55.A07();
            throw th;
        }
    }
}
