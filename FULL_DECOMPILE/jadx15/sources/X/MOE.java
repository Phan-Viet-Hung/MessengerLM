package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOE {
    public int A00;
    public String A01;
    public java.util.Map A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MOE) {
                MOE moe = (MOE) obj;
                if (!csz.areEqual(this.A01, moe.A01) || this.A00 != moe.A00 || !csz.areEqual(this.A02, moe.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A02, (18k.A0A(this.A01) + this.A00) * 31);
    }

    public String toString() {
        String str = this.A01;
        int i = this.A00;
        java.util.Map map = this.A02;
        StringBuilder sbA0w = 001.A0w("Key(uri=", str);
        sbA0w.append(", maxDimension=");
        sbA0w.append(i);
        return 18n.A0U(map, ", imageSourceExtras=", sbA0w);
    }
}
