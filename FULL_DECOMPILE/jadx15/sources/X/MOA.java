package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOA {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOA) {
                MOA moa = (MOA) obj;
                if (!csz.areEqual(this.A00, moa.A00) || !csz.areEqual(this.A02, moa.A02) || !csz.areEqual(this.A01, moa.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A0A(this.A00) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        return 0SF.A1E("AiScene(id=", this.A00, ", title=", this.A02, ", imageUrl=", this.A01, ")");
    }
}
