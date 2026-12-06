package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNK {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNK) {
                MNK mnk = (MNK) obj;
                if (this.A01 != mnk.A01 || this.A00 != mnk.A00) {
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
        return 0SF.A0q("LineBreakSpacingConfig(spacingPx=", ", listSpacingPx=", ")", this.A01, this.A00);
    }
}
