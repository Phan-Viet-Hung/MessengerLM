package X;

/* JADX INFO: renamed from: X.MNj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4382MNj {
    public MCM A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4382MNj) {
                C4382MNj c4382MNj = (C4382MNj) obj;
                if (this.A00 != c4382MNj.A00 || !csz.areEqual(this.A01, c4382MNj.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (002.A04(this.A00) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        return 4HX.A0l(", time=", this.A01, 001.A0t(this.A00, "OpeningTimeData(day="));
    }
}
