package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNQ {
    public long A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNQ) {
                MNQ mnq = (MNQ) obj;
                if (!csz.areEqual(this.A01, mnq.A01) || this.A00 != mnq.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A00, 18k.A0A(this.A01));
    }

    public String toString() {
        return 0SF.A14("InlineLatexImageSource(uri=", this.A01, ", imageId=", ")", this.A00);
    }
}
