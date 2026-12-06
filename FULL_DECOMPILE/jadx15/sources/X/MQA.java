package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQA {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public MEJ A08;
    public MNE A09;
    public MGV A0A;
    public List A0B;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQA) {
                MQA mqa = (MQA) obj;
                if (!csz.areEqual(this.A0B, mqa.A0B) || this.A06 != mqa.A06 || this.A08 != mqa.A08 || this.A0A != mqa.A0A || this.A03 != mqa.A03 || this.A07 != mqa.A07 || this.A01 != mqa.A01 || Float.compare(this.A00, mqa.A00) != 0 || this.A04 != mqa.A04 || this.A05 != mqa.A05 || this.A02 != mqa.A02 || !csz.areEqual(this.A09, mqa.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC1602L6v.A08((((((18o.A01((((((002.A05(this.A0A, 002.A05(this.A08, (18k.A07(this.A0B) + this.A06) * 31)) + this.A03) * 31) + this.A07) * 31) + this.A01) * 31, this.A00) + this.A04) * 31) + this.A05) * 31) + this.A02) * 31, 002.A04(this.A09));
    }

    public String toString() {
        List list = this.A0B;
        int i = this.A06;
        MEJ mej = this.A08;
        MGV mgv = this.A0A;
        int i2 = this.A03;
        int i3 = this.A07;
        int i4 = this.A01;
        float f = this.A00;
        int i5 = this.A04;
        int i6 = this.A05;
        int i7 = this.A02;
        MNE mne = this.A09;
        StringBuilder sbA0t = 001.A0t(list, "CaptionBubbleAppearance(backgroundColors=");
        sbA0t.append(", textColor=");
        sbA0t.append(i);
        AbstractC1604L6x.A10(mej, mgv, ", darkModeConfig=", sbA0t);
        sbA0t.append(", horizontalPaddingDp=");
        sbA0t.append(i2);
        sbA0t.append(", verticalPaddingDp=");
        sbA0t.append(i3);
        sbA0t.append(", cornerRadiusDp=");
        sbA0t.append(i4);
        sbA0t.append(", maxWidthPercent=");
        sbA0t.append(f);
        sbA0t.append(", maxVisibleLines=");
        sbA0t.append(i5);
        sbA0t.append(", startInsetDp=");
        sbA0t.append(i6);
        sbA0t.append(", endInsetDp=");
        sbA0t.append(i7);
        sbA0t.append(", gradientViewport=");
        sbA0t.append(mne);
        return 7Bt.A0w(", fadesInWords=", sbA0t, false);
    }
}
