package X;

import java.util.List;

/* JADX INFO: renamed from: X.N5i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6178N5i implements InterfaceC7007Nbc {
    public String A00;
    public String A01;
    public String A02;
    public List A03;
    public List A04;
    public C5152Mhr A05;
    public boolean A06;

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "search_result_v2";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A06;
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
            if (obj instanceof C6178N5i) {
                C6178N5i c6178N5i = (C6178N5i) obj;
                if (!csz.areEqual(this.A01, c6178N5i.A01) || !csz.areEqual(this.A00, c6178N5i.A00) || !csz.areEqual(this.A05, c6178N5i.A05) || !csz.areEqual(this.A04, c6178N5i.A04) || !csz.areEqual(this.A02, c6178N5i.A02) || !csz.areEqual(this.A03, c6178N5i.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A04, (((18k.A0A(this.A01) + 18o.A03(this.A00)) * 31) + 002.A04(this.A05)) * 31) + 18o.A03(this.A02)) * 31) + 18l.A04(this.A03);
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A00;
        C5152Mhr c5152Mhr = this.A05;
        List list = this.A04;
        String str3 = this.A02;
        List list2 = this.A03;
        StringBuilder sbA0w = 001.A0w("SearchResultV2SectionContent(responseId=", str);
        sbA0w.append(", queryUrl=");
        sbA0w.append(str2);
        sbA0w.append(", queryFavIcon=");
        sbA0w.append(c5152Mhr);
        sbA0w.append(", sources=");
        sbA0w.append(list);
        sbA0w.append(", searchEngine=");
        sbA0w.append(str3);
        return 18n.A0U(list2, ", facepileFavicons=", sbA0w);
    }
}
