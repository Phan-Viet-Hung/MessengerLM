package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNE {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNE) {
                MNE mne = (MNE) obj;
                if (this.A01 != mne.A01 || this.A00 != mne.A00) {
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
        return 0SF.A0q("CaptionGradientViewport(topOnScreenPx=", ", heightPx=", ")", this.A01, this.A00);
    }
}
