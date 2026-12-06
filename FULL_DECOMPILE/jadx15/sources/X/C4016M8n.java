package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M8n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4016M8n extends MJA {
    public Throwable A00 = null;

    public C4016M8n() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4016M8n) && csz.areEqual(this.A00, ((C4016M8n) obj).A00));
    }

    public int hashCode() {
        Throwable th = this.A00;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public String toString() {
        return 18n.A0V("Failure(cause=", this.A00);
    }
}
