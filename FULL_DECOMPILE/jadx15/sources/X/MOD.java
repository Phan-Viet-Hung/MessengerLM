package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOD {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOD) {
                MOD mod = (MOD) obj;
                if (!csz.areEqual(this.A00, mod.A00) || !csz.areEqual(this.A01, mod.A01) || !csz.areEqual(this.A02, mod.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, 002.A06(this.A01, 18k.A0A(this.A00)));
    }

    public String toString() {
        return 0SF.A1E("MetaAiTransparencyData(adminText=", this.A00, ", ctaText=", this.A01, ", ctaUrl=", this.A02, ")");
    }
}
