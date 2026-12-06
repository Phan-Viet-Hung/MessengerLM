package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNW {
    public int A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNW) {
                MNW mnw = (MNW) obj;
                if (this.A00 != mnw.A00 || this.A01 != mnw.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, this.A00 * 31);
    }

    public String toString() {
        int i = this.A00;
        return 7Bt.A0w(", isImeVisible=", 001.A0s(i, "ComposerInsets(navigationBarBottomPx="), this.A01);
    }
}
