package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LnZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3097LnZ extends 1NX {
    public float A00;
    public int A01;
    public long A02;
    public MNJ A03;
    public MGY A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    public 1Jx render(2Gk r30) {
        csz.A0q(r30, 0);
        r30.A09(1835775228, 0);
        try {
            AbstractC5149Mho abstractC5149Mho = (AbstractC5149Mho) C6568NMq.A00(r30, this, new Object[0], 90);
            r30.A07();
            r30.A09(1835775229, 0);
            MNJ mnj = this.A03;
            boolean zA1X = Fv8.A1X(r30, NMD.A00(this, 20), new Object[]{mnj});
            r30.A09(1835775230, 0);
            2Vu r6 = Fv5.A0H(r30, C1655L8w.A01(86));
            abstractC5149Mho.A02 = new MXI(r6);
            r30.A09(1835775231, 0);
            2Vw.A00(r30, C6568NMq.A01(abstractC5149Mho, this, 89), new Object[]{this.A05});
            20X r7 = Fv3.A0R(r30);
            1Rt r3 = 2QL.A04(r7);
            long jA0J = 2J6.A0J();
            1Rt r10 = 2H1.A0j(r3, 1S9.A06(jA0J), 1S9.A06(jA0J));
            float fA00 = MUM.A00(r30) * 0.88f;
            if (345.0f <= fA00) {
                fA00 = 345.0f;
            }
            1Rt r13 = Fv5.A0P(r10, fA00);
            ArrayList arrayListA0z = 001.A0z();
            if (mnj != null && mnj.A01 && this.A06) {
                arrayListA0z.add(new iDL(2QL.A04(Fv6.A0S(r7, 2J6.A0S())), 1QN.A01, 0Rv.A00, (String) null));
            }
            if (zA1X) {
                arrayListA0z.add(new iDL(2QL.A04(Fv6.A0S(r7, 2J6.A0U())), 1QN.A01, 0Rv.A01, mnj != null ? mnj.A00 : null));
            }
            1Rt r16 = 2QR.A06(2Jv.A02(20Y.A0f(r7, true)), C6609NOg.A01(abstractC5149Mho, 61), 0.0f, 0.0f);
            2Qs r17 = 2Qs.A02;
            String strA0x = Fv3.A0x(r6);
            2QN r18 = 2QN.A03;
            long jA0b = 2J6.A0b(10.0f / Fv8.A00(r30));
            long jA0b2 = 2J6.A0b(this.A00);
            boolean z = this.A06;
            int i = !z ? 1 : 0;
            MGY mgy = this.A04;
            if (mgy == null) {
                mgy = z ? MGY.A2d : MGY.A2p;
            }
            arrayListA0z.add(8hY.A0I(r30, r16, r17, r18, (1S9) null, 1S9.A06(jA0b), strA0x, AbstractC5346Mmq.A06(r30, mgy, null), i, 0, -2233376, jA0b2, false));
            return new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r30.A07();
            throw th;
        }
    }
}
