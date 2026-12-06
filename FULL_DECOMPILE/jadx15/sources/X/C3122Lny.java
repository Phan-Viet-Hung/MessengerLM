package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lny, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3122Lny extends 1NX {
    public 1Jx A00;
    public 1Jx A01;
    public 1Jx A02;
    public 1Jx A03;
    public 1Jx A04;
    public 1Rt A05;
    public CharSequence A06;
    public CharSequence A07;
    public CharSequence A08;
    public boolean A09;

    public 1Jx render(2Gk r45) {
        1Ro r1;
        csz.A0q(r45, 0);
        Object objA0y = AbstractC1601L6u.A0y(r45, AbstractC4595MVu.A01);
        if (objA0y == null) {
            throw 001.A0P();
        }
        InterfaceC6749NTt interfaceC6749NTt = (InterfaceC6749NTt) objA0y;
        r45.A08(382368843);
        try {
            int iA00 = InterfaceC6749NTt.A00(r45, MCS.SURFACE_PAGE, interfaceC6749NTt);
            r45.A08(382368844);
            int iA01 = InterfaceC6749NTt.A00(r45, MCS.DIVIDER, interfaceC6749NTt);
            1Rt r33 = 20Y.A0G(this.A05, iA00);
            ArrayList arrayListA0z = 001.A0z();
            2JS r21 = 2JS.A04;
            20X r3 = 1Rt.A02;
            1Rt r6 = Fv5.A0V(r3, 54);
            long jA0E = 2J6.A0E();
            1Rt r16 = 2H1.A0k(r6, 1S9.A06(jA0E), Fv5.A0u());
            ArrayList arrayListA0z2 = 001.A0z();
            long jA0C = 2J6.A0C();
            1Rt r23 = 2H1.A0E(r3, jA0C);
            ArrayList arrayListA0z3 = 001.A0z();
            1Jx r2 = this.A00;
            if (r2 != null) {
                arrayListA0z3.add(r2);
            }
            arrayListA0z2.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            CharSequence charSequence = this.A08;
            Integer num = 0Rv.A0C;
            2Qs r37 = 2Qs.A02;
            Float fA0d = 7Bs.A0d();
            arrayListA0z2.add(new C3428Lsu(null, 2QL.A0Q(r3, (1S9) null, fA0d, fA0d, (Float) null), r37, MCS.TEXT_PRIMARY, null, charSequence, num, Integer.MAX_VALUE, true));
            arrayListA0z2.add(new 2IP(2H1.A0E(r3, jA0C), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            arrayListA0z.add(new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r21, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (this.A09) {
                1Rt r4 = 2QL.A0Q(r3, (1S9) null, fA0d, fA0d, (Float) null);
                AU4 au4 = AU3.A00;
                long jA07 = ANS.A07();
                r1 = AbstractC5327MmX.A05(r45, Fv6.A0U(r4, jA07), C1612L7f.A03(this, 36), jA07, jA07);
            } else {
                r1 = this.A01;
            }
            if (r1 != null) {
                arrayListA0z.add(r1);
            }
            1Jx r5 = this.A03;
            if (r5 != null) {
                arrayListA0z.add(r5);
            }
            arrayListA0z.add(new Ga0(r3, iA01, 2J6.A0d(1)));
            long jA09 = 2J6.A09();
            1S9 r17 = 1S9.A06(jA09);
            1Rt r18 = Fv8.A0W(2QL.A0Q(r3, (1S9) null, (Float) null, ANR.A0i(), (Float) null), jA0E, jA09);
            ArrayList arrayListA0z4 = 001.A0z();
            CharSequence charSequence2 = this.A06;
            if (charSequence2 != null) {
                arrayListA0z4.add(new C3428Lsu(null, r3, r37, MCS.TEXT_ERROR, null, charSequence2, 0Rv.A15, Integer.MAX_VALUE, true));
            }
            CharSequence charSequence3 = this.A07;
            if (charSequence3 != null) {
                arrayListA0z4.add(new C3428Lsu(null, r3, r37, MCS.TEXT_SECONDARY, null, charSequence3, 0Rv.A15, Integer.MAX_VALUE, true));
            }
            1Jx r7 = this.A02;
            if (r7 != null) {
                arrayListA0z4.add(r7);
            }
            1Jx r0 = this.A04;
            if (r0 != null) {
                arrayListA0z4.add(r0);
            }
            arrayListA0z.add(new 2IP(r18, r17, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            return new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
