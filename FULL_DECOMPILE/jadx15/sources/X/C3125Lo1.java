package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3125Lo1 extends 1NX {
    public float A00;
    public int A01;
    public int A02;
    public 1Rt A03;
    public MQA A04;
    public MPK A05;
    public Function1 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public 1Jx render(2Gk r45) {
        float f;
        int i;
        csz.A0q(r45, 0);
        MPK mpk = this.A05;
        String str = mpk.A01;
        String strA0b = 0SF.A0b("caption_deck_item_", str);
        r45.A09(-1111370587, 0);
        try {
            2mH r6 = 2mH.A03;
            2mN r3 = 1QY.A05(r6, strA0b);
            r3.A04(2ae.A0A);
            Fv3.A1F(AbstractC5272Mky.A00, r3, 300);
            2mc.A00(r45, r3);
            r45.A07();
            r45.A09(-1111370586, 0);
            2Vu r0 = C6567NMp.A03(r45, 51);
            r45.A09(-1111370585, 0);
            2Vw.A00(r45, C1618L7l.A04(r0, 17), new Object[]{Unit.INSTANCE});
            if (Fv8.A1W(r45, r0) && this.A08) {
                f = this.A07 ? 1.0f : this.A00;
            } else {
                f = 0.0f;
            }
            if (4HX.A1X(r0)) {
                i = this.A08 ? 0 : -this.A02;
            } else {
                i = this.A01;
            }
            r45.A09(-1111370584, 0);
            fu1 fu1Var = AbstractC5272Mky.A01;
            4tk r4 = ei0.A02(r45, fu1Var, 0SF.A0o("caption-", str, "-alpha"), f);
            r45.A07();
            r45.A09(-1111370583, 0);
            4tk r5 = ei0.A02(r45, fu1Var, 0SF.A0o("caption-", str, "-translation-y"), i);
            20X r10 = Fv3.A0R(r45);
            1Rt r34 = 4bK.A00(r45.A0D, 2H1.A02(r10).A00(this.A03), r6, strA0b);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r24 = 65E.A01(2H1.A02(r10), r5);
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r14 = 20Y.A0b(65E.A00(2H1.A02(r10), r4), false);
            ArrayList arrayListA0z3 = 001.A0z();
            5lx r2 = C3424Lsq.A08;
            boolean z = this.A07;
            MQA mqa = this.A04;
            boolean z2 = this.A09;
            MB0 mb0 = MB0.HOST_OWNED;
            Function1 function1 = this.A06;
            boolean z3 = !4HX.A1X(r0);
            csz.A0f(mqa);
            C3424Lsq c3424Lsq = new C3424Lsq();
            c3424Lsq.A02 = mpk;
            c3424Lsq.A06 = z;
            c3424Lsq.A01 = mqa;
            c3424Lsq.A07 = z2;
            c3424Lsq.A03 = mb0;
            c3424Lsq.A04 = function1;
            c3424Lsq.A05 = z3;
            c3424Lsq.A00 = r10;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c3424Lsq);
            arrayListA0z2.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
