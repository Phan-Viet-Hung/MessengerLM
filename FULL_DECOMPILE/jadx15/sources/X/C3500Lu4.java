package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lu4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3500Lu4 extends 1NX {
    public static final long A03;
    public static final long A04;
    public emx A00;
    public static final long A05 = 2J6.A03();
    public static final long A01 = 2J6.A0b(13.0f);
    public static final long A02 = 2J6.A0J();

    static {
        long jA0E = 2J6.A0E();
        A03 = jA0E;
        A04 = jA0E;
    }

    private final 2JV A03(65P r31, int i, int i2, int i3) {
        2JS r13 = 2JS.A07;
        20X r8 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A00;
        1PS r15 = r31.BMg();
        C4850Mch c4850Mch = emxVar.A0O;
        int iA00 = C4850Mch.A00(c4850Mch, 1js.A29);
        long j = A02;
        arrayListA0z.add(C5329MmZ.A05(emxVar, r15, Integer.valueOf(iA00), i, j, j));
        1Rt r20 = 2QL.A0Q(Fv6.A0T(r8, A03), (1S9) null, (Float) null, 7Bs.A0d(), (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(8hY.A0j(r31, 2ZT.A0I(r31, i2), C4850Mch.A00(c4850Mch, 1js.A1h), A05));
        arrayListA0z2.add(8hY.A0j(r31, 2ZT.A0I(r31, i3), C4850Mch.A00(c4850Mch, 1js.A2C), A01));
        arrayListA0z.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r14) {
        csz.A0q(r14, 0);
        1S9 r4 = 1S9.A06(A04);
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(A03(r14, 2132476561, 2132017656, 2132017655));
        arrayListA0z.add(A03(r14, 2132476420, 2132017654, 2132017653));
        return new 2IP(r3, r4, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
