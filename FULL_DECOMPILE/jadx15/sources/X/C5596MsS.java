package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MsS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5596MsS implements NS5 {
    public C5596MsS() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // X.NS5
    public MWL FaC(1PS r4, boolean z, boolean z2) {
        LGW lgw = new LGW(r4);
        lgw.A03 = true;
        lgw.A02 = true;
        lgw.A01 = z2;
        lgw.A03 = z;
        lgw.A02 = false;
        lgw.A0U(false);
        AbstractC5347Mmr.A0T(lgw, 2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return MWL.A00(lgw);
    }
}
