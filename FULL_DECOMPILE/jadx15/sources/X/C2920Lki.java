package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2920Lki extends 1NX {
    public FbUserSession A00;
    public 1zx A01;
    public C2478Lcm A02;
    public MigColorScheme A03;
    public fum A04;

    /* JADX WARN: Code duplicated, block: B:6:0x004f  */
    public 1Jx render(2Gk r36) {
        boolean z;
        20X r7 = Fv3.A0S(r36, 0);
        ArrayList arrayListA0z = 001.A0z();
        2JR r23 = 2JR.A03;
        2QH r11 = 2QH.A04;
        1Rt r4 = 2H1.A0H(2H1.A0s(r7, 1S9.A07(r11), Fv8.A0l(), 1S9.A07(r11)), Fv8.A0n());
        MigColorScheme migColorScheme = this.A03;
        1Rt r2 = 20Y.A02(2QY.A00(20.0f, migColorScheme.Cxz(), migColorScheme.Cxz(), migColorScheme.Cxz()), r4);
        C2478Lcm c2478Lcm = this.A02;
        String str = c2478Lcm.A03;
        if (str != null) {
            z = str.length() == 0;
        }
        1Rt r17 = C6616NOn.A00(20Y.A0b(r2, !z), r36, this, 34);
        ArrayList arrayListA0z2 = 001.A0z();
        long jA0P = 2J6.A0P();
        1Rt r25 = 2H1.A0M(Fv5.A0W(r7, jA0P), 1S9.A07(r11));
        ArrayList arrayListA0z3 = 001.A0z();
        9A6 r12 = Fv3.A0Z();
        r12.setShape(1);
        r12.setColor(this.A03.DCs());
        1Rt r0 = Fv5.A0W(r7, jA0P);
        2JS r13 = 2JS.A04;
        Fv7.A18(r12, 2QL.A0R(r0, r13), arrayListA0z3, true);
        1i4 r14 = this.A02.A00 == MGI.IN_REVIEW ? 1i4.A21 : 1i4.A1h;
        1zx r1 = this.A01;
        1zw r3 = 1zw.A07;
        ANT.A0t(r1.A0C(r14, r3, this.A03.ChD()), Fv5.A0W(2QL.A0R(Fv6.A0W(2QL.A06(r7), 2J6.A0O()), r13), 2J6.A0Z()), arrayListA0z3);
        arrayListA0z2.add(new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        String str2 = c2478Lcm.A02;
        if (str2 != null && !QJX.A19(str2)) {
            1Rt r26 = 2QL.A0Q(2H1.A0M(r7, 1S9.A07(2QH.A07)), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z4 = 001.A0z();
            2Qm r5 = 2Qk.A04(r36.A0D, 0);
            r5.A2S(this.A03);
            r5.A2T(this.A02.A02);
            r5.A2F();
            r5.A27();
            r5.A24();
            7Bt.A1M(r5, arrayListA0z4);
            arrayListA0z2.add(new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        }
        if (str != null && !QJX.A19(str)) {
            1PS r6 = r36.A0D;
            1i4 r8 = 1tf.A01(r6.A0B) ? 1i4.A1t : 1i4.A1u;
            2KG r9 = 2KB.A04(r6);
            r9.A1X(r13);
            r9.A25(this.A01.A05(r8, r3));
            r9.A23(this.A03.ChD());
            ANS.A18(r9, arrayListA0z2);
        }
        arrayListA0z.add(new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r23, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
