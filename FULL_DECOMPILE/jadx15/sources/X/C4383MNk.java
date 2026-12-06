package X;

/* JADX INFO: renamed from: X.MNk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4383MNk {
    public double A00;
    public double A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4383MNk) {
                C4383MNk c4383MNk = (C4383MNk) obj;
                if (Double.compare(this.A00, c4383MNk.A00) != 0 || Double.compare(this.A01, c4383MNk.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (7cm.A00(this.A00) * 31) + 7cm.A00(this.A01);
    }

    public String toString() {
        double d = this.A00;
        double d2 = this.A01;
        StringBuilder sbA0v = 001.A0v("PlaceGeoCoordinates(latitude=");
        sbA0v.append(d);
        sbA0v.append(", longitude=");
        sbA0v.append(d2);
        return 002.A0P(sbA0v);
    }
}
