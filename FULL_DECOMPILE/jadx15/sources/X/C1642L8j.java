package X;

import java.util.BitSet;

/* JADX INFO: renamed from: X.L8j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1642L8j extends 3DF {
    public 1PS A00;
    public C1640L8h A01;
    public final BitSet A02;
    public final String[] A03;

    public C1642L8j(1PS r2, C1640L8h c1640L8h) {
        super(c1640L8h, r2, 0);
        this.A03 = new String[]{"content"};
        BitSet bitSetA11 = Fv5.A11();
        this.A02 = bitSetA11;
        this.A01 = c1640L8h;
        this.A00 = r2;
        bitSetA11.clear();
    }

    /* JADX INFO: renamed from: A23, reason: merged with bridge method [inline-methods] */
    public C1640L8h A22() {
        ANS.A1C(this, this.A02, this.A03, 1);
        return this.A01;
    }

    public void A24(1Jx r3) {
        this.A01.A03 = Fv7.A0O(r3);
        this.A02.set(0);
    }
}
