package X;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3030LmU extends 1NX {
    public 1Rt A00;
    public InterfaceC6707NSb A01;
    public N6G A02;
    public Integer A03;
    public Integer A04;
    public java.util.Map A05;

    public 1Jx render(2Gk r35) {
        csz.A0q(r35, 0);
        C4713MaP c4713MaPA00 = AbstractC5256Mki.A00(r35);
        r35.A09(794959586, 0);
        try {
            MYZ myz = (MYZ) 2Gp.A00(r35, C6568NMq.A01(c4713MaPA00, this, 40), new Object[]{c4713MaPA00, this.A04, this.A03});
            r35.A07();
            r35.A09(794959587, 0);
            N6G n6g = this.A02;
            MLI mliA00 = AbstractC4962MeW.A00(r35, n6g, myz, new NKX(C5312MmF.A00, 3));
            r35.A07();
            r35.A09(794959588, 0);
            AtomicBoolean atomicBooleanA01 = AbstractC4962MeW.A01(r35, n6g);
            r35.A07();
            Sl8 sl8 = mliA00.A00;
            20X r18 = 1Rt.A02;
            1Rt r5 = C6605NOc.A00(r18, myz, this, r35, 23);
            MGY mgy = MGY.A0E;
            int iA06 = AbstractC5346Mmq.A06(r35, mgy, null);
            1PS r1 = r35.A0D;
            9BM r11 = 1Oi.A01(r1);
            2J8 r9 = 2J8.A02;
            r11.A06(r9, AbstractC5346Mmq.A02(r35, MGW.A1t));
            r11.A07(r9, iA06);
            MGT mgt = MGT.A0d;
            r11.A02(AbstractC5346Mmq.A00(r35, mgt));
            1Oi r10 = r11.A01();
            int iA07 = AbstractC5346Mmq.A06(r35, MGY.A2z, null);
            G2g g2g = new G2g(0Rv.A00, AbstractC1602L6v.A03(r35, AbstractC5346Mmq.A00(r35, mgt)));
            2JR r25 = 2JR.A06;
            2JS r24 = 2JS.A04;
            1Rt r26 = 2QL.A00(r10, Fv7.A0R(g2g, 20Y.A0G(AbstractC5346Mmq.A0J(r35, AbstractC5346Mmq.A0I(r35, this.A00, MGW.A1x), MGW.A1u), iA07)));
            MGX mgx = MGX.A1u;
            long jA09 = AbstractC5346Mmq.A09(r35, mgx);
            long jA010 = AbstractC5346Mmq.A09(r35, mgx);
            1Rt r2 = Fv3.A0U(2QR.A07(2H1.A0x(r26, (1S9) null, (1S9) null, (1S9) null, 1S9.A06(jA09), 1S9.A06(AbstractC5346Mmq.A09(r35, MGX.A1v)), 1S9.A06(jA010), (1S9) null).A00(r5), new C6605NOc(22, atomicBooleanA01, this, myz), 0.0f, 0.0f));
            String str = n6g.A07;
            1Rt r20 = 2Jv.A07(r2, str);
            ArrayList arrayListA0z = 001.A0z();
            String str2 = n6g.A02;
            if (str2 != null && !QJX.A19(str2)) {
                float fA03 = AbstractC1602L6v.A03(r35, AbstractC5346Mmq.A00(r35, MGT.A0f));
                float fA04 = AbstractC1602L6v.A03(r35, AbstractC5346Mmq.A00(r35, MGT.A0e));
                8f6 r14 = 8f6.A01(fA03, fA03, fA04, fA04);
                4u6 r3 = new 4u6(AbstractC5346Mmq.A02(r35, MGW.A1v), 0.0f, AbstractC5346Mmq.A06(r35, mgy, null), true);
                float fA02 = AbstractC5346Mmq.A02(r35, MGW.A1w);
                8f2 r12 = 8f0.A05(r1);
                Fv6.A1B(r12, "MetaAIProductItemCard", fA02);
                2Qr r6 = new 2Qr(2Qp.A0i);
                r6.A08(2Qt.A0B);
                r6.A0M = r14;
                r6.A0K = r3;
                float[] fArr = new float[8];
                int i = 0;
                loop0: while (true) {
                    float f = fA03;
                    do {
                        fArr[i] = f;
                        i++;
                        if (i >= 8) {
                            break loop0;
                        }
                        f = fA04;
                    } while (i >= 4);
                }
                r6.A06(MU7.A00(r35, fArr));
                ANS.A1A(r12, r6);
                Fv4.A1B(r12, str2, 4NS.A0B(this.A05, AbstractC4576MVb.A00));
                r12.A25(sl8);
                Fv7.A1I(r12, arrayListA0z);
            }
            String str3 = n6g.A05;
            java.util.Map map = this.A05;
            String str4 = n6g.A01;
            String str5 = n6g.A03;
            String str6 = n6g.A06;
            1Rt r4 = Fv8.A0W(2QL.A01(r18), 2J6.A09(), AbstractC5346Mmq.A09(r35, MGX.A1t));
            csz.A0f(map);
            C3095LnX c3095LnX = new C3095LnX();
            c3095LnX.A06 = str;
            c3095LnX.A04 = str3;
            c3095LnX.A07 = map;
            c3095LnX.A02 = str4;
            c3095LnX.A03 = str5;
            c3095LnX.A05 = str6;
            c3095LnX.A00 = 1;
            c3095LnX.A01 = r4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3095LnX);
            return new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, r24, r25, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r35.A07();
            throw th;
        }
    }
}
