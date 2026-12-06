package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ8 {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public Float A05;
    public Float A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ8) {
                MQ8 mq8 = (MQ8) obj;
                if (this.A0A != mq8.A0A || this.A08 != mq8.A08 || this.A07 != mq8.A07 || this.A03 != mq8.A03 || Float.compare(this.A00, mq8.A00) != 0 || this.A09 != mq8.A09 || this.A04 != mq8.A04 || this.A02 != mq8.A02 || !csz.areEqual(this.A05, mq8.A05) || !csz.areEqual(this.A06, mq8.A06) || Float.compare(this.A01, mq8.A01) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03(2n6.A03(false, (((((((2n6.A03(this.A09, 18o.A01((2n6.A03(this.A07, 2n6.A03(this.A08, 4HW.A0A(this.A0A))) + this.A03) * 31, this.A00)) + this.A04) * 31) + this.A02) * 31) + 002.A04(this.A05)) * 31) + 18l.A04(this.A06)) * 31), this.A01);
    }

    public String toString() {
        boolean z = this.A0A;
        boolean z2 = this.A08;
        boolean z3 = this.A07;
        int i = this.A03;
        float f = this.A00;
        boolean z4 = this.A09;
        int i2 = this.A04;
        int i3 = this.A02;
        Float f2 = this.A05;
        Float f3 = this.A06;
        float f4 = this.A01;
        StringBuilder sbA0u = 18l.A0u("AdvancedListFormatConfig(isNestedUnorderedListEnabled=", z);
        sbA0u.append(", isNestedOrderedListEnabled=");
        sbA0u.append(z2);
        sbA0u.append(", isBulletScalerEnabled=");
        sbA0u.append(z3);
        sbA0u.append(", lineHeight=");
        sbA0u.append(i);
        sbA0u.append(", fontSize=");
        sbA0u.append(f);
        sbA0u.append(", isNestedOrderedListStylingEnabled=");
        sbA0u.append(z4);
        sbA0u.append(", topListSpacing=");
        sbA0u.append(i2);
        sbA0u.append(", bottomListSpacing=");
        sbA0u.append(i3);
        sbA0u.append(", bulletRadiusScale=");
        sbA0u.append(f2);
        sbA0u.append(", leadingMarginScale=");
        sbA0u.append(f3);
        sbA0u.append(", useUnorderedListAncestorsForBulletStyle=");
        sbA0u.append(false);
        sbA0u.append(", nestedListIndentationScale=");
        sbA0u.append(f4);
        return 002.A0P(sbA0u);
    }
}
