package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4H extends AbstractC4260MIj {
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4H) {
                M4H m4h = (M4H) obj;
                if (!csz.areEqual(this.A03, m4h.A03) || !csz.areEqual(this.A05, m4h.A05) || !csz.areEqual(this.A06, m4h.A06) || !csz.areEqual(this.A04, m4h.A04) || !csz.areEqual(this.A07, m4h.A07) || !csz.areEqual(this.A01, m4h.A01) || !csz.areEqual(this.A00, m4h.A00) || !csz.areEqual(this.A02, m4h.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((002.A06(this.A06, 002.A06(this.A05, 18k.A0A(this.A03))) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A01)) * 31) + 002.A04(this.A00)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        String str = this.A03;
        String str2 = this.A05;
        String str3 = this.A06;
        String str4 = this.A04;
        String str5 = this.A07;
        Integer num = this.A01;
        Integer num2 = this.A00;
        String str6 = this.A02;
        StringBuilder sbA0w = 001.A0w("Success(mediaUrl=", str);
        sbA0w.append(", requestId=");
        sbA0w.append(str2);
        AbstractC1604L6x.A1S(sbA0w, str3);
        sbA0w.append(", memeName=");
        sbA0w.append(str4);
        sbA0w.append(", templateId=");
        sbA0w.append(str5);
        sbA0w.append(", width=");
        sbA0w.append(num);
        sbA0w.append(", height=");
        sbA0w.append(num2);
        return 4HX.A0l(css.A00(12), str6, sbA0w);
    }
}
