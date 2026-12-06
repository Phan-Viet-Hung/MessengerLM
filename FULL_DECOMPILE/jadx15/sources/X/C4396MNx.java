package X;

/* JADX INFO: renamed from: X.MNx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4396MNx {
    public long A00;
    public C4849Mcg A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4396MNx) {
                C4396MNx c4396MNx = (C4396MNx) obj;
                if (!csz.areEqual(this.A01, c4396MNx.A01) || this.A00 != c4396MNx.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A00, 18k.A07(this.A01));
    }

    public String toString() {
        C4849Mcg c4849Mcg = this.A01;
        long j = this.A00;
        StringBuilder sbA0t = 001.A0t(c4849Mcg, "CacheEntry(details=");
        sbA0t.append(7Bq.A00(14));
        sbA0t.append(j);
        return 002.A0P(sbA0t);
    }
}
