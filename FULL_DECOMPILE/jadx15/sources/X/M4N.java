package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4N extends MYH {
    public gcE A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4N) {
                M4N m4n = (M4N) obj;
                if (!csz.areEqual(this.A04, m4n.A04) || !csz.areEqual(this.A03, m4n.A03) || this.A06 != m4n.A06 || !csz.areEqual(this.A02, m4n.A02) || !csz.areEqual(this.A05, m4n.A05) || this.A00 != m4n.A00 || !csz.areEqual(this.A01, m4n.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A05, (2n6.A03(this.A06, 002.A06(this.A03, 18k.A0A(this.A04))) + 18o.A03(this.A02)) * 31) + 002.A04(this.A00)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A03;
        boolean z = this.A06;
        String str3 = this.A02;
        String str4 = this.A05;
        gcE gce = this.A00;
        Integer num = this.A01;
        StringBuilder sbA0v = 001.A0v("AiHomeSceneItem(sceneId=");
        AbstractC1604L6x.A1C(str, str2, sbA0v);
        sbA0v.append(", isInFirstColumn=");
        sbA0v.append(z);
        AbstractC1604L6x.A1O(sbA0v, str3);
        AbstractC1604L6x.A1R(sbA0v, str4);
        sbA0v.append(", sectionTitle=");
        sbA0v.append(gce);
        return 18n.A0U(num, ", indexInSection=", sbA0v);
    }
}
