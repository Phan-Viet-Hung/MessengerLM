package X;

/* JADX INFO: renamed from: X.MNs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4391MNs {
    public int A00;
    public N68 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4391MNs) {
                C4391MNs c4391MNs = (C4391MNs) obj;
                if (!csz.areEqual(this.A01, c4391MNs.A01) || this.A00 != c4391MNs.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + this.A00;
    }

    public String toString() {
        N68 n68 = this.A01;
        return AbstractC1604L6x.A0j(", position=", 001.A0t(n68, "GridAdContent(ad="), this.A00);
    }
}
