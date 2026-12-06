package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MO6 {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MO6) {
                MO6 mo6 = (MO6) obj;
                if (!csz.areEqual(this.A01, mo6.A01) || !csz.areEqual(this.A02, mo6.A02) || !csz.areEqual(this.A00, mo6.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 002.A06(this.A02, 18k.A0A(this.A01)));
    }

    public String toString() {
        return 0SF.A1E("ArenaFoaPickConfidence(id=", this.A01, ", label=", this.A02, ", emoji=", this.A00, ")");
    }
}
