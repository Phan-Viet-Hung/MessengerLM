package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MAD extends AbstractC4348MLt {
    public C5114MhE A00 = new C5114MhE(null, true);

    public MAD() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MAD) && csz.areEqual(this.A00, ((MAD) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Error(errorInfo=", this.A00);
    }
}
