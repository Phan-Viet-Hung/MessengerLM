package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N66 implements InterfaceC7007Nbc {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final List A04;
    public final List A05;

    public N66(String str, String str2, String str3, String str4, List list) {
        csz.A0f(list);
        this.A03 = str;
        this.A01 = str2;
        this.A04 = list;
        this.A00 = str3;
        this.A02 = str4;
        this.A05 = QJa.A00;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "quota_upsell";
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
            if (obj instanceof N66) {
                N66 n66 = (N66) obj;
                if (!csz.areEqual(this.A03, n66.A03) || !csz.areEqual(this.A01, n66.A01) || !this.A04.equals(n66.A04) || !csz.areEqual(this.A00, n66.A00) || !csz.areEqual(this.A02, n66.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A05(this.A04, ((18o.A03(this.A03) * 31) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A00)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A01;
        List list = this.A04;
        String str3 = this.A00;
        String str4 = this.A02;
        StringBuilder sbA0w = 001.A0w("QuotaUpsellSectionContent(title=", str);
        sbA0w.append(", body=");
        sbA0w.append(str2);
        sbA0w.append(", buttons=");
        sbA0w.append(list);
        sbA0w.append(18j.A00(1111));
        sbA0w.append(str3);
        return 4HX.A0l(", meterUsageType=", str4, sbA0w);
    }
}
