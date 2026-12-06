package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1O implements NRC {
    public String A00 = null;
    public String A01 = null;
    public String A02 = null;
    public String A05 = null;
    public String A03 = null;
    public String A04 = null;

    public N1O() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N1O) {
                N1O n1o = (N1O) obj;
                if (!csz.areEqual(this.A00, n1o.A00) || !csz.areEqual(this.A01, n1o.A01) || !csz.areEqual(this.A02, n1o.A02) || !csz.areEqual(this.A05, n1o.A05) || !csz.areEqual(this.A03, n1o.A03) || !csz.areEqual(this.A04, n1o.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((18o.A03(this.A00) * 31) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A04);
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A01;
        String str3 = this.A02;
        String str4 = this.A05;
        String str5 = this.A03;
        String str6 = this.A04;
        StringBuilder sbA0w = 001.A0w("MetaAIImagineUIState(imageUri=", str);
        AbstractC1604L6x.A13(", mediaType=", str2, str3, sbA0w);
        AbstractC1604L6x.A17(", temporaryHandle=", str4, str5, sbA0w);
        return 4HX.A0l(", responseId=", str6, sbA0w);
    }
}
