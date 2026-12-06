package X;

/* JADX INFO: renamed from: X.MPu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4445MPu {
    public MGO A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4445MPu) {
                C4445MPu c4445MPu = (C4445MPu) obj;
                if (!csz.areEqual(this.A03, c4445MPu.A03) || !csz.areEqual(this.A06, c4445MPu.A06) || !csz.areEqual(this.A05, c4445MPu.A05) || !csz.areEqual(this.A04, c4445MPu.A04) || !csz.areEqual(this.A02, c4445MPu.A02) || this.A00 != c4445MPu.A00 || !csz.areEqual(this.A01, c4445MPu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A05(this.A00, ((((((((18o.A03(this.A03) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A06;
        String str3 = this.A05;
        String str4 = this.A04;
        String str5 = this.A02;
        MGO mgo = this.A00;
        String str6 = this.A01;
        StringBuilder sbA0w = 001.A0w("QuotaUiConfig(id=", str);
        sbA0w.append(", type=");
        AbstractC1604L6x.A1D(str2, str3, sbA0w);
        AbstractC1604L6x.A1Q(sbA0w, str4);
        sbA0w.append(", ctaLabel=");
        sbA0w.append(str5);
        sbA0w.append(", ctaAction=");
        sbA0w.append(mgo);
        return 4HX.A0l(", ctaActionUrl=", str6, sbA0w);
    }
}
