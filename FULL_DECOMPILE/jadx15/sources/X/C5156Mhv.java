package X;

/* JADX INFO: renamed from: X.Mhv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5156Mhv {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;

    public C5156Mhv(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.A05 = f;
        this.A00 = f2;
        this.A08 = f3;
        this.A06 = f4;
        this.A07 = f5;
        this.A01 = f6;
        this.A03 = f7;
        this.A04 = f8;
        this.A02 = f9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5156Mhv) {
                C5156Mhv c5156Mhv = (C5156Mhv) obj;
                if (Float.compare(this.A05, c5156Mhv.A05) != 0 || Float.compare(this.A00, c5156Mhv.A00) != 0 || Float.compare(this.A08, c5156Mhv.A08) != 0 || Float.compare(this.A06, c5156Mhv.A06) != 0 || Float.compare(this.A07, c5156Mhv.A07) != 0 || Float.compare(this.A01, c5156Mhv.A01) != 0 || Float.compare(this.A03, c5156Mhv.A03) != 0 || Float.compare(this.A04, c5156Mhv.A04) != 0 || Float.compare(this.A02, c5156Mhv.A02) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(18o.A01(18o.A01(18o.A01(18o.A01(18o.A01(18o.A01(18o.A01(Dhg.A01(this.A05), this.A00), this.A08), this.A06), this.A07), this.A01), this.A03), this.A04), this.A02);
    }

    public String toString() {
        float f = this.A05;
        float f2 = this.A00;
        float f3 = this.A08;
        float f4 = this.A06;
        float f5 = this.A07;
        float f6 = this.A01;
        float f7 = this.A03;
        float f8 = this.A04;
        float f9 = this.A02;
        StringBuilder sbA0v = 001.A0v("SpeechIndicatorParameters(topRingAlpha=");
        sbA0v.append(f);
        sbA0v.append(", backgroundRingAlpha=");
        sbA0v.append(f2);
        sbA0v.append(", topRingRotationAngleDiff=");
        sbA0v.append(f3);
        sbA0v.append(", topRingRotationAcceleration=");
        sbA0v.append(f4);
        sbA0v.append(", topRingRotationAccelerationFactor=");
        sbA0v.append(f5);
        sbA0v.append(", backgroundRingRotationAngleDiff=");
        sbA0v.append(f6);
        sbA0v.append(", pulseDiff=");
        sbA0v.append(f7);
        sbA0v.append(", ringWaveFactor=");
        sbA0v.append(f8);
        sbA0v.append(", gradientOffsetDiff=");
        sbA0v.append(f9);
        return 002.A0P(sbA0v);
    }

    public C5156Mhv() {
        this(0.5f, 1.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
    }
}
