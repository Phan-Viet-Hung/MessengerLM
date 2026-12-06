package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2668Lge extends 1NX {
    public int A00;
    public C4282MJf A01;

    public 1Jx render(2Gk r20) {
        csz.A0q(r20, 0);
        r20.A09(-1084319211, 0);
        try {
            int iA00 = 001.A00(2nN.A00(r20, C1629L7w.A03(this, 39), NIB.A02(this, null, 38), new Object[]{this.A01}));
            r20.A07();
            int i = this.A00;
            int i2 = i - 1;
            if (iA00 > i2) {
                iA00 = i2;
            }
            1Rt r8 = 2H1.A02(2QL.A08(AbstractC1600L6t.A0S(), Fv6.A0r()));
            2JR r14 = 2JR.A03;
            2JS r13 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            Integer num = 0Rv.A00;
            EnumC4153MDw enumC4153MDw = EnumC4153MDw.A02;
            LH9 lh9 = new LH9("FDSPaginationDots");
            lh9.A01 = i;
            lh9.A00 = iA00;
            lh9.A03 = num;
            lh9.A02 = enumC4153MDw;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(lh9);
            return new 2JV(r8, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r13, r14, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r20.A07();
            throw th;
        }
    }
}
