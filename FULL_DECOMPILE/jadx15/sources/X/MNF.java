package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNF {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNF) {
                MNF mnf = (MNF) obj;
                if (!csz.areEqual(this.A01, mnf.A01) || this.A00 != mnf.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (18o.A03(this.A01) * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A0K(this.A00, "CaptionWidthObservation(resetKey=", this.A01, ", naturalWidthPx=", ")");
    }
}
