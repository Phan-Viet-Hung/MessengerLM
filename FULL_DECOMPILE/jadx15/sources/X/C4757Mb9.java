package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mb9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4757Mb9 {
    public MJ8 A00 = null;
    public boolean A01 = false;

    public C4757Mb9() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4757Mb9) {
                C4757Mb9 c4757Mb9 = (C4757Mb9) obj;
                if (!csz.areEqual(this.A00, c4757Mb9.A00) || this.A01 != c4757Mb9.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 002.A04(this.A00) * 31);
    }

    public String toString() {
        MJ8 mj8 = this.A00;
        return 7Bt.A0w(", buttonsEnabled=", 001.A0t(mj8, "NuxUIState(nuxState="), this.A01);
    }
}
