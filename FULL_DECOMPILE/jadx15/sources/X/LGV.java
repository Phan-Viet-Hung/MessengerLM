package X;

import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGV extends LH3 {
    public 5nA A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    /* JADX WARN: Code duplicated, block: B:7:0x0052  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        boolean z;
        csz.A0q(c4439MPo, 0);
        1PS r6 = super.A02;
        C3747Ly6 c3747Ly6 = new C3747Ly6();
        C2565Leo c2565Leo = new C2565Leo(c3747Ly6, r6, 0);
        c2565Leo.A03 = new String[]{"context", "isChecked", "isClickable", "isEnabled"};
        BitSet bitSetA0y = Fv3.A0y(4);
        c2565Leo.A02 = bitSetA0y;
        c2565Leo.A00 = c3747Ly6;
        c2565Leo.A01 = r6;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3747Ly6.A00 = c4439MPo;
        bitSetA0y.set(0);
        c3747Ly6.A02 = this.A01;
        bitSetA0y.set(1);
        boolean z2 = this.A03;
        c3747Ly6.A04 = z2;
        bitSetA0y.set(3);
        if (this.A02 && z2) {
            z = this.A00 != null;
        }
        c3747Ly6.A03 = z;
        bitSetA0y.set(2);
        c3747Ly6.A01 = this.A00;
        return c2565Leo;
    }
}
