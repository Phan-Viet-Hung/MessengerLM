package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N69 implements InterfaceC7007Nbc {
    public final String A00;
    public final List A01;
    public final List A02;
    public final List A03;
    public final C4740Mas A04;
    public final String A05;
    public final String A06;
    public final C5152Mhr A07;
    public final boolean A08;

    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    public N69(String str, String str2, String str3, List list, List list2, List list3, C4740Mas c4740Mas, C5152Mhr c5152Mhr) {
        boolean z;
        this.A00 = str;
        this.A05 = str2;
        this.A07 = c5152Mhr;
        this.A02 = list;
        this.A06 = str3;
        this.A01 = list2;
        this.A03 = list3;
        this.A04 = c4740Mas;
        if (c5152Mhr == null) {
            z = list2 != null;
        }
        this.A08 = z;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return 18j.A00(1017);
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
    public boolean E4f() {
        return true;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N69) {
                N69 n69 = (N69) obj;
                if (!this.A00.equals(n69.A00) || !csz.areEqual(this.A05, n69.A05) || !csz.areEqual(this.A07, n69.A07) || !csz.areEqual(this.A02, n69.A02) || !csz.areEqual(this.A06, n69.A06) || !csz.areEqual(this.A01, n69.A01) || !csz.areEqual(this.A03, n69.A03) || !csz.areEqual(this.A04, n69.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((002.A05(this.A02, (((18k.A0A(this.A00) + 18o.A03(this.A05)) * 31) + 002.A04(this.A07)) * 31) + 18o.A03(this.A06)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A03)) * 31) + 18l.A04(this.A04);
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A05;
        C5152Mhr c5152Mhr = this.A07;
        List list = this.A02;
        String str3 = this.A06;
        List list2 = this.A01;
        List list3 = this.A03;
        C4740Mas c4740Mas = this.A04;
        StringBuilder sbA0w = 001.A0w("SearchResultSectionContent(responseId=", str);
        sbA0w.append(", queryUrl=");
        sbA0w.append(str2);
        sbA0w.append(", queryFavIcon=");
        sbA0w.append(c5152Mhr);
        sbA0w.append(", sources=");
        sbA0w.append(list);
        sbA0w.append(", searchEngine=");
        sbA0w.append(str3);
        sbA0w.append(", facepileFavicons=");
        sbA0w.append(list2);
        sbA0w.append(", steps=");
        sbA0w.append(list3);
        return 18n.A0U(c4740Mas, ", embeddedScreens=", sbA0w);
    }
}
