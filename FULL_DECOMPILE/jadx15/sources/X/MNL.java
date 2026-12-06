package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNL {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNL) {
                MNL mnl = (MNL) obj;
                if (!csz.areEqual(this.A01, mnl.A01) || this.A00 != mnl.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A01) + this.A00;
    }

    public String toString() {
        return 0SF.A0K(this.A00, "SharedPatternKey(regex=", this.A01, 000.A00(364), ")");
    }
}
