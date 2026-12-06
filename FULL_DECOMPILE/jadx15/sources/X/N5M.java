package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N5M implements InterfaceC6687NRh {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N5M) {
                N5M n5m = (N5M) obj;
                if (!csz.areEqual(this.A00, n5m.A00) || !csz.areEqual(this.A02, n5m.A02) || !csz.areEqual(this.A01, n5m.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A02, 18k.A0A(this.A00)) + 18o.A03(this.A01);
    }

    public String toString() {
        return 0SF.A1E("Link(text=", this.A00, ", url=", this.A02, ", token=", this.A01, ")");
    }
}
