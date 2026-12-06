package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MQn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4462MQn {
    public static final 1Jx A00(1Jx r2, String str) {
        csz.A0f(str);
        if (r2 == null || !1K3.A00) {
            return r2;
        }
        C2664Lga c2664Lga = new C2664Lga();
        c2664Lga.A00 = r2;
        c2664Lga.A01 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2664Lga;
    }
}
