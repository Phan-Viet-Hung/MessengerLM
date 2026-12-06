package X;

import app.hushmessenger.extension.TonePalette;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6D implements InterfaceC7007Nbc {
    public C4386MNn A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public List A0A;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "CALENDAR_OUTLOOK";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "GOOGLE_HEALTH_CONNECT";
            case 3:
                return "EMAIL_GMAIL";
            case 4:
                return "EMAIL_OUTLOOK";
            case 5:
                return "OTHER";
            default:
                return "CALENDAR_GOOGLE";
        }
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "3p_account_linking_upsell";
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
            if (obj instanceof N6D) {
                N6D n6d = (N6D) obj;
                if (!csz.areEqual(this.A09, n6d.A09) || !csz.areEqual(this.A08, n6d.A08) || !csz.areEqual(this.A05, n6d.A05) || !csz.areEqual(this.A03, n6d.A03) || !csz.areEqual(this.A04, n6d.A04) || !csz.areEqual(this.A07, n6d.A07) || this.A02 != n6d.A02 || this.A01 != n6d.A01 || !csz.areEqual(this.A06, n6d.A06) || !csz.areEqual(this.A00, n6d.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA06 = (002.A06(this.A04, 002.A06(this.A03, (((18k.A0A(this.A09) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A05)) * 31)) + 18o.A03(this.A07)) * 31;
        Integer num = this.A02;
        int iA05 = AbstractC1603L6w.A05(num, A00(num), iA06);
        int iIntValue = this.A01.intValue();
        switch (iIntValue) {
            case TonePalette.NEUTRAL /* 1 */:
                str = "LINKED";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                str = "UNLINKED";
                break;
            default:
                str = "INITIATED";
                break;
        }
        return ((Dhl.A0I(str, iIntValue, iA05) + 18o.A03(this.A06)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str;
        String str2 = this.A09;
        String str3 = this.A08;
        String str4 = this.A05;
        String str5 = this.A03;
        String str6 = this.A04;
        String str7 = this.A07;
        Integer num = this.A02;
        Integer num2 = this.A01;
        String str8 = this.A06;
        C4386MNn c4386MNn = this.A00;
        StringBuilder sbA0w = 001.A0w("AccountLinking3PUpsellSectionContent(title=", str2);
        AbstractC1604L6x.A14(", subtitle=", str3, str4, sbA0w);
        sbA0w.append(", ctaLabel=");
        sbA0w.append(str5);
        sbA0w.append(", ctaUrl=");
        sbA0w.append(str6);
        sbA0w.append(", originalPrompt=");
        sbA0w.append(str7);
        sbA0w.append(", integrationType=");
        sbA0w.append(num != null ? A00(num) : "null");
        sbA0w.append(", integrationStatus=");
        if (num2 != null) {
            switch (num2.intValue()) {
                case TonePalette.NEUTRAL /* 1 */:
                    str = "LINKED";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "UNLINKED";
                    break;
                default:
                    str = "INITIATED";
                    break;
            }
        } else {
            str = "null";
        }
        sbA0w.append(str);
        sbA0w.append(", integrationId=");
        sbA0w.append(str8);
        return 18n.A0U(c4386MNn, ", bottomsheet=", sbA0w);
    }
}
