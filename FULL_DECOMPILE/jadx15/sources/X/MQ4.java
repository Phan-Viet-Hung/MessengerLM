package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ4 {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ4) {
                MQ4 mq4 = (MQ4) obj;
                if (!csz.areEqual(this.A07, mq4.A07) || !csz.areEqual(this.A09, mq4.A09) || !csz.areEqual(this.A08, mq4.A08) || !csz.areEqual(this.A04, mq4.A04) || !csz.areEqual(this.A03, mq4.A03) || !csz.areEqual(this.A06, mq4.A06) || !csz.areEqual(this.A05, mq4.A05) || !csz.areEqual(this.A01, mq4.A01) || !csz.areEqual(this.A02, mq4.A02) || !csz.areEqual(this.A00, mq4.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((002.A06(this.A08, 002.A06(this.A09, 18k.A0A(this.A07))) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A02)) * 31) + 4HW.A07(this.A00);
    }

    public String toString() {
        String str = this.A07;
        String str2 = this.A09;
        String str3 = this.A08;
        String str4 = this.A04;
        String str5 = this.A03;
        String str6 = this.A06;
        String str7 = this.A05;
        String str8 = this.A01;
        String str9 = this.A02;
        String str10 = this.A00;
        StringBuilder sbA0v = 001.A0v("FusedComparisonColumn(productId=");
        AbstractC1604L6x.A1D(str, str2, sbA0v);
        sbA0v.append(", productUrl=");
        sbA0v.append(str3);
        AbstractC1604L6x.A14(", merchant=", str4, str5, sbA0v);
        sbA0v.append(", price=");
        sbA0v.append(str6);
        sbA0v.append(", originalPrice=");
        sbA0v.append(str7);
        sbA0v.append(", ctaLabel=");
        sbA0v.append(str8);
        sbA0v.append(", ctaUrl=");
        sbA0v.append(str9);
        return 4HX.A0l(", adTrackingCode=", str10, sbA0v);
    }
}
