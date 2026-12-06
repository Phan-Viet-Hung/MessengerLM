package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNP {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNP) {
                MNP mnp = (MNP) obj;
                if (this.A01 != mnp.A01 || this.A00 != mnp.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A0q("VerticalPadding(top=", ", bottom=", ")", this.A01, this.A00);
    }
}
