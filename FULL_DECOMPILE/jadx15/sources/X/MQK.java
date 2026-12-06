package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQK {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public InterfaceC7000NbT A0K;
    public InterfaceC7000NbT A0L;
    public InterfaceC7000NbT A0M;
    public InterfaceC7000NbT A0N;
    public C4773MbQ A0O;
    public C4773MbQ A0P;
    public C4773MbQ A0Q;
    public NT1 A0R;
    public NT1 A0S;
    public Integer A0T;
    public Integer A0U;
    public Integer A0V;
    public Integer A0W;
    public Integer A0X;
    public Integer A0Y;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQK) {
                MQK mqk = (MQK) obj;
                if (!csz.areEqual(this.A0M, mqk.A0M) || !csz.areEqual(this.A0K, mqk.A0K) || this.A0A != mqk.A0A || !csz.areEqual(this.A0V, mqk.A0V) || this.A01 != mqk.A01 || !csz.areEqual(this.A0U, mqk.A0U) || !csz.areEqual(this.A0N, mqk.A0N) || this.A0D != mqk.A0D || this.A0C != mqk.A0C || this.A0E != mqk.A0E || this.A0W != mqk.A0W || this.A0Y != mqk.A0Y || !csz.areEqual(this.A0L, mqk.A0L) || this.A06 != mqk.A06 || this.A05 != mqk.A05 || this.A07 != mqk.A07 || this.A08 != mqk.A08 || this.A0F != mqk.A0F || this.A0H != mqk.A0H || this.A0I != mqk.A0I || this.A04 != mqk.A04 || this.A00 != mqk.A00 || this.A0B != mqk.A0B || this.A09 != mqk.A09 || !csz.areEqual(this.A0P, mqk.A0P) || this.A0J != mqk.A0J || !csz.areEqual(this.A0Q, mqk.A0Q) || this.A02 != mqk.A02 || !csz.areEqual(this.A0O, mqk.A0O) || !csz.areEqual(this.A0S, mqk.A0S) || this.A0G != mqk.A0G || this.A0X != mqk.A0X || !csz.areEqual(this.A0R, mqk.A0R) || this.A03 != mqk.A03 || this.A0T != mqk.A0T) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA08;
        int iA06 = (((((((((((((AbstractC1600L6t.A06(002.A05(this.A0K, 18k.A07(this.A0M)), this.A0A) + 002.A04(this.A0V)) * 31) + this.A01) * 31) + 002.A04(this.A0U)) * 31) + 002.A04(this.A0N)) * 31) + this.A0D) * 31) + this.A0C) * 31) + this.A0E) * 31;
        int iIntValue = this.A0W.intValue();
        int iA0I = Dhl.A0I(1 != iIntValue ? "FloatingLabel" : "EditTextHint", iIntValue, iA06);
        Integer num = this.A0Y;
        if (num == null) {
            iA08 = 0;
        } else {
            int iIntValue2 = num.intValue();
            switch (iIntValue2) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "Center";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "End";
                    break;
                default:
                    str = "Start";
                    break;
            }
            iA08 = Dhj.A08(str, iIntValue2);
        }
        return ((((((((((002.A05(this.A0O, (002.A05(this.A0Q, (002.A05(this.A0P, (((((((((((((((AbstractC1600L6t.A06((((((((iA0I + iA08) * 31) + 002.A04(this.A0L)) * 31) + this.A06) * 31) + this.A05) * 31, this.A07) + this.A08) * 31) + this.A0F) * 31) + this.A0H) * 31) + this.A0I) * 31) + this.A04) * 31) + this.A00) * 31) + this.A0B) * 31) + this.A09) * 31) + this.A0J) * 31) + this.A02) * 31) + 002.A04(this.A0S)) * 31) + this.A0G) * 31) + AbstractC4941MeB.A00(this.A0X)) * 31) + 18l.A04(this.A0R)) * 31) + this.A03) * 31) + AbstractC4941MeB.A00(this.A0T);
    }

    public String toString() {
        String str;
        String str2;
        InterfaceC7000NbT interfaceC7000NbT = this.A0M;
        InterfaceC7000NbT interfaceC7000NbT2 = this.A0K;
        int i = this.A0A;
        Integer num = this.A0V;
        int i2 = this.A01;
        Integer num2 = this.A0U;
        InterfaceC7000NbT interfaceC7000NbT3 = this.A0N;
        int i3 = this.A0D;
        int i4 = this.A0C;
        int i5 = this.A0E;
        Integer num3 = this.A0W;
        Integer num4 = this.A0Y;
        InterfaceC7000NbT interfaceC7000NbT4 = this.A0L;
        int i6 = this.A06;
        int i7 = this.A05;
        int i8 = this.A07;
        int i9 = this.A08;
        int i10 = this.A0F;
        int i11 = this.A0H;
        int i12 = this.A0I;
        int i13 = this.A04;
        int i14 = this.A00;
        int i15 = this.A0B;
        int i16 = this.A09;
        C4773MbQ c4773MbQ = this.A0P;
        int i17 = this.A0J;
        C4773MbQ c4773MbQ2 = this.A0Q;
        int i18 = this.A02;
        C4773MbQ c4773MbQ3 = this.A0O;
        NT1 nt1 = this.A0S;
        int i19 = this.A0G;
        Integer num5 = this.A0X;
        NT1 nt2 = this.A0R;
        int i20 = this.A03;
        Integer num6 = this.A0T;
        StringBuilder sbA0t = 001.A0t(interfaceC7000NbT, "TextInputStyleValues(inputTextVariant=");
        sbA0t.append(", disabledInputTextVariant=");
        sbA0t.append(interfaceC7000NbT2);
        sbA0t.append(", inputMaxLines=");
        sbA0t.append(i);
        sbA0t.append(", inputStaticPrefixLength=");
        sbA0t.append(0);
        sbA0t.append(", hintTextColor=");
        sbA0t.append(num);
        sbA0t.append(", cursorColor=");
        sbA0t.append(i2);
        sbA0t.append(", highlightColor=");
        sbA0t.append(num2);
        sbA0t.append(", labelTextVariant=");
        sbA0t.append(interfaceC7000NbT3);
        sbA0t.append(", labelCapSpacingDp=");
        sbA0t.append(i3);
        sbA0t.append(", labelBaselineSpacingDp=");
        sbA0t.append(i4);
        sbA0t.append(", labelMaxLines=");
        sbA0t.append(i5);
        sbA0t.append(", labelBehaviour=");
        if (num3 != null) {
            str = 1 - num3.intValue() != 0 ? "FloatingLabel" : "EditTextHint";
        } else {
            str = "null";
        }
        sbA0t.append(str);
        sbA0t.append(", textColumnVerticalAlignment=");
        if (num4 != null) {
            switch (num4.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str2 = "Center";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str2 = "End";
                    break;
                default:
                    str2 = "Start";
                    break;
            }
        } else {
            str2 = "null";
        }
        sbA0t.append(str2);
        sbA0t.append(", floatingLabelTextVariant=");
        sbA0t.append(interfaceC7000NbT4);
        sbA0t.append(", floatingLabelCapSpacingDp=");
        sbA0t.append(i6);
        sbA0t.append(", floatingLabelBaselineSpacingDp=");
        sbA0t.append(i7);
        sbA0t.append(", floatingLabelMaxLines=");
        sbA0t.append(i8);
        sbA0t.append(", floatingLabelStartDp=");
        sbA0t.append(0);
        sbA0t.append(", floatingLabelTopDp=");
        sbA0t.append(i9);
        sbA0t.append(", minHeightDp=");
        sbA0t.append(i10);
        sbA0t.append(", startPaddingDp=");
        sbA0t.append(i11);
        sbA0t.append(", topPaddingDp=");
        sbA0t.append(i12);
        sbA0t.append(", endPaddingDp=");
        sbA0t.append(i13);
        sbA0t.append(", bottomPaddingDp=");
        sbA0t.append(i14);
        sbA0t.append(", inputToLabelDp=");
        sbA0t.append(i15);
        sbA0t.append(", focusedBackgroundColor=");
        sbA0t.append(i16);
        sbA0t.append(", focusedBorder=");
        sbA0t.append(c4773MbQ);
        sbA0t.append(", unFocusedBackgroundColor=");
        sbA0t.append(i17);
        sbA0t.append(", unFocusedBorder=");
        sbA0t.append(c4773MbQ2);
        sbA0t.append(", disabledBackgroundColor=");
        sbA0t.append(i18);
        sbA0t.append(", disabledBorder=");
        sbA0t.append(c4773MbQ3);
        sbA0t.append(", startAddOn=");
        sbA0t.append(nt1);
        sbA0t.append(", startAddOnEndMarginDp=");
        sbA0t.append(i19);
        sbA0t.append(", startAddOnVerticalAlignment=");
        sbA0t.append(AbstractC4941MeB.A01(num5));
        sbA0t.append(", endAddOn=");
        sbA0t.append(nt2);
        sbA0t.append(", endAddOnStartMarginDp=");
        sbA0t.append(i20);
        sbA0t.append(", endAddOnVerticalAlignment=");
        return AbstractC1602L6v.A16(AbstractC4941MeB.A01(num6), sbA0t);
    }
}
