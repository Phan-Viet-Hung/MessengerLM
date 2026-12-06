package X;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LH4 extends AbstractC3495Ltz {
    public 5Hc A00;
    public String A01;

    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r34, MM5 mm5) {
        boolean zA1Q = 18m.A1Q(r34, mm5);
        r34.A09(1434690287, 0);
        try {
            69D r0 = 69D.A0v;
            1PS r8 = r34.A0D;
            long jA0B = AbstractC5343Mmn.A0B(r0, r8, r34);
            r34.A09(1434690288, 0);
            long jA07 = AbstractC5343Mmn.A07(mm5, 5vf.A0l, r34);
            r34.A07();
            r34.A09(1434690289, 0);
            long jA08 = AbstractC5343Mmn.A07(mm5, 5vf.A0k, r34);
            20X r11 = Fv3.A0R(r34);
            1Rt r4 = Fv6.A0P(Fv6.A0X(2H1.A0C(2H1.A0D(r11, jA07), jA08), jA0B), jA0B);
            4MF r1 = 4MF.A01(r8);
            C1661L9c c1661L9cA0A = r1.A0A(5LO.A04);
            9A6 r2 = 9A6.A00();
            4MH r3 = 4MH.A0U;
            long jA0F = AbstractC1602L6v.A0F(r1, r3);
            1PW r9 = r8.A0E;
            r2.setCornerRadius(AbstractC1600L6t.A08(r9, zA1Q ? 1 : 0, jA0F));
            r2.setStroke(AbstractC1600L6t.A08(r9, zA1Q ? 1 : 0, Fv3.A03(c1661L9cA0A.A00)), Fv5.A01((1js) c1661L9cA0A.A01, r8));
            AbstractC5343Mmn.A0H(r2, 1js.A1P, r8);
            1Rt r23 = AbstractC5181MiQ.A01(5eT.A05, r8, 20Y.A02(r2, r4), 4MF.A01(r8).A08(r3));
            2JR r28 = 2JR.A03;
            2JS r27 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            C6610NOh c6610NOhA03 = C6610NOh.A03(this, 104);
            long jA09 = ANS.A07();
            arrayListA0z.add(AbstractC5327MmX.A07(r34, r11, c6610NOhA03, null, null, jA09, jA09, zA1Q, false, false, zA1Q));
            return new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
