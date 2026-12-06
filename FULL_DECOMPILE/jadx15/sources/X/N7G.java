package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N7G implements InterfaceC6695NRp {
    public C5287MlS A00;

    public N7G(C5287MlS c5287MlS) {
        this.A00 = c5287MlS;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof N7G) && this.A00.equals(((N7G) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("ShowErrorPopUp(errorInfo=", this.A00);
    }
}
