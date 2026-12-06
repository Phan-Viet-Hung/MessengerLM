package X;

/* JADX INFO: renamed from: X.MPk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4435MPk {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4435MPk) {
                C4435MPk c4435MPk = (C4435MPk) obj;
                if (this.A05 != c4435MPk.A05 || this.A04 != c4435MPk.A04 || this.A03 != c4435MPk.A03 || this.A01 != c4435MPk.A01 || this.A00 != c4435MPk.A00 || this.A02 != c4435MPk.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((this.A05 * 31) + this.A04) * 31) + this.A03) * 31) + this.A01) * 31) + this.A00) * 31) + this.A02;
    }

    public String toString() {
        int i = this.A05;
        int i2 = this.A04;
        int i3 = this.A03;
        int i4 = this.A01;
        int i5 = this.A00;
        int i6 = this.A02;
        StringBuilder sbA0s = 001.A0s(i, "DotConfig(smallDotSizeDp=");
        sbA0s.append(", mediumDotSizeDp=");
        sbA0s.append(i2);
        sbA0s.append(", largeDotSizeDp=");
        sbA0s.append(i3);
        sbA0s.append(", dotSpacingDp=");
        sbA0s.append(i4);
        sbA0s.append(", activeDotColor=");
        sbA0s.append(i5);
        return AbstractC1604L6x.A0j(", inactiveDotColor=", sbA0s, i6);
    }
}
