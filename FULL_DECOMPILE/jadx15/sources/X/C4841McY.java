package X;

/* JADX INFO: renamed from: X.McY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4841McY {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final C6034Mzi A07;
    public final AbstractC4253MIc A08;
    public final InterfaceC6997NbQ A09;
    public final InterfaceC6999NbS A0A;
    public final InterfaceC7000NbT A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final Integer A0H;

    public C4841McY(C6034Mzi c6034Mzi, AbstractC4253MIc abstractC4253MIc, InterfaceC6997NbQ interfaceC6997NbQ, InterfaceC6999NbS interfaceC6999NbS, InterfaceC7000NbT interfaceC7000NbT, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, float f, int i, int i2, int i3, int i4, int i5, int i6) {
        this.A0B = interfaceC7000NbT;
        this.A0H = num;
        this.A0G = num2;
        this.A09 = interfaceC6997NbQ;
        this.A0F = num3;
        this.A0E = num4;
        this.A03 = i;
        this.A0C = num5;
        this.A02 = i2;
        this.A01 = i3;
        this.A0D = num6;
        this.A05 = i4;
        this.A04 = i5;
        this.A08 = abstractC4253MIc;
        this.A06 = i6;
        this.A0A = interfaceC6999NbS;
        this.A07 = c6034Mzi;
        this.A00 = f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4841McY) {
                C4841McY c4841McY = (C4841McY) obj;
                if (!this.A0B.equals(c4841McY.A0B) || !csz.areEqual(this.A0H, c4841McY.A0H) || !csz.areEqual(this.A0G, c4841McY.A0G) || !csz.areEqual(this.A09, c4841McY.A09) || !csz.areEqual(this.A0F, c4841McY.A0F) || !csz.areEqual(this.A0E, c4841McY.A0E) || this.A03 != c4841McY.A03 || !csz.areEqual(this.A0C, c4841McY.A0C) || this.A02 != c4841McY.A02 || this.A01 != c4841McY.A01 || !csz.areEqual(this.A0D, c4841McY.A0D) || this.A05 != c4841McY.A05 || this.A04 != c4841McY.A04 || !this.A08.equals(c4841McY.A08) || this.A06 != c4841McY.A06 || !this.A0A.equals(c4841McY.A0A) || !csz.areEqual(this.A07, c4841McY.A07) || Float.compare(this.A00, c4841McY.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhg.A03((002.A05(this.A0A, (002.A05(this.A08, (((((((((((((((((((((((((((18k.A07(this.A0B) + 1) * 31) + 002.A04(this.A0H)) * 31) + 002.A04(this.A0G)) * 31) + 002.A04(this.A09)) * 31) + 002.A04(this.A0F)) * 31) + 002.A04(this.A0E)) * 31) - 766850501) * 31) + this.A03) * 31) + 002.A04(this.A0C)) * 31) + this.A02) * 31) + this.A01) * 31) + 002.A04(this.A0D)) * 31) + this.A05) * 31) + this.A04) * 31) + this.A06) * 31) + 18l.A04(this.A07)) * 31, this.A00);
    }

    public String toString() {
        InterfaceC7000NbT interfaceC7000NbT = this.A0B;
        Integer num = this.A0H;
        Integer num2 = this.A0G;
        InterfaceC6997NbQ interfaceC6997NbQ = this.A09;
        Integer num3 = this.A0F;
        Integer num4 = this.A0E;
        int i = this.A03;
        Integer num5 = this.A0C;
        int i2 = this.A02;
        int i3 = this.A01;
        Integer num6 = this.A0D;
        int i4 = this.A05;
        int i5 = this.A04;
        AbstractC4253MIc abstractC4253MIc = this.A08;
        int i6 = this.A06;
        InterfaceC6999NbS interfaceC6999NbS = this.A0A;
        C6034Mzi c6034Mzi = this.A07;
        float f = this.A00;
        StringBuilder sbA0t = 001.A0t(interfaceC7000NbT, "ButtonStyleValues(textVariant=");
        sbA0t.append(", textMaxLines=");
        sbA0t.append(1);
        sbA0t.append(", textCapSpacingDp=");
        sbA0t.append(num);
        sbA0t.append(", textBaselineSpacingDp=");
        sbA0t.append(num2);
        sbA0t.append(", startIconVariant=");
        sbA0t.append(interfaceC6997NbQ);
        sbA0t.append(", startIconSizeDp=");
        sbA0t.append(num3);
        sbA0t.append(", startIconMarginEndDp=");
        sbA0t.append(num4);
        sbA0t.append(", startIconAlignment=");
        sbA0t.append("CENTERED_WITH_TEXT");
        sbA0t.append(", heightDp=");
        sbA0t.append(i);
        AbstractC1604L6x.A1L(sbA0t, num5);
        sbA0t.append(", cornerRadiusDp=");
        sbA0t.append(i2);
        sbA0t.append(", borderWidthDp=");
        sbA0t.append(i3);
        sbA0t.append(", borderColor=");
        sbA0t.append(num6);
        sbA0t.append(", paddingStartDp=");
        sbA0t.append(i4);
        sbA0t.append(", paddingEndDp=");
        sbA0t.append(i5);
        sbA0t.append(", widthMode=");
        sbA0t.append(abstractC4253MIc);
        sbA0t.append(", touchExpansionDp=");
        sbA0t.append(i6);
        sbA0t.append(", pressedStateVariant=");
        sbA0t.append(interfaceC6999NbS);
        sbA0t.append(", loadingSpinnerVariant=");
        sbA0t.append(c6034Mzi);
        sbA0t.append(", disabledAlpha=");
        sbA0t.append(f);
        return 002.A0P(sbA0t);
    }
}
