package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6K implements InterfaceC7007Nbc {
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final C4392MNt A05;
    public final Integer A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final List A0K;
    public final List A0L;
    public final List A0M;

    public N6K(C4392MNt c4392MNt, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, List list, List list2) {
        csz.A0e(list);
        this.A04 = str;
        this.A03 = str2;
        this.A00 = num;
        this.A06 = num2;
        this.A02 = str3;
        this.A01 = str4;
        this.A0C = str5;
        this.A09 = str6;
        this.A07 = str7;
        this.A0J = str8;
        this.A0I = str9;
        this.A0K = list;
        this.A0M = list2;
        this.A0B = str10;
        this.A0A = str11;
        this.A0D = str12;
        this.A0E = str13;
        this.A0G = str14;
        this.A0H = str15;
        this.A08 = str16;
        this.A0F = str17;
        this.A05 = c4392MNt;
        this.A0L = QJa.A00;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "professional_consent";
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
            if (obj instanceof N6K) {
                N6K n6k = (N6K) obj;
                if (!csz.areEqual(this.A04, n6k.A04) || !csz.areEqual(this.A03, n6k.A03) || this.A00 != n6k.A00 || this.A06 != n6k.A06 || !csz.areEqual(this.A02, n6k.A02) || !csz.areEqual(this.A01, n6k.A01) || !csz.areEqual(this.A0C, n6k.A0C) || !csz.areEqual(this.A09, n6k.A09) || !csz.areEqual(this.A07, n6k.A07) || !this.A0J.equals(n6k.A0J) || !csz.areEqual(this.A0I, n6k.A0I) || !this.A0K.equals(n6k.A0K) || !this.A0M.equals(n6k.A0M) || !csz.areEqual(this.A0B, n6k.A0B) || !csz.areEqual(this.A0A, n6k.A0A) || !csz.areEqual(this.A0D, n6k.A0D) || !csz.areEqual(this.A0E, n6k.A0E) || !this.A0G.equals(n6k.A0G) || !this.A0H.equals(n6k.A0H) || !csz.areEqual(this.A08, n6k.A08) || !csz.areEqual(this.A0F, n6k.A0F) || !csz.areEqual(this.A05, n6k.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = ((18o.A03(this.A04) * 31) + 18o.A03(this.A03)) * 31;
        int iIntValue = this.A00.intValue();
        int iA0I = Dhl.A0I(iIntValue != 0 ? "ALLOWED" : "NEEDS_CONSENT", iIntValue, iA03);
        Integer num = this.A06;
        return ((((002.A06(this.A0H, 002.A06(this.A0G, (((((((002.A05(this.A0M, 002.A05(this.A0K, (002.A06(this.A0J, (((((((((((iA0I + (num == null ? 0 : 624898883 + num.intValue())) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A0I)) * 31)) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A0E)) * 31)) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A0F)) * 31) + 18l.A04(this.A05);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A03;
        Integer num = this.A00;
        Integer num2 = this.A06;
        String str3 = this.A02;
        String str4 = this.A01;
        String str5 = this.A0C;
        String str6 = this.A09;
        String str7 = this.A07;
        String str8 = this.A0J;
        String str9 = this.A0I;
        List list = this.A0K;
        List list2 = this.A0M;
        String str10 = this.A0B;
        String str11 = this.A0A;
        String str12 = this.A0D;
        String str13 = this.A0E;
        String str14 = this.A0G;
        String str15 = this.A0H;
        String str16 = this.A08;
        String str17 = this.A0F;
        C4392MNt c4392MNt = this.A05;
        StringBuilder sbA0w = 001.A0w("ProfessionalConsentSectionContent(providerLabel=", str);
        sbA0w.append(", providerIconUrl=");
        sbA0w.append(str2);
        sbA0w.append(AbstractC1603L6w.A06(num, ", status=", sbA0w) != 0 ? "ALLOWED" : "NEEDS_CONSENT");
        sbA0w.append(", consentMode=");
        sbA0w.append(num2 != null ? "BUSINESS_ACCOUNT_SCOPE" : "null");
        sbA0w.append(", ctaLabel=");
        sbA0w.append(str3);
        AbstractC1604L6x.A18(", allowedLabel=", str4, str5, sbA0w);
        sbA0w.append(", allowedProviderLabel=");
        sbA0w.append(str6);
        sbA0w.append(", allowedDescription=");
        AbstractC1604L6x.A1D(str7, str8, sbA0w);
        AbstractC1604L6x.A1Q(sbA0w, str9);
        sbA0w.append(", bodySegments=");
        sbA0w.append(list);
        sbA0w.append(", regionalBodySegments=");
        sbA0w.append(list2);
        sbA0w.append(", assetsSectionHeader=");
        sbA0w.append(str10);
        sbA0w.append(", assetsFooter=");
        sbA0w.append(str11);
        sbA0w.append(", learnMoreLabel=");
        sbA0w.append(str12);
        sbA0w.append(", learnMoreUrl=");
        sbA0w.append(str13);
        sbA0w.append(", primaryLabel=");
        sbA0w.append(str14);
        sbA0w.append(", secondaryLabel=");
        sbA0w.append(str15);
        sbA0w.append(", allowedPrimaryLabel=");
        sbA0w.append(str16);
        sbA0w.append(", originalPrompt=");
        sbA0w.append(str17);
        return 18n.A0U(c4392MNt, ", pendingToolCall=", sbA0w);
    }
}
