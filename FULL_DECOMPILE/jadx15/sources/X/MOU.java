package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOU {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOU) {
                MOU mou = (MOU) obj;
                if (!csz.areEqual(this.A02, mou.A02) || !csz.areEqual(this.A00, mou.A00) || !csz.areEqual(this.A01, mou.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A00, 18k.A0A(this.A02)) + 18o.A03(this.A01);
    }

    public String toString() {
        return 0SF.A1E("QuotaUpsellButton(label=", this.A02, ", action=", this.A00, ", deeplink=", this.A01, ")");
    }
}
