package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNY {
    public int A00;
    public C5243MkT A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNY) {
                MNY mny = (MNY) obj;
                if (this.A00 != mny.A00 || !csz.areEqual(this.A01, mny.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, this.A00 * 31);
    }

    public String toString() {
        return 18n.A0U(this.A01, ", mediaItem=", 001.A0s(this.A00, "ResultItem(id="));
    }
}
