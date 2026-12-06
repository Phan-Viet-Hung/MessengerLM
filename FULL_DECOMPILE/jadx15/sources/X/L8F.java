package X;

import java.util.BitSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8F extends 3DF {
    public L8E A00;
    public 1PS A01;
    public final BitSet A02;
    public final String[] A03;

    public L8F(L8E l8e, 1PS r3) {
        super(l8e, r3, 0);
        this.A03 = new String[]{"colors"};
        BitSet bitSetA11 = Fv5.A11();
        this.A02 = bitSetA11;
        this.A00 = l8e;
        this.A01 = r3;
        bitSetA11.clear();
    }

    /* JADX INFO: renamed from: A23, reason: merged with bridge method [inline-methods] */
    public L8E A22() {
        ANS.A1C(this, this.A02, this.A03, 1);
        return this.A00;
    }

    public void A24(int[] iArr) {
        this.A00.A02 = iArr;
        this.A02.set(0);
    }
}
