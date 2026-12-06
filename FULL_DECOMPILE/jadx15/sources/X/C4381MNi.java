package X;

/* JADX INFO: renamed from: X.MNi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4381MNi {
    public C4382MNj A00;
    public C4382MNj A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4381MNi) {
                C4381MNi c4381MNi = (C4381MNi) obj;
                if (!csz.areEqual(this.A01, c4381MNi.A01) || !csz.areEqual(this.A00, c4381MNi.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A01) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        return 18n.A0U(this.A00, ", close=", 001.A0t(this.A01, "OpeningHoursData(open="));
    }
}
