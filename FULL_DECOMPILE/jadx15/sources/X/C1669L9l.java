package X;

import java.util.BitSet;

/* JADX INFO: renamed from: X.L9l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1669L9l extends 3DF {
    public C1670L9m A00;
    public 1PS A01;
    public final BitSet A02;
    public final String[] A03;

    public C1669L9l(C1670L9m c1670L9m, 1PS r3) {
        super(c1670L9m, r3, 0);
        this.A03 = new String[]{"progress"};
        BitSet bitSetA11 = Fv5.A11();
        this.A02 = bitSetA11;
        this.A00 = c1670L9m;
        this.A01 = r3;
        bitSetA11.clear();
    }

    /* JADX INFO: renamed from: A23, reason: merged with bridge method [inline-methods] */
    public C1670L9m A22() {
        ANS.A1C(this, this.A02, this.A03, 1);
        return this.A00;
    }

    public void A24(float f) {
        this.A00.A01 = ((3DF) this).A03.A03(f);
    }

    public void A25(float f) {
        this.A00.A00 = f;
        this.A02.set(0);
    }
}
