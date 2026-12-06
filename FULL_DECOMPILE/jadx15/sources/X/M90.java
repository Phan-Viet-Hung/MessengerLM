package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M90 extends MJB {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M90) {
                M90 m90 = (M90) obj;
                if (this.A03 != m90.A03 || this.A04 != m90.A04 || this.A05 != m90.A05 || this.A07 != m90.A07 || Float.compare(this.A00, m90.A00) != 0 || Float.compare(this.A02, m90.A02) != 0 || Float.compare(this.A01, m90.A01) != 0 || this.A06 != m90.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18o.A01(18o.A01(18o.A01(2n6.A03(this.A07, ((((this.A03 * 31) + this.A04) * 31) + ((int) this.A05)) * 31), this.A00), this.A02), this.A01) + ((int) this.A06);
    }

    public String toString() {
        int i = this.A03;
        int i2 = this.A04;
        long j = this.A05;
        boolean z = this.A07;
        float f = this.A00;
        float f2 = this.A02;
        float f3 = this.A01;
        long j2 = this.A06;
        StringBuilder sbA0s = 001.A0s(i, "ColorHighlightParams(baseColor=");
        sbA0s.append(", highlightColor=");
        sbA0s.append(i2);
        sbA0s.append(ANQ.A00(28));
        sbA0s.append(j);
        sbA0s.append(", autoStart=");
        sbA0s.append(z);
        sbA0s.append(", dropoff=");
        sbA0s.append(f);
        sbA0s.append(", tilt=");
        sbA0s.append(f2);
        sbA0s.append(", intensity=");
        sbA0s.append(f3);
        sbA0s.append(", repeatDelayMs=");
        sbA0s.append(j2);
        return 002.A0P(sbA0s);
    }
}
