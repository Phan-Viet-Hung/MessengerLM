package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LgO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2652LgO extends 1NX {
    public EnumC4215MGl A00;
    public emx A01;

    public 1Jx render(2Gk r33) {
        2JS r16 = Fv3.A0r(r33, 0);
        1S9 r23 = 1S9.A06(C1806LFy.A04);
        20X r11 = 1Rt.A02;
        1Rt r22 = 2H1.A0W(r11, Fv5.A0o());
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A01;
        long j = C1806LFy.A08;
        csz.A0q(emxVar, 0);
        C2659LgV c2659LgV = new C2659LgV();
        c2659LgV.A01 = emxVar;
        c2659LgV.A00 = j;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c2659LgV);
        2JR r17 = 2JR.A03;
        1S9 r12 = 1S9.A06(C1806LFy.A05);
        ArrayList arrayListA0z2 = 001.A0z();
        Fv4.A0v(2ZT.A0F(r33, 2132541476), 2H1.A09(r11, C1806LFy.A06), arrayListA0z2);
        long j2 = C1806LFy.A07;
        C4850Mch c4850Mch = emxVar.A0O;
        1js r3 = 1js.A2C;
        arrayListA0z2.add(8hY.A0j(r33, "+", C4850Mch.A00(c4850Mch, r3), j2));
        EnumC4215MGl enumC4215MGl = this.A00;
        Fv4.A0v(2ZT.A0F(r33, enumC4215MGl.A01()), Fv6.A0K(r11, enumC4215MGl.logoHeightDp), arrayListA0z2);
        arrayListA0z.add(new 2JV(r11, r12, (1S9) null, (1S9) null, (2JS) null, r16, r17, (5tT) null, (String) null, arrayListA0z2, false));
        String strA0I = 2ZT.A0I(r33, 2132017735);
        long j3 = C1806LFy.A03;
        int iA00 = C4850Mch.A00(c4850Mch, r3);
        1PS r1 = r33.A0D;
        arrayListA0z.add(8hY.A0C(AbstractC1602L6v.A0M(r1.A0B, 4MF.A01(r1), MEL.BODY3), r33, 2Qs.A02, strA0I, iA00, j3));
        return new 2IP(r22, r23, (1S9) null, (2JS) null, r16, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
