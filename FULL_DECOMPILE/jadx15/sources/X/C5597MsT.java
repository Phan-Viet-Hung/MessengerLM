package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MsT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5597MsT implements NS5 {
    public static final C5597MsT A00 = new C5597MsT();

    @Override // X.NS5
    public MWL FaC(1PS r4, boolean z, boolean z2) {
        LGX lgx = new LGX(r4);
        lgx.A03 = true;
        lgx.A02 = true;
        lgx.A01 = z2;
        lgx.A03 = z;
        lgx.A02 = false;
        lgx.A0U(false);
        AbstractC5347Mmr.A0T(lgx, 2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return MWL.A00(lgx);
    }
}
