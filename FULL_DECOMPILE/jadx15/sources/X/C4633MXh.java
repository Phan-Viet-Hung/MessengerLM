package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MXh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4633MXh {
    public int A00;
    public Integer A01;

    public static void A00(2np r2, 2Vu r3, Integer num, int i) {
        C4633MXh c4633MXh = new C4633MXh();
        c4633MXh.A00 = i;
        c4633MXh.A01 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        r3.A02(c4633MXh);
        r2.A03(c4633MXh);
    }
}
