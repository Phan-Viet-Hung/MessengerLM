package X;

import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1808LGa extends LH3 {
    public int A00;
    public EnumC4090MBk A01;
    public ANb A02;
    public MAN A03;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        ANb aNb;
        EnumC4090MBk enumC4090MBk = this.A01;
        if (enumC4090MBk == null || (aNb = this.A02) == null) {
            return null;
        }
        1PS r4 = super.A02;
        C3762LyL c3762LyL = new C3762LyL();
        C2572Lev c2572Lev = new C2572Lev(c3762LyL, r4, 0);
        c2572Lev.A03 = new String[]{"level"};
        BitSet bitSetA11 = Fv5.A11();
        c2572Lev.A02 = bitSetA11;
        c2572Lev.A00 = c3762LyL;
        c2572Lev.A01 = r4;
        bitSetA11.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3762LyL.A03 = enumC4090MBk;
        bitSetA11.set(0);
        c3762LyL.A05 = this.A03;
        c3762LyL.A04 = aNb;
        c3762LyL.A00 = this.A00;
        c3762LyL.A02 = 40;
        c3762LyL.A01 = 100;
        return c2572Lev;
    }
}
