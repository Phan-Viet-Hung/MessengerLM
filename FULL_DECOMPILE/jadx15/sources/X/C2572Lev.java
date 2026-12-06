package X;

import java.util.BitSet;

/* JADX INFO: renamed from: X.Lev, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2572Lev extends 3DF {
    public C3762LyL A00;
    public 1PS A01;
    public BitSet A02;
    public String[] A03;

    public /* bridge */ /* synthetic */ 1Jx A22() {
        3DF.A05(this.A02, this.A03, 1);
        C3762LyL c3762LyL = this.A00;
        1QV r1 = c3762LyL.A06;
        if (r1 == null) {
            r1 = 1Jx.newEventTrigger(this.A01, c3762LyL, -1308625836);
        }
        this.A00.A06 = r1;
        A0B();
        return this.A00;
    }
}
