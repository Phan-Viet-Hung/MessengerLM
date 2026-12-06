package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOR {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOR) {
                MOR mor = (MOR) obj;
                if (!csz.areEqual(this.A00, mor.A00) || !csz.areEqual(this.A01, mor.A01) || !csz.areEqual(this.A02, mor.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((18o.A03(this.A00) * 31) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        return 0SF.A1E("Site(domain=", this.A00, ", pageTitle=", this.A01, ", url=", this.A02, ")");
    }
}
