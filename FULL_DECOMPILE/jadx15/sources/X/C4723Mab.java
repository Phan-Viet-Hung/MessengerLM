package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4723Mab {
    public U9o A00;

    public C4723Mab(U9o u9o) {
        this.A00 = u9o;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4723Mab) && this.A00 == ((C4723Mab) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("BehaviorUpdate(dragToDismiss=", this.A00);
    }
}
