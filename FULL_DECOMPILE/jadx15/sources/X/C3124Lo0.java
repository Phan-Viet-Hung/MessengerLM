package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3124Lo0 extends 1NX {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public MQA A04;
    public MO9 A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public 1Jx render(2Gk r32) {
        int i;
        float f;
        csz.A0q(r32, 0);
        r32.A09(300382014, 0);
        try {
            2Vu r8 = C6567NMp.A03(r32, 43);
            r32.A09(300382015, 0);
            MPK mpk = this.A05.A01;
            String str = mpk.A01;
            2Vw.A00(r32, C1618L7l.A04(r8, 14), new Object[]{str});
            if (Fv8.A1W(r32, r8)) {
                boolean z = this.A08;
                i = this.A03;
                if (!z) {
                    i -= this.A02;
                }
            } else {
                i = this.A03 + this.A02;
            }
            if (4HX.A1X(r8) && this.A08) {
                f = this.A07 ? 1.0f : this.A00;
            } else {
                f = 0.0f;
            }
            r32.A09(300382016, 0);
            float f2 = i;
            fu1 fu1Var = AbstractC5272Mky.A01;
            4tk r11 = ei0.A02(r32, fu1Var, 0SF.A0o("caption-", str, "-translation-y"), f2);
            r32.A07();
            r32.A09(300382017, 0);
            4tk r10 = ei0.A02(r32, fu1Var, 0SF.A0o("caption-", str, "-alpha"), f);
            20X r6 = Fv3.A0R(r32);
            1Rt r2 = 2H1.A02(r6);
            long jA06 = Fv5.A06(this.A01);
            1Rt r21 = 65E.A01(AbstractC1603L6w.A0K(2QL.A06(2H1.A09(r2, jA06)), ANS.A07()), r11);
            ArrayList arrayListA0z = 001.A0z();
            2JR r16 = this.A06 ? 2JR.A05 : 2JR.A06;
            1Rt r12 = 20Y.A0b(65E.A00(2H1.A09(2H1.A02(r6), jA06), r10), false);
            ArrayList arrayListA0z2 = 001.A0z();
            5lx r3 = C3424Lsq.A08;
            boolean z2 = this.A07;
            MQA mqa = this.A04;
            boolean z3 = this.A09;
            boolean z4 = !4HX.A1X(r8);
            1Rt r7 = 2H1.A0A(r6, jA06);
            MB0 mb0 = MB0.BOUNDED_PER_BUBBLE;
            csz.A0f(mqa);
            C3424Lsq c3424Lsq = new C3424Lsq();
            c3424Lsq.A02 = mpk;
            c3424Lsq.A06 = z2;
            c3424Lsq.A01 = mqa;
            c3424Lsq.A07 = z3;
            c3424Lsq.A03 = mb0;
            c3424Lsq.A04 = null;
            c3424Lsq.A05 = z4;
            c3424Lsq.A00 = r7;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3424Lsq);
            arrayListA0z.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r16, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
