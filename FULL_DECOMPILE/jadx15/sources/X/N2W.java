package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2W implements NRK {
    public int A00;
    public MGL A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2W) {
                N2W n2w = (N2W) obj;
                if (this.A01 != n2w.A01 || this.A00 != n2w.A00 || !csz.areEqual(this.A03, n2w.A03) || !csz.areEqual(this.A04, n2w.A04) || !csz.areEqual(this.A02, n2w.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((18k.A07(this.A01) + this.A00) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A04)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        MGL mgl = this.A01;
        int i = this.A00;
        String str = this.A03;
        String str2 = this.A04;
        String str3 = this.A02;
        StringBuilder sbA0t = 001.A0t(mgl, "TopicalGeneratedVisible(imagineType=");
        AbstractC1603L6w.A1U(sbA0t, i);
        AbstractC1604L6x.A17(", promptSubmissionEventId=", str, str2, sbA0t);
        return 4HX.A0l(", promptId=", str3, sbA0t);
    }
}
