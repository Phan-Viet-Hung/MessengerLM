package X;

/* JADX INFO: renamed from: X.MOl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4410MOl {
    public long A00;
    public long A01;
    public long A02;
    public java.util.Map A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4410MOl) {
                C4410MOl c4410MOl = (C4410MOl) obj;
                if (this.A02 != c4410MOl.A02 || this.A01 != c4410MOl.A01 || this.A00 != c4410MOl.A00 || !csz.areEqual(this.A03, c4410MOl.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A03, 002.A02(this.A00, 002.A02(this.A01, 002.A01(this.A02))));
    }

    public String toString() {
        long j = this.A02;
        long j2 = this.A01;
        long j3 = this.A00;
        java.util.Map map = this.A03;
        StringBuilder sbA0t = 18l.A0t("ArenaPriceHistorySnapshot(minTimestamp=", j);
        sbA0t.append(", maxTimestamp=");
        sbA0t.append(j2);
        sbA0t.append(", bucketSizeSeconds=");
        sbA0t.append(j3);
        return 18n.A0U(map, ", eventsByOutcome=", sbA0t);
    }
}
