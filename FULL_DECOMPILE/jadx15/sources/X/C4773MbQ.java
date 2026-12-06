package X;

/* JADX INFO: renamed from: X.MbQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4773MbQ {
    public final int A00;
    public final int A01;
    public final int A02;

    public C4773MbQ(int i, int i2, int i3) {
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4773MbQ) {
                C4773MbQ c4773MbQ = (C4773MbQ) obj;
                if (this.A02 != c4773MbQ.A02 || this.A01 != c4773MbQ.A01 || this.A00 != c4773MbQ.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A02 * 31) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A12("BorderData(widthDp=", ", cornerRadiusDp=", ", color=", ")", this.A02, this.A01, this.A00);
    }
}
