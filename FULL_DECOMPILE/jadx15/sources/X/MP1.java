package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MP1 {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MP1) {
                MP1 mp1 = (MP1) obj;
                if (!csz.areEqual(this.A00, mp1.A00) || !csz.areEqual(this.A03, mp1.A03) || !csz.areEqual(this.A01, mp1.A01) || !csz.areEqual(this.A02, mp1.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A03, 18k.A0A(this.A00)) + 18o.A03(this.A01)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        return 0SF.A1H("ActionButton(actionId=", this.A00, ", label=", this.A03, ", clientActionId=", this.A01, ", deeplinkUrl=", this.A02, ")");
    }
}
