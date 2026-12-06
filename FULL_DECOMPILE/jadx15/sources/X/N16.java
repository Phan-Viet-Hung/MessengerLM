package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N16 implements NR9 {
    public bFi A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N16) {
                N16 n16 = (N16) obj;
                if (!csz.areEqual(this.A01, n16.A01) || !csz.areEqual(this.A00, n16.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A0A(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", extraInfo=", 001.A0w("Handle(handle=", this.A01));
    }
}
