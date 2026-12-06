package X;

import android.graphics.Typeface;

/* JADX INFO: renamed from: X.MPb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4426MPb {
    public float A00;
    public float A01;
    public int A02;
    public Typeface A03;
    public NQH A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4426MPb) {
                C4426MPb c4426MPb = (C4426MPb) obj;
                if (!this.A03.equals(c4426MPb.A03) || Float.compare(this.A00, c4426MPb.A00) != 0 || Float.compare(this.A01, c4426MPb.A01) != 0 || Float.compare(0.0f, 0.0f) != 0 || !this.A04.equals(c4426MPb.A04) || this.A02 != c4426MPb.A02 || this.A05 != c4426MPb.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A05, (002.A05(this.A04, 18o.A01(18o.A01(18o.A01(18k.A07(this.A03), this.A00), this.A01), 0.0f)) + this.A02) * 31);
    }

    public String toString() {
        Typeface typeface = this.A03;
        float f = this.A00;
        float f2 = this.A01;
        NQH nqh = this.A04;
        int i = this.A02;
        boolean z = this.A05;
        StringBuilder sbA0t = 001.A0t(typeface, "TextStyleValues(typeface=");
        sbA0t.append(", fontSize=");
        sbA0t.append(f);
        sbA0t.append(18j.A00(236));
        sbA0t.append(f2);
        sbA0t.append(", lineSpacingExtra=");
        sbA0t.append(0.0f);
        sbA0t.append(", lineHeight=");
        sbA0t.append(nqh);
        sbA0t.append(", textColor=");
        sbA0t.append(i);
        return 7Bt.A0w(", forceInlineTruncation=", sbA0t, z);
    }
}
