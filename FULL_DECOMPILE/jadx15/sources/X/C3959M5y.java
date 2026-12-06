package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M5y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3959M5y extends AbstractC4273MIw {
    public boolean A00 = false;

    public C3959M5y() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3959M5y) && this.A00 == ((C3959M5y) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("NoInput(isStartingWithMemuOnboarding=", this.A00);
    }
}
