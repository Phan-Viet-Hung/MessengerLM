package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MsF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5583MsF implements NS1 {
    public InterfaceC7005Nba A00;
    public boolean A01;

    public C5583MsF(InterfaceC7005Nba interfaceC7005Nba, boolean z) {
        this.A00 = interfaceC7005Nba;
        this.A01 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // X.NS1
    public boolean DwR() {
        return this.A01;
    }
}
