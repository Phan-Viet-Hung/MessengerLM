package X;

import java.util.BitSet;

/* JADX INFO: renamed from: X.Let, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2570Let extends 3DF {
    public C3708LxS A00;
    public 1PS A01;
    public BitSet A02;
    public String[] A03;

    public /* bridge */ /* synthetic */ 1Jx A22() {
        3DF.A04(this.A02, this.A03);
        C3708LxS c3708LxS = this.A00;
        1QV r1 = c3708LxS.A02;
        if (r1 == null) {
            r1 = 1Jx.newEventTrigger(this.A01, c3708LxS, 550255438);
        }
        this.A00.A02 = r1;
        A0B();
        return this.A00;
    }
}
