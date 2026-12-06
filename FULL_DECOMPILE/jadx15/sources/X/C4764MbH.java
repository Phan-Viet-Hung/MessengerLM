package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4764MbH {
    public long A01 = 10000;
    public int A00 = 3;

    public C4764MbH() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4764MbH) {
                C4764MbH c4764MbH = (C4764MbH) obj;
                if (this.A01 != c4764MbH.A01 || this.A00 != c4764MbH.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((int) this.A01) * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A0t("Config(loadingTimeoutMs=", ", maxNetworkRetries=", ")", this.A00, this.A01);
    }
}
