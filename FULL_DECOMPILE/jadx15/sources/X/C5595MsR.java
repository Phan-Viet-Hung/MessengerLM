package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MsR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5595MsR implements NS5 {
    public C5595MsR() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // X.NS5
    public MWL FaC(1PS r4, boolean z, boolean z2) {
        LGV lgv = new LGV(r4);
        lgv.A03 = true;
        lgv.A02 = true;
        lgv.A01 = z2;
        lgv.A03 = z;
        lgv.A02 = false;
        lgv.A0U(false);
        AbstractC5347Mmr.A0T(lgv, 2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return MWL.A00(lgv);
    }
}
