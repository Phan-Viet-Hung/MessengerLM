package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNN {
    public int A00;
    public C4776MbT A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNN) {
                MNN mnn = (MNN) obj;
                if (this.A00 != mnn.A00 || !csz.areEqual(this.A01, mnn.A01)) {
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
        return 18n.A0U(this.A01, ", anchor=", 001.A0s(this.A00, "Match(index="));
    }
}
