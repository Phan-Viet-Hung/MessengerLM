package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lpd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3225Lpd extends 1NX {
    public int A00;
    public static final long A05 = 2J6.A0d(72);
    public static final long A04 = 2J6.A0d(56);
    public static final long A03 = 2J6.A0K();
    public static final long A02 = 2J6.A09();
    public static final long A01 = 2J6.A07();

    public 1Jx render(2Gk r35) {
        2JS r23 = Fv3.A0r(r35, 0);
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        int i = this.A00;
        Integer num = 0Rv.A01;
        long j = A05;
        arrayListA0z.add(new C3432Lsy(null, null, 1S9.A06(j), 1S9.A06(j), null, null, null, num, i));
        1Rt r13 = AbstractC1603L6w.A0G(r3);
        ArrayList arrayListA0z2 = 001.A0z();
        Integer num2 = 0Rv.A00;
        long j2 = A04;
        long j3 = A02;
        long j4 = A01;
        arrayListA0z2.add(new C3432Lsy(null, 1S9.A06(j4), 1S9.A06(j2), 1S9.A06(j3), null, null, null, num2, i));
        arrayListA0z.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        1Rt r14 = ANS.A0P(r3, 2J6.A07());
        ArrayList arrayListA0z3 = 001.A0z();
        arrayListA0z3.add(new C3432Lsy(null, 1S9.A06(j4), 1S9.A06(A03), 1S9.A06(j3), null, null, null, num2, i));
        arrayListA0z.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
