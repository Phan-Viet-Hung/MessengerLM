package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N3V implements NRP {
    public boolean A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3V) {
                N3V n3v = (N3V) obj;
                if (this.A00 != n3v.A00 || this.A01 != n3v.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 4HW.A0A(this.A00));
    }

    public String toString() {
        return 0SF.A1P("FaceVerification(leftVerified=", ", rightVerified=", ")", this.A00, this.A01);
    }
}
