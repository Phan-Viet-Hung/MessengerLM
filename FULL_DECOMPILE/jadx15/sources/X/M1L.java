package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M1L extends MIS {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public M1L(String str, String str2, String str3, String str4, String str5, String str6) {
        csz.A0g(str4);
        csz.A0h(str5);
        csz.A0i(str6);
        this.A04 = str;
        this.A03 = str2;
        this.A05 = str3;
        this.A01 = str4;
        this.A02 = str5;
        this.A00 = str6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M1L) {
                M1L m1l = (M1L) obj;
                if (!csz.areEqual(this.A04, m1l.A04) || !csz.areEqual(this.A03, m1l.A03) || !csz.areEqual(this.A05, m1l.A05) || !csz.areEqual(this.A01, m1l.A01) || !csz.areEqual(this.A02, m1l.A02) || !csz.areEqual(this.A00, m1l.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A00, 002.A06(this.A02, 002.A06(this.A01, (002.A06(this.A03, 18k.A0A(this.A04)) + 18o.A03(this.A05)) * 31)));
    }
}
