package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPY {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C4407MOi A04;
    public C4407MOi A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPY) {
                MPY mpy = (MPY) obj;
                if (!csz.areEqual(this.A05, mpy.A05) || !csz.areEqual(this.A04, mpy.A04) || this.A03 != mpy.A03 || this.A02 != mpy.A02 || this.A00 != mpy.A00 || this.A01 != mpy.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((002.A05(this.A04, 18k.A07(this.A05)) + this.A03) * 31) + this.A02) * 31) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        C4407MOi c4407MOi = this.A05;
        C4407MOi c4407MOi2 = this.A04;
        int i = this.A03;
        int i2 = this.A02;
        int i3 = this.A00;
        int i4 = this.A01;
        StringBuilder sbA0t = 001.A0t(c4407MOi, "ArenaLineChartAppearance(tooltipTextStyle=");
        sbA0t.append(", endpointTextStyle=");
        sbA0t.append(c4407MOi2);
        sbA0t.append(", tooltipTextColor=");
        sbA0t.append(i);
        sbA0t.append(", tooltipBackgroundColor=");
        sbA0t.append(i2);
        sbA0t.append(", crosshairColor=");
        sbA0t.append(i3);
        return AbstractC1604L6x.A0j(", crosshairTickColor=", sbA0t, i4);
    }
}
