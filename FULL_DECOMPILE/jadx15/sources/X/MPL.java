package X;

import android.graphics.Typeface;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPL {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public Typeface A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MPL) {
                MPL mpl = (MPL) obj;
                if (!csz.areEqual(this.A04, mpl.A04) || Float.compare(this.A02, mpl.A02) != 0 || Float.compare(this.A01, mpl.A01) != 0 || Float.compare(this.A00, mpl.A00) != 0 || this.A03 != mpl.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18o.A01(18o.A01(18o.A01(002.A04(this.A04) * 31, this.A02), this.A01), this.A00) + this.A03;
    }

    public String toString() {
        Typeface typeface = this.A04;
        float f = this.A02;
        float f2 = this.A01;
        float f3 = this.A00;
        int i = this.A03;
        StringBuilder sbA0t = 001.A0t(typeface, "ResolvedTypography(typeface=");
        sbA0t.append(", textSizeSp=");
        sbA0t.append(f);
        sbA0t.append(", lineHeightSp=");
        sbA0t.append(f2);
        sbA0t.append(", letterSpacingEm=");
        sbA0t.append(f3);
        return AbstractC1604L6x.A0j(", textColor=", sbA0t, i);
    }
}
