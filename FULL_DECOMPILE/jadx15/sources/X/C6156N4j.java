package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N4j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6156N4j implements InterfaceC6682NRc {
    public C4780MbX A00;

    public C6156N4j() {
        C4780MbX c4780MbX = new C4780MbX();
        c4780MbX.A01 = "";
        c4780MbX.A02 = true;
        c4780MbX.A00 = "";
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c4780MbX;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6156N4j) && csz.areEqual(this.A00, ((C6156N4j) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Error(errorInfo=", this.A00);
    }
}
