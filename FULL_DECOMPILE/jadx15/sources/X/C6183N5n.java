package X;

import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: renamed from: X.N5n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6183N5n implements InterfaceC7007Nbc {
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public List A0B;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "connector_action_card";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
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
            if (obj instanceof C6183N5n) {
                C6183N5n c6183N5n = (C6183N5n) obj;
                if (!csz.areEqual(this.A04, c6183N5n.A04) || this.A00 != c6183N5n.A00 || !csz.areEqual(this.A05, c6183N5n.A05) || !csz.areEqual(this.A0A, c6183N5n.A0A) || !csz.areEqual(this.A09, c6183N5n.A09) || !csz.areEqual(this.A07, c6183N5n.A07) || !csz.areEqual(this.A06, c6183N5n.A06) || !csz.areEqual(this.A03, c6183N5n.A03) || !csz.areEqual(this.A08, c6183N5n.A08) || !csz.areEqual(this.A02, c6183N5n.A02) || this.A01 != c6183N5n.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        String str2;
        int iA0A = 18k.A0A(this.A04);
        int iIntValue = this.A00.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "ADD_SCOPE";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "ADD_ACCOUNT";
                break;
            default:
                str = "CONNECT";
                break;
        }
        int iA06 = 002.A06(this.A0A, 002.A06(this.A05, Dhl.A0I(str, iIntValue, iA0A)));
        int iA08 = 0;
        int iA07 = (((002.A06(this.A03, (((((iA06 + 18o.A03(this.A09)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A02)) * 31;
        Integer num = this.A01;
        if (num != null) {
            int iIntValue2 = num.intValue();
            switch (iIntValue2) {
                case TonePalette.NEUTRAL /* 1 */:
                    str2 = "LINKED";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str2 = "UNLINKED";
                    break;
                default:
                    str2 = "INITIATED";
                    break;
            }
            iA08 = Dhj.A08(str2, iIntValue2);
        }
        return iA07 + iA08;
    }

    public String toString() {
        String str;
        String str2;
        String str3 = this.A04;
        Integer num = this.A00;
        String str4 = this.A05;
        String str5 = this.A0A;
        String str6 = this.A09;
        String str7 = this.A07;
        String str8 = this.A06;
        String str9 = this.A03;
        String str10 = this.A08;
        String str11 = this.A02;
        Integer num2 = this.A01;
        StringBuilder sbA0w = 001.A0w("ConnectorActionCardSectionContent(cardId=", str3);
        sbA0w.append(", action=");
        if (num != null) {
            switch (num.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "ADD_SCOPE";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "ADD_ACCOUNT";
                    break;
                default:
                    str = "CONNECT";
                    break;
            }
        } else {
            str = "null";
        }
        sbA0w.append(str);
        sbA0w.append(", connectorId=");
        AbstractC1604L6x.A1D(str4, str5, sbA0w);
        AbstractC1604L6x.A14(", subtitle=", str6, str7, sbA0w);
        sbA0w.append(", ctaLabel=");
        sbA0w.append(str8);
        sbA0w.append(", actionUrl=");
        sbA0w.append(str9);
        sbA0w.append(", scopeKey=");
        sbA0w.append(str10);
        sbA0w.append(", accountId=");
        sbA0w.append(str11);
        sbA0w.append(", status=");
        if (num2 != null) {
            switch (num2.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str2 = "LINKED";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str2 = "UNLINKED";
                    break;
                default:
                    str2 = "INITIATED";
                    break;
            }
        } else {
            str2 = "null";
        }
        return AbstractC1602L6v.A16(str2, sbA0w);
    }
}
