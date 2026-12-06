package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4732Mak {
    public boolean A00 = false;

    public C4732Mak() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4732Mak) && this.A00 == ((C4732Mak) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("SergeantBuckleyDemoPrototypeConfig(isSergeantBuckleyDemoEnabled=", this.A00);
    }
}
