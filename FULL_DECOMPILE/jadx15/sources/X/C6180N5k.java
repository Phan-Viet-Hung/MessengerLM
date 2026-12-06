package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.N5k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6180N5k implements InterfaceC7007Nbc {
    public N6B A00;
    public N6L A01;
    public N6F A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public boolean A08;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return this.A07;
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A08;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6180N5k) {
                C6180N5k c6180N5k = (C6180N5k) obj;
                if (!csz.areEqual(this.A00, c6180N5k.A00) || !csz.areEqual(this.A02, c6180N5k.A02) || this.A03 != c6180N5k.A03 || this.A06 != c6180N5k.A06 || this.A05 != c6180N5k.A05 || this.A04 != c6180N5k.A04 || !csz.areEqual(this.A01, c6180N5k.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA05 = 002.A05(this.A02, 18k.A07(this.A00));
        int iIntValue = this.A03.intValue();
        int iA0I = Dhl.A0I(1 != iIntValue ? "START" : "END", iIntValue, iA05);
        int iIntValue2 = this.A06.intValue();
        int iA0I2 = Dhl.A0I(1 != iIntValue2 ? "TOP" : "CENTER", iIntValue2, iA0I);
        int iIntValue3 = this.A05.intValue();
        switch (iIntValue3) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "SQUARE";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "VERTICAL";
                break;
            default:
                str = "CIRCLE";
                break;
        }
        int iA0I3 = Dhl.A0I(str, iIntValue3, iA0I2);
        int iIntValue4 = this.A04.intValue();
        return Dhl.A0I(1 != iIntValue4 ? "BESIDE_TEXT" : "ABOVE_TEXT", iIntValue4, iA0I3) + 002.A04(this.A01);
    }

    public String toString() {
        String str;
        String str2;
        String str3;
        String str4;
        N6B n6b = this.A00;
        N6F n6f = this.A02;
        Integer num = this.A03;
        Integer num2 = this.A06;
        Integer num3 = this.A05;
        Integer num4 = this.A04;
        N6L n6l = this.A01;
        StringBuilder sbA0t = 001.A0t(n6b, "RichListItemLayoutSectionContent(textContent=");
        sbA0t.append(", mediaContent=");
        sbA0t.append(n6f);
        sbA0t.append(", mediaHorizontalAlignment=");
        if (num != null) {
            str = 1 - num.intValue() != 0 ? "START" : "END";
        } else {
            str = "null";
        }
        sbA0t.append(str);
        sbA0t.append(", mediaVerticalAlignment=");
        if (num2 != null) {
            str2 = 1 - num2.intValue() != 0 ? "TOP" : "CENTER";
        } else {
            str2 = "null";
        }
        sbA0t.append(str2);
        sbA0t.append(", mediaShape=");
        if (num3 != null) {
            switch (num3.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str3 = "SQUARE";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str3 = "VERTICAL";
                    break;
                default:
                    str3 = "CIRCLE";
                    break;
            }
        } else {
            str3 = "null";
        }
        sbA0t.append(str3);
        sbA0t.append(", mediaPlacement=");
        if (num4 != null) {
            str4 = 1 - num4.intValue() != 0 ? "BESIDE_TEXT" : "ABOVE_TEXT";
        } else {
            str4 = "null";
        }
        sbA0t.append(str4);
        return 18n.A0U(n6l, ", firstPartyMedia=", sbA0t);
    }
}
