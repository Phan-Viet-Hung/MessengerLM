package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2Z implements NRK {
    public final int A00;
    public final int A01;
    public final MCF A02;
    public final MGL A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;

    public N2Z(MCF mcf, MGL mgl, String str, String str2, String str3, String str4, String str5, int i, int i2, boolean z) {
        this.A04 = str;
        this.A05 = str2;
        this.A02 = mcf;
        this.A03 = mgl;
        this.A00 = i;
        this.A01 = i2;
        this.A09 = z;
        this.A06 = str3;
        this.A07 = str4;
        this.A08 = str5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2Z) {
                N2Z n2z = (N2Z) obj;
                if (!this.A04.equals(n2z.A04) || !this.A05.equals(n2z.A05) || this.A02 != n2z.A02 || this.A03 != n2z.A03 || this.A00 != n2z.A00 || this.A01 != n2z.A01 || this.A09 != n2z.A09 || !csz.areEqual(this.A06, n2z.A06) || !csz.areEqual(this.A07, n2z.A07) || !csz.areEqual(this.A08, n2z.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((2n6.A03(this.A09, (((002.A05(this.A03, 002.A05(this.A02, 002.A06(this.A05, 18k.A0A(this.A04)))) + this.A00) * 31) + this.A01) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A07)) * 31) + 4HW.A07(this.A08);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A05;
        MCF mcf = this.A02;
        MGL mgl = this.A03;
        int i = this.A00;
        int i2 = this.A01;
        boolean z = this.A09;
        String str3 = this.A06;
        String str4 = this.A07;
        String str5 = this.A08;
        StringBuilder sbA0w = 001.A0w("Download(imageId=", str);
        AbstractC1604L6x.A1O(sbA0w, str2);
        AbstractC1604L6x.A11(mcf, mgl, ", mediaType=", sbA0w);
        sbA0w.append(", imageIndex=");
        sbA0w.append(i);
        sbA0w.append(", maxIndex=");
        sbA0w.append(i2);
        sbA0w.append(", isEditScreen=");
        sbA0w.append(z);
        AbstractC1604L6x.A17(", promptId=", str3, str4, sbA0w);
        return 4HX.A0l(", responseId=", str5, sbA0w);
    }
}
