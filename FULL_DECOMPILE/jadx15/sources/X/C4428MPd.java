package X;

import android.text.TextPaint;

/* JADX INFO: renamed from: X.MPd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4428MPd {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public long A04;
    public TextPaint A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4428MPd) {
                C4428MPd c4428MPd = (C4428MPd) obj;
                if (!csz.areEqual(this.A05, c4428MPd.A05) || this.A03 != c4428MPd.A03 || Float.compare(this.A00, c4428MPd.A00) != 0 || Float.compare(this.A01, c4428MPd.A01) != 0 || this.A02 != c4428MPd.A02 || this.A04 != c4428MPd.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = 18o.A01(18o.A01(AbstractC1600L6t.A06(18k.A07(this.A05), this.A03) * 31, this.A00), this.A01);
        int iA00 = 2n6.A00();
        return ((((((iA01 + iA00) * 31) + this.A02) * 31) + ((int) this.A04)) * 31) + iA00;
    }

    public String toString() {
        TextPaint textPaint = this.A05;
        int i = this.A03;
        float f = this.A00;
        float f2 = this.A01;
        int i2 = this.A02;
        long j = this.A04;
        StringBuilder sbA0t = 001.A0t(textPaint, "TextDisplayParams(textPaint=");
        sbA0t.append(", viewWidth=");
        sbA0t.append(i);
        sbA0t.append(", compoundPaddingLeft=");
        sbA0t.append(0);
        sbA0t.append(", compoundPaddingRight=");
        sbA0t.append(0);
        sbA0t.append(", lineSpacingExtra=");
        sbA0t.append(f);
        sbA0t.append(", lineSpacingMultiplier=");
        sbA0t.append(f2);
        sbA0t.append(", includeFontPadding=");
        sbA0t.append(false);
        sbA0t.append(", maxLines=");
        sbA0t.append(i2);
        sbA0t.append(", wordIntervalMs=");
        sbA0t.append(j);
        return 7Bt.A0w(", displayTextSoFar=", sbA0t, false);
    }
}
