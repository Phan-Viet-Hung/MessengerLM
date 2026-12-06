package X;

import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lhj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2735Lhj extends 1NX {
    public int A00;
    public int A01;
    public emx A02;

    public 1Jx render(2Gk r27) {
        20X r2 = Fv3.A0S(r27, 0);
        1Rt r9 = 2H1.A0V(r2, Fv5.A0r());
        2JS r14 = 2JS.A07;
        ArrayList arrayListA0z = 001.A0z();
        emx emxVar = this.A02;
        1PS r8 = r27.A0D;
        int i = this.A00;
        C4850Mch c4850Mch = emxVar.A0O;
        int iA00 = C4850Mch.A00(c4850Mch, 1js.A29);
        long jA0G = 2J6.A0G();
        arrayListA0z.add(C5329MmZ.A05(emxVar, r8, Integer.valueOf(iA00), i, jA0G, jA0G));
        1Rt r16 = 2QL.A0Q(2H1.A0T(r2, Fv5.A0u()), (1S9) null, (Float) null, 7Bs.A0d(), (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(8hY.A0j(r27, 2ZT.A0I(r27, this.A01), C4850Mch.A00(c4850Mch, 1js.A2C), 2J6.A02()));
        arrayListA0z.add(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
