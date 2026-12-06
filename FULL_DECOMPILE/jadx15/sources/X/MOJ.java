package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOJ {
    public int A00;
    public int A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOJ) {
                MOJ moj = (MOJ) obj;
                if (!csz.areEqual(this.A02, moj.A02) || this.A01 != moj.A01 || this.A00 != moj.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A0A(this.A02) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A19("ImageLoadResult(uri=", this.A02, ", width=", ", height=", ")", this.A01, this.A00);
    }
}
