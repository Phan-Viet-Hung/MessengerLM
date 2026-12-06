package X;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3031LmV extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public N6G A02;
    public Integer A03;
    public Integer A04;
    public java.util.Map A05;

    public 1Jx render(2Gk r35) {
        csz.A0q(r35, 0);
        C4713MaP c4713MaPA00 = AbstractC5256Mki.A00(r35);
        r35.A09(-1238720504, 0);
        try {
            MYZ myz = (MYZ) 2Gp.A00(r35, C6568NMq.A01(c4713MaPA00, this, 41), new Object[]{c4713MaPA00, this.A04, this.A03});
            r35.A07();
            r35.A09(-1238720503, 0);
            N6G n6g = this.A02;
            MLI mliA00 = AbstractC4962MeW.A00(r35, n6g, myz, new NKX(C5312MmF.A00, 3));
            r35.A07();
            r35.A09(-1238720502, 0);
            AtomicBoolean atomicBooleanA01 = AbstractC4962MeW.A01(r35, n6g);
            r35.A07();
            Sl8 sl8 = mliA00.A00;
            20X r9 = 1Rt.A02;
            String str = n6g.A07;
            1Rt r4 = C6605NOc.A00(Fv7.A0a(r9, str), myz, this, r35, 25);
            2JS r22 = 2JS.A04;
            1Rt r17 = 2QR.A07(AbstractC5346Mmq.A0J(r35, 2H1.A02(this.A00), MGW.A1q), new C6605NOc(24, atomicBooleanA01, this, myz), 0.0f, 0.0f).A00(r4);
            ArrayList arrayListA0z = 001.A0z();
            String str2 = n6g.A02;
            if (str2 != null && !QJX.A19(str2)) {
                float fA03 = AbstractC1602L6v.A03(r35, AbstractC5346Mmq.A00(r35, MGT.A0c));
                8f6 r5 = 8f6.A00(fA03);
                4u6 r3 = new 4u6(AbstractC5346Mmq.A02(r35, MGW.A1r), 0.0f, AbstractC5346Mmq.A05(r35, MGY.A0E), true);
                float fA02 = AbstractC5346Mmq.A02(r35, MGW.A1s);
                8f2 r1 = Fv3.A0G(r35);
                r1.A28("MetaAIProductItemHeroCard");
                r1.A0R(0.0f);
                r1.A0f(fA02);
                r1.A0S(fA02);
                2Qr r2 = new 2Qr(2Qp.A0i);
                r2.A08(2Qt.A0B);
                r2.A0M = r5;
                r2.A0K = r3;
                float[] fArr = new float[8];
                int i = 0;
                do {
                    fArr[i] = fA03;
                    i++;
                } while (i < 8);
                r2.A06(MU7.A00(r35, fArr));
                ANS.A1A(r1, r2);
                Fv4.A1B(r1, str2, 4NS.A0B(this.A05, AbstractC4576MVb.A00));
                r1.A25(sl8);
                Fv7.A1I(r1, arrayListA0z);
            }
            1Rt r24 = 2H1.A0I(2QL.A0Q(r9, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), AbstractC5346Mmq.A0K(r35, MGX.A1s));
            ArrayList arrayListA0z2 = 001.A0z();
            String str3 = n6g.A05;
            java.util.Map map = this.A05;
            String str4 = n6g.A01;
            String str5 = n6g.A03;
            String str6 = n6g.A06;
            csz.A0f(map);
            C3095LnX c3095LnX = new C3095LnX();
            c3095LnX.A06 = str;
            c3095LnX.A04 = str3;
            c3095LnX.A07 = map;
            c3095LnX.A02 = str4;
            c3095LnX.A03 = str5;
            c3095LnX.A05 = str6;
            c3095LnX.A00 = 2;
            c3095LnX.A01 = r9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3095LnX);
            arrayListA0z.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r22, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r35.A07();
            throw th;
        }
    }
}
