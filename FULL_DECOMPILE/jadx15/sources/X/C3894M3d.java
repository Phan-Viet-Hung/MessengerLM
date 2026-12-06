package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M3d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3894M3d extends AbstractC4337MLi {
    public final float A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final Integer A05;

    public C3894M3d(NS1 ns1, C4647MXv c4647MXv, Integer num, Integer num2, float f, int i, int i2, long j, long j2, long j3) {
        long jA0d;
        long jA0d2;
        if (i > 3) {
            jA0d = 2J6.A0K();
            jA0d2 = jA0d;
        } else {
            jA0d = 2J6.A0d(50);
            jA0d2 = 2J6.A0d(64);
        }
        long jA0D = 2J6.A0D();
        long jA07 = ANS.A07();
        super.A02 = jA0d;
        super.A00 = jA0d2;
        super.A01 = jA0D;
        this.A06 = c4647MXv;
        this.A07 = num;
        super.A05 = ns1;
        super.A03 = jA07;
        super.A04 = Fv3.A03(AbstractC5250Mkc.A00(MGQ.A08, ns1));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = num2;
        this.A00 = f;
        this.A03 = j;
        this.A04 = j2;
        this.A02 = j3;
        this.A01 = i2;
    }
}
