package X;

/* JADX INFO: renamed from: X.MbT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4776MbT {
    public final String A00;
    public final String A01;
    public final String A02;

    public C4776MbT(String str, String str2, String str3) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4776MbT) {
                C4776MbT c4776MbT = (C4776MbT) obj;
                if (!this.A01.equals(c4776MbT.A01) || !csz.areEqual(this.A00, c4776MbT.A00) || !csz.areEqual(this.A02, c4776MbT.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((18k.A0A(this.A01) + 18o.A03(this.A00)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        return 0SF.A1E("Anchor(token=", this.A01, ", label=", this.A00, ", url=", this.A02, ")");
    }
}
