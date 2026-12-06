package X;

import android.graphics.Typeface;

/* JADX INFO: renamed from: X.MOi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4407MOi {
    public float A00;
    public float A01;
    public Typeface A02;
    public Float A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4407MOi) {
                C4407MOi c4407MOi = (C4407MOi) obj;
                if (!this.A02.equals(c4407MOi.A02) || Float.compare(this.A01, c4407MOi.A01) != 0 || !csz.areEqual(this.A03, c4407MOi.A03) || Float.compare(this.A00, c4407MOi.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03((18o.A01(18k.A07(this.A02), this.A01) + 002.A04(this.A03)) * 31, this.A00);
    }

    public String toString() {
        Typeface typeface = this.A02;
        float f = this.A01;
        Float f2 = this.A03;
        float f3 = this.A00;
        StringBuilder sbA0t = 001.A0t(typeface, "ArenaFoaTextStyle(typeface=");
        sbA0t.append(", textSizeSp=");
        sbA0t.append(f);
        sbA0t.append(", lineHeightSp=");
        sbA0t.append(f2);
        sbA0t.append(", letterSpacingEm=");
        sbA0t.append(f3);
        return 002.A0P(sbA0t);
    }
}
