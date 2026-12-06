package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mcf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4848Mcf {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final InterfaceC6999NbS A08;
    public final InterfaceC7000NbT A09;
    public final InterfaceC7000NbT A0A;
    public final InterfaceC7000NbT A0B;
    public final Integer A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final Integer A0H;
    public final Integer A0I;
    public final Integer A0J;
    public final Integer A0K;
    public final Integer A0L;
    public final Integer A0M;
    public final Integer A0N;
    public final Integer A0O;

    public C4848Mcf(InterfaceC6999NbS interfaceC6999NbS, InterfaceC7000NbT interfaceC7000NbT, InterfaceC7000NbT interfaceC7000NbT2, InterfaceC7000NbT interfaceC7000NbT3, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        csz.A0n(interfaceC7000NbT);
        csz.A0j(interfaceC7000NbT2);
        csz.A0e(interfaceC7000NbT3);
        this.A0A = interfaceC7000NbT;
        this.A0I = num;
        this.A0H = num2;
        this.A0G = num3;
        this.A03 = i;
        this.A04 = i2;
        this.A09 = interfaceC7000NbT2;
        this.A0E = num4;
        this.A0D = num5;
        this.A0C = num6;
        this.A01 = i3;
        this.A0B = interfaceC7000NbT3;
        this.A0L = num7;
        this.A0K = num8;
        this.A0J = num9;
        this.A0O = num10;
        this.A0N = num11;
        this.A05 = i4;
        this.A07 = i5;
        this.A02 = i6;
        this.A08 = interfaceC6999NbS;
        this.A06 = i7;
        this.A0M = num12;
        this.A0F = num13;
        this.A00 = i8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4848Mcf) {
                C4848Mcf c4848Mcf = (C4848Mcf) obj;
                if (!this.A0A.equals(c4848Mcf.A0A) || !csz.areEqual(this.A0I, c4848Mcf.A0I) || !csz.areEqual(this.A0H, c4848Mcf.A0H) || !csz.areEqual(this.A0G, c4848Mcf.A0G) || this.A03 != c4848Mcf.A03 || this.A04 != c4848Mcf.A04 || !this.A09.equals(c4848Mcf.A09) || !csz.areEqual(this.A0E, c4848Mcf.A0E) || !csz.areEqual(this.A0D, c4848Mcf.A0D) || !csz.areEqual(this.A0C, c4848Mcf.A0C) || this.A01 != c4848Mcf.A01 || !this.A0B.equals(c4848Mcf.A0B) || !csz.areEqual(this.A0L, c4848Mcf.A0L) || !csz.areEqual(this.A0K, c4848Mcf.A0K) || !csz.areEqual(this.A0J, c4848Mcf.A0J) || this.A0O != c4848Mcf.A0O || this.A0N != c4848Mcf.A0N || this.A05 != c4848Mcf.A05 || this.A07 != c4848Mcf.A07 || this.A02 != c4848Mcf.A02 || !this.A08.equals(c4848Mcf.A08) || this.A06 != c4848Mcf.A06 || this.A0M != c4848Mcf.A0M || this.A0F != c4848Mcf.A0F || this.A00 != c4848Mcf.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        String str2;
        int iA05 = (((((002.A05(this.A0B, (((((((002.A05(this.A09, (((((((((18k.A07(this.A0A) + 002.A04(this.A0I)) * 31) + 002.A04(this.A0H)) * 31) + 002.A04(this.A0G)) * 31) + this.A03) * 31) + this.A04) * 31) + 002.A04(this.A0E)) * 31) + 002.A04(this.A0D)) * 31) + 002.A04(this.A0C)) * 31) + this.A01) * 31) + 002.A04(this.A0L)) * 31) + 002.A04(this.A0K)) * 31) + 18l.A04(this.A0J)) * 31;
        int iIntValue = this.A0O.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "CENTER";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "END";
                break;
            default:
                str = "START";
                break;
        }
        int iA0I = Dhl.A0I(str, iIntValue, iA05);
        int iIntValue2 = this.A0N.intValue();
        switch (iIntValue2) {
            case TonePalette.NEUTRAL /* 1 */:
                str2 = "CENTER";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str2 = "END";
                break;
            default:
                str2 = "START";
                break;
        }
        return ((((((((002.A05(this.A08, (((((((((Dhl.A0I(str2, iIntValue2, iA0I) + this.A05) * 31) + 16) * 31) + this.A07) * 31) + 16) * 31) + this.A02) * 31) + this.A06) * 31) + AbstractC4940MeA.A00(this.A0M)) * 31) + 12) * 31) + AbstractC4940MeA.A00(this.A0F)) * 31) + this.A00;
    }

    public String toString() {
        String str;
        String str2;
        InterfaceC7000NbT interfaceC7000NbT = this.A0A;
        Integer num = this.A0I;
        Integer num2 = this.A0H;
        Integer num3 = this.A0G;
        int i = this.A03;
        int i2 = this.A04;
        InterfaceC7000NbT interfaceC7000NbT2 = this.A09;
        Integer num4 = this.A0E;
        Integer num5 = this.A0D;
        Integer num6 = this.A0C;
        int i3 = this.A01;
        InterfaceC7000NbT interfaceC7000NbT3 = this.A0B;
        Integer num7 = this.A0L;
        Integer num8 = this.A0K;
        Integer num9 = this.A0J;
        Integer num10 = this.A0O;
        Integer num11 = this.A0N;
        int i4 = this.A05;
        int i5 = this.A07;
        int i6 = this.A02;
        InterfaceC6999NbS interfaceC6999NbS = this.A08;
        int i7 = this.A06;
        Integer num12 = this.A0M;
        Integer num13 = this.A0F;
        int i8 = this.A00;
        StringBuilder sbA0t = 001.A0t(interfaceC7000NbT, "ListCellStyleValues(headlineTextVariant=");
        sbA0t.append(", headlineMaxLines=");
        sbA0t.append(num);
        sbA0t.append(", headlineCapSpacingDp=");
        sbA0t.append(num2);
        sbA0t.append(", headlineBaselineSpacingDp=");
        sbA0t.append(num3);
        sbA0t.append(", headlineToBodySpacingDp=");
        sbA0t.append(i);
        sbA0t.append(", headlineToMetaSpacingDp=");
        sbA0t.append(i2);
        sbA0t.append(", bodyTextVariant=");
        sbA0t.append(interfaceC7000NbT2);
        sbA0t.append(", bodyMaxLines=");
        sbA0t.append(num4);
        sbA0t.append(", bodyCapSpacingDp=");
        sbA0t.append(num5);
        sbA0t.append(", bodyBaselineSpacingDp=");
        sbA0t.append(num6);
        sbA0t.append(", bodyToMetaSpacingDp=");
        sbA0t.append(i3);
        sbA0t.append(", metaTextVariant=");
        sbA0t.append(interfaceC7000NbT3);
        sbA0t.append(", metaMaxLines=");
        sbA0t.append(num7);
        sbA0t.append(", metaCapSpacingDp=");
        sbA0t.append(num8);
        sbA0t.append(", metaBaselineSpacingDp=");
        sbA0t.append(num9);
        switch (AbstractC1603L6w.A06(num10, ", textColumnVerticalAlignment=", sbA0t)) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "CENTER";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "END";
                break;
            default:
                str = "START";
                break;
        }
        sbA0t.append(str);
        switch (AbstractC1603L6w.A06(num11, ", textColumnHorizontalAlignment=", sbA0t)) {
            case TonePalette.NEUTRAL /* 1 */:
                str2 = "CENTER";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str2 = "END";
                break;
            default:
                str2 = "START";
                break;
        }
        sbA0t.append(str2);
        sbA0t.append(", minHeightDp=");
        sbA0t.append(i4);
        sbA0t.append(", startPaddingDp=");
        sbA0t.append(16);
        sbA0t.append(", topPaddingDp=");
        sbA0t.append(i5);
        sbA0t.append(", endPaddingDp=");
        sbA0t.append(16);
        sbA0t.append(", bottomPaddingDp=");
        sbA0t.append(i6);
        sbA0t.append(", pressedStateVariant=");
        sbA0t.append(interfaceC6999NbS);
        sbA0t.append(", startAddOnEndMarginDp=");
        sbA0t.append(i7);
        sbA0t.append(", startAddOnVerticalAlignment=");
        sbA0t.append(AbstractC4940MeA.A01(num12));
        sbA0t.append(", endAddOnStartMarginDp=");
        sbA0t.append(12);
        sbA0t.append(", endAddOnVerticalAlignment=");
        sbA0t.append(AbstractC4940MeA.A01(num13));
        return AbstractC1604L6x.A0j(", badgeTopMarginDp=", sbA0t, i8);
    }
}
