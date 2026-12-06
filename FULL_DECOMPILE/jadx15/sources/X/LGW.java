package X;

import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LGW extends LH3 {
    public 5nA A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0q(c4439MPo, 0);
        1PS r6 = super.A02;
        C3739Lxy c3739Lxy = new C3739Lxy();
        C2566Lep c2566Lep = new C2566Lep(c3739Lxy, r6, 0);
        c2566Lep.A03 = new String[]{"context", "isChecked", "isClickable", "isEnabled"};
        BitSet bitSetA0y = Fv3.A0y(4);
        c2566Lep.A02 = bitSetA0y;
        c2566Lep.A00 = c3739Lxy;
        c2566Lep.A01 = r6;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3739Lxy.A00 = c4439MPo;
        bitSetA0y.set(0);
        c3739Lxy.A02 = this.A01;
        bitSetA0y.set(1);
        c3739Lxy.A04 = this.A03;
        bitSetA0y.set(3);
        c3739Lxy.A03 = this.A02;
        bitSetA0y.set(2);
        c3739Lxy.A01 = this.A00;
        return c2566Lep;
    }
}
