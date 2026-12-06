package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOM {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOM) {
                MOM mom = (MOM) obj;
                if (!csz.areEqual(this.A00, mom.A00) || !csz.areEqual(this.A02, mom.A02) || !csz.areEqual(this.A01, mom.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1600L6t.A06(18o.A03(this.A00) * 31, 18o.A03(this.A02)) + 4HW.A07(this.A01);
    }

    public String toString() {
        return 0SF.A1H("PlacePhoto(id=", this.A00, ", url=", this.A02, ", type=", "null", ANQ.A00(189), this.A01, ")");
    }
}
