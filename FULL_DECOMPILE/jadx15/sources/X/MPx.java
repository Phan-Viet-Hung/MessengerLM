package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MPx {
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
            if (obj instanceof MPx) {
                MPx mPx = (MPx) obj;
                if (!csz.areEqual(this.A00, mPx.A00) || !csz.areEqual(this.A04, mPx.A04) || this.A07 != mPx.A07 || !csz.areEqual(this.A06, mPx.A06) || !csz.areEqual(this.A05, mPx.A05) || !csz.areEqual(this.A01, mPx.A01) || !csz.areEqual(this.A03, mPx.A03) || !csz.areEqual(this.A02, mPx.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((2n6.A03(this.A07, 002.A06(this.A04, 18k.A0A(this.A00))) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A02);
    }

    public String toString() {
        String str = this.A00;
        String str2 = this.A04;
        boolean z = this.A07;
        String str3 = this.A06;
        String str4 = this.A05;
        String str5 = this.A01;
        String str6 = this.A03;
        String str7 = this.A02;
        StringBuilder sbA0w = 001.A0w("CanvasBottomsheetItemUiState(displayPrompt=", str);
        AbstractC1604L6x.A1N(sbA0w, str2);
        sbA0w.append(", isSelected=");
        sbA0w.append(z);
        sbA0w.append(", promptId=");
        sbA0w.append(str3);
        AbstractC1604L6x.A14(", promptFbt=", str4, str5, sbA0w);
        sbA0w.append(", mediaType=");
        sbA0w.append(str6);
        return 4HX.A0l(", imagineType=", str7, sbA0w);
    }
}
