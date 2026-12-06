package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MN6 {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && 002.A0r(this, obj)) {
                MN6 mn6 = (MN6) obj;
                if (this.A00 != mn6.A00 || this.A01 != mn6.A01) {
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
        return 0SF.A0q("UTF16Range(", ", ", ")", this.A01, this.A00);
    }
}
