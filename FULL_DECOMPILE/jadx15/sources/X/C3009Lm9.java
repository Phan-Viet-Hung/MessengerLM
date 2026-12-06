package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lm9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3009Lm9 extends 1NX {
    public 1Jx A00;
    public 1Jx A01;
    public 1Jx A02;
    public CharSequence A03;
    public CharSequence A04;
    public boolean A05;

    public 1Jx render(2Gk r39) {
        2JS r16 = Fv3.A0r(r39, 0);
        1S9 r12 = Fv5.A0u();
        boolean z = this.A05;
        1Rt r11 = 1Rt.A02;
        if (!z) {
            long jA0E = 2J6.A0E();
            r11 = 2H1.A0s(r11, 1S9.A06(jA0E), 1S9.A06(jA0E), Fv5.A0m());
        }
        ArrayList arrayListA0z = 001.A0z();
        1Rt r28 = 2QL.A0Q(r11, (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        1Jx r1 = this.A01;
        if (r1 != null) {
            arrayListA0z2.add(r1);
        }
        1Jx r9 = this.A02;
        if (r9 != null) {
            arrayListA0z2.add(new 2IP(Fv8.A0U(2QL.A06(r11), 2J6.A0c(-1.0f)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r9), false));
        }
        arrayListA0z.add(new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        1S9 r19 = Fv5.A0r();
        Float fA0d = 7Bs.A0d();
        1Rt r18 = 2QL.A0Q(r11, (1S9) null, fA0d, fA0d, (Float) null);
        ArrayList arrayListA0z3 = 001.A0z();
        arrayListA0z3.add(new C3428Lsu(null, r11, null, MCS.TEXT_SECONDARY, null, this.A03, z ? 0Rv.A15 : 0Rv.A1G, 1, false));
        arrayListA0z3.add(new C3428Lsu(null, r11, null, MCS.TEXT_PRIMARY, null, this.A04, z ? 0Rv.A0u : 0Rv.A0N, 2, false));
        arrayListA0z.add(new 2IP(r18, r19, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        1Jx r0 = this.A00;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        return new 2JV(r11, r12, (1S9) null, (1S9) null, (2JS) null, r16, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
