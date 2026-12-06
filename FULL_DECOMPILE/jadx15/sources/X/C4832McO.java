package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.McO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4832McO {
    public gcE A00;
    public C4365MMr A01;
    public C4366MMs A02;
    public Integer A03;
    public String A04;
    public String A05;
    public String A06;
    public Yod A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public C4832McO() {
        C4365MMr c4365MMr = new C4365MMr();
        c4365MMr.A00 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        huj hujVar = huj.A01;
        this.A09 = false;
        this.A08 = false;
        this.A01 = c4365MMr;
        this.A04 = "";
        this.A03 = null;
        this.A02 = null;
        this.A07 = hujVar;
        this.A0A = false;
        this.A05 = null;
        this.A06 = null;
        this.A00 = null;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4832McO) {
                C4832McO c4832McO = (C4832McO) obj;
                if (this.A09 != c4832McO.A09 || this.A08 != c4832McO.A08 || !csz.areEqual(this.A01, c4832McO.A01) || !csz.areEqual(this.A04, c4832McO.A04) || !csz.areEqual(this.A03, c4832McO.A03) || !csz.areEqual(this.A02, c4832McO.A02) || !csz.areEqual(this.A07, c4832McO.A07) || this.A0A != c4832McO.A0A || !csz.areEqual(this.A05, c4832McO.A05) || !csz.areEqual(this.A06, c4832McO.A06) || this.A00 != c4832McO.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((2n6.A03(this.A0A, 002.A05(this.A07, (((002.A06(this.A04, 002.A05(this.A01, 2n6.A03(this.A08, 4HW.A0A(this.A09)))) + 002.A04(this.A03)) * 31) + 002.A04(this.A02)) * 31)) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A06)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        boolean z = this.A09;
        boolean z2 = this.A08;
        C4365MMr c4365MMr = this.A01;
        String str = this.A04;
        Integer num = this.A03;
        C4366MMs c4366MMs = this.A02;
        Yod yod = this.A07;
        boolean z3 = this.A0A;
        String str2 = this.A05;
        String str3 = this.A06;
        gcE gce = this.A00;
        StringBuilder sbA0u = 18l.A0u("UiState(isPersonaListVisible=", z);
        sbA0u.append(", isLoadingErrorComponentVisible=");
        sbA0u.append(z2);
        sbA0u.append(", loadingIndicatorState=");
        sbA0u.append(c4365MMr);
        sbA0u.append(", searchQuery=");
        sbA0u.append(str);
        sbA0u.append(", headerStringRes=");
        sbA0u.append(num);
        sbA0u.append(", noResultsTextState=");
        sbA0u.append(c4366MMs);
        sbA0u.append(", personas=");
        sbA0u.append(yod);
        sbA0u.append(", listHasAutoLoadMore=");
        sbA0u.append(z3);
        AbstractC1604L6x.A1R(sbA0u, str2);
        sbA0u.append(", sectionName=");
        sbA0u.append(str3);
        return 18n.A0U(gce, ", entrySection=", sbA0u);
    }
}
