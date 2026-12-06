package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.LnP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3087LnP extends 1NX {
    public 1Jx A00;
    public 1Jx A01;
    public 1Jx A02;
    public 1Jx A03;
    public 1Jx A04;
    public CharSequence A05;
    public CharSequence A06;
    public CharSequence A07;

    public 1Jx render(2Gk r56) {
        20X r5 = Fv3.A0S(r56, 0);
        ArrayList arrayListA0z = 001.A0z();
        1Jx r0 = this.A02;
        if (r0 != null) {
            arrayListA0z.add(r0);
        }
        2JR r39 = 2JR.A03;
        Float fValueOf = Float.valueOf(1.0f);
        Float fA0i = ANR.A0i();
        1Rt r44 = 2QL.A0Q(r5, (1S9) null, fValueOf, fA0i, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        2JS r28 = 2JS.A04;
        2IP r2 = this.A01;
        1S9 r35 = 1S9.A06(r2 == null ? 2J6.A0J() : ANS.A07());
        1Rt r34 = AbstractC1602L6v.A0d(2QL.A0Q(r5, (1S9) null, Float.valueOf(r2 != null ? 0.0f : 1.0f), fA0i, (Float) null), 1S9.A06(r2 == null ? 2J6.A0J() : ANS.A07()), r2 == null ? 2J6.A0K() : ANS.A07());
        ArrayList arrayListA0z3 = 001.A0z();
        1S9 r25 = 1S9.A06(r2 == null ? 2J6.A0G() : ANS.A07());
        ArrayList arrayListA0z4 = 001.A0z();
        1Jx r1 = this.A00;
        if (r1 != null) {
            arrayListA0z4.add(r1);
        }
        1S9 r16 = Fv5.A0r();
        long jA0E = 2J6.A0E();
        1Rt r15 = Fv6.A0O(r5, jA0E);
        ArrayList arrayListA0z5 = 001.A0z();
        CharSequence charSequence = this.A06;
        if (charSequence != null) {
            arrayListA0z5.add(new C3428Lsu(null, r5, 2Qs.A02, MCS.TEXT_PRIMARY, null, charSequence, 0Rv.A0C, Integer.MAX_VALUE, false));
        }
        CharSequence charSequence2 = this.A05;
        if (charSequence2 != null) {
            arrayListA0z5.add(new C3428Lsu(null, r5, 2Qs.A02, MCS.TEXT_SECONDARY, null, charSequence2, 0Rv.A15, Integer.MAX_VALUE, false));
        }
        arrayListA0z4.add(new 2IP(r15, r16, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        arrayListA0z3.add(new 2IP(r5, r25, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        1Jx r3 = this.A03;
        if (r3 != null) {
            arrayListA0z3.add(r3);
        }
        arrayListA0z2.add(new 2IP(r34, r35, (1S9) null, (2JS) null, r28, r39, (5tT) null, (String) null, arrayListA0z3, false));
        if (r2 != null) {
            arrayListA0z2.add(r2);
        } else {
            1Jx r6 = this.A04;
            if (r6 != null) {
                2JR r20 = 2JR.A05;
                1Rt r17 = 2H1.A0l(Fv5.A0V(r5, 96), 1S9.A06(jA0E), Fv5.A0o());
                ArrayList arrayListA0w = 18l.A0w(r6);
                arrayListA0w.add(new C3428Lsu(null, r5, 2Qs.A02, MCS.TEXT_SECONDARY, null, this.A07, 0Rv.A15, Integer.MAX_VALUE, false));
                r2 = new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r20, (5tT) null, (String) null, arrayListA0w, false);
                arrayListA0z2.add(r2);
            }
        }
        arrayListA0z.add(new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r39, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
