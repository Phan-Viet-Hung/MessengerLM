package X;

/* JADX INFO: renamed from: X.M7f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3982M7f extends AbstractC4347MLs {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3982M7f) {
                C3982M7f c3982M7f = (C3982M7f) obj;
                if (!csz.areEqual(this.A01, c3982M7f.A01) || !csz.areEqual(this.A02, c3982M7f.A02) || !csz.areEqual(this.A00, c3982M7f.A00) || !csz.areEqual(this.A03, c3982M7f.A03) || !csz.areEqual(this.A05, c3982M7f.A05) || !csz.areEqual(this.A04, c3982M7f.A04) || this.A07 != c3982M7f.A07 || !csz.areEqual(this.A06, c3982M7f.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A06, 2n6.A03(this.A07, 002.A06(this.A04, 002.A06(this.A05, 002.A06(this.A03, (002.A06(this.A02, 18k.A0A(this.A01)) + 18o.A03(this.A00)) * 31)))));
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A02;
        String str3 = this.A00;
        String str4 = this.A03;
        String str5 = this.A05;
        String str6 = this.A04;
        boolean z = this.A07;
        String str7 = this.A06;
        StringBuilder sbA0w = 001.A0w("SocialEntity(entityId=", str);
        sbA0w.append(", entityName=");
        sbA0w.append(str2);
        sbA0w.append(", entityFullName=");
        sbA0w.append(str3);
        sbA0w.append(", entityPictureUrl=");
        sbA0w.append(str4);
        sbA0w.append(", entityUrl=");
        sbA0w.append(str5);
        AbstractC1604L6x.A1G(", entityType=", str6, sbA0w, z);
        return 4HX.A0l(", key=", str7, sbA0w);
    }
}
