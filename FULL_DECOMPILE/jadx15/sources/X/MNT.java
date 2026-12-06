package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNT {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNT) {
                MNT mnt = (MNT) obj;
                if (!csz.areEqual(this.A00, mnt.A00) || this.A01 != mnt.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return 0SF.A1K("FaceSwapGenerationError(message=", this.A00, ", isRetryable=", ")", this.A01);
    }
}
