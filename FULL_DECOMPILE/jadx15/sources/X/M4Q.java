package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4Q extends MYH {
    public final int A00;
    public final gcE A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M4Q(gcE gce, String str, String str2, int i) {
        super(str, str, true);
        csz.A0f(str2);
        this.A03 = str;
        this.A01 = gce;
        this.A02 = str2;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4Q) {
                M4Q m4q = (M4Q) obj;
                if (!this.A03.equals(m4q.A03) || this.A01 != m4q.A01 || !this.A02.equals(m4q.A02) || this.A00 != m4q.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A06(this.A02, (18k.A0A(this.A03) + 002.A04(this.A01)) * 31) + this.A00;
    }

    public String toString() {
        String str = this.A03;
        gcE gce = this.A01;
        String str2 = this.A02;
        int i = this.A00;
        StringBuilder sbA0w = 001.A0w("AiHomeSectionHeaderItem(sectionId=", str);
        sbA0w.append(", sectionTitle=");
        sbA0w.append(gce);
        sbA0w.append(", name=");
        sbA0w.append(str2);
        return AbstractC1604L6x.A0j(", itemsCount=", sbA0w, i);
    }
}
