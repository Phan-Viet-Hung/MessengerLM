package X;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8D extends 1NX {
    public final NjA A00;
    public final Q9k A01;
    public final boolean A02;
    public static final int[] A04 = {2130706432, 0};
    public static final int[] A03 = {0, 2130706432};

    public L8D(NjA njA, Q9k q9k, boolean z) {
        this.A00 = njA;
        this.A01 = q9k;
        this.A02 = z;
    }

    public 1Jx render(2Gk r15) {
        csz.A0q(r15, 0);
        boolean z = false;
        r15.A09(-1003510268, 0);
        try {
            2mH r4 = 2mH.A02;
            2mN r1 = 1QY.A05(r4, "gradient_longPress");
            r1.A04(2ae.A00);
            AbstractC1601L6u.A1S(r1, 200);
            2mc.A00(r15, r1);
            r15.A07();
            if (NjR.A00(this.A01) != 0Rv.A1P) {
                this.A00.A04.A03();
                z = true;
            }
            2JR r9 = 2JR.A08;
            1Rt r0 = 2H1.A03(1Rt.A02, 100.0f);
            1PS r2 = r15.A0D;
            1Rt r5 = 20Y.A0C(4bK.A00(r2, r0, r4, "gradient_longPress"), AbstractC1602L6v.A01(this.A02 ? 1 : 0));
            ArrayList arrayListA0z = 001.A0z();
            L8F l8fA04 = L8E.A04(r2);
            l8fA04.A24(A04);
            l8fA04.A0D();
            l8fA04.A0S(100.0f);
            l8fA04.A0g(100.0f);
            arrayListA0z.add(l8fA04.A22());
            if (z) {
                L8F l8fA05 = L8E.A04(r2);
                l8fA05.A24(A03);
                l8fA05.A0F();
                l8fA05.A0S(100.0f);
                l8fA05.A0g(100.0f);
                arrayListA0z.add(l8fA05.A22());
            }
            return new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r9, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r15.A07();
            throw th;
        }
    }
}
