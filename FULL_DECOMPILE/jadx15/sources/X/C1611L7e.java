package X;

import java.util.BitSet;

/* JADX INFO: renamed from: X.L7e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1611L7e extends 3DF {
    public 1PS A00;
    public C1609L7c A01;
    public final BitSet A02;
    public final String[] A03;

    public C1611L7e(1PS r3, C1609L7c c1609L7c) {
        super(c1609L7c, r3, 0);
        this.A03 = new String[]{"maxTextSize", "secondsRemaining"};
        BitSet bitSetA12 = Fv5.A12();
        this.A02 = bitSetA12;
        this.A01 = c1609L7c;
        this.A00 = r3;
        bitSetA12.clear();
    }

    public /* bridge */ /* synthetic */ 1Jx A22() {
        3DF.A03(this.A02, this.A03);
        C1609L7c c1609L7c = this.A01;
        c1609L7c.A04 = new 1PX[]{c1609L7c.A02};
        if (04s.isZeroAlphaLoggingEnabled) {
            A0B();
        }
        return c1609L7c;
    }
}
