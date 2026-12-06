package X;

/* JADX INFO: renamed from: X.M7g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3983M7g extends AbstractC4347MLs {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3983M7g) {
                C3983M7g c3983M7g = (C3983M7g) obj;
                if (!csz.areEqual(this.A05, c3983M7g.A05) || !csz.areEqual(this.A07, c3983M7g.A07) || !csz.areEqual(this.A06, c3983M7g.A06) || !csz.areEqual(this.A02, c3983M7g.A02) || !csz.areEqual(this.A04, c3983M7g.A04) || this.A08 != c3983M7g.A08 || !csz.areEqual(this.A03, c3983M7g.A03) || !csz.areEqual(this.A00, c3983M7g.A00) || !csz.areEqual(this.A01, c3983M7g.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A03, 2n6.A03(this.A08, (((002.A06(this.A06, 002.A06(this.A07, 18k.A0A(this.A05))) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A04)) * 31)) + 18o.A03(this.A00)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A07;
        String str3 = this.A06;
        String str4 = this.A02;
        String str5 = this.A04;
        boolean z = this.A08;
        String str6 = this.A03;
        String str7 = this.A00;
        String str8 = this.A01;
        StringBuilder sbA0v = 001.A0v("ProductEntity(productId=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        AbstractC1604L6x.A14(", productUrl=", str3, str4, sbA0v);
        sbA0v.append(", price=");
        sbA0v.append(str5);
        sbA0v.append(", isMarketplace=");
        sbA0v.append(z);
        sbA0v.append(", key=");
        sbA0v.append(str6);
        sbA0v.append(", catalogId=");
        sbA0v.append(str7);
        return 4HX.A0l(", checkoutEligibilityType=", str8, sbA0v);
    }
}
