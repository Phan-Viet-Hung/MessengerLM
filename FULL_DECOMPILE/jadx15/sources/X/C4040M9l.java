package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M9l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4040M9l extends MJK {
    public boolean A00 = true;

    public C4040M9l() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4040M9l) && this.A00 == ((C4040M9l) obj).A00);
    }

    public int hashCode() {
        return 2n6.A01(this.A00);
    }

    public String toString() {
        return ANR.A0v("NavigateToMetaAIThread(shouldOpenKeyBoard=", this.A00);
    }
}
