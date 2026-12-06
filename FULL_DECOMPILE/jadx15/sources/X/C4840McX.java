package X;

/* JADX INFO: renamed from: X.McX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4840McX {
    public final NR9 A00;
    public final C4840McX A01;
    public final MCF A02;
    public final MGL A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final 02y A0E;
    public final boolean A0F;

    public C4840McX(NR9 nr9, C4840McX c4840McX, MCF mcf, MGL mgl, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, 02y r16, boolean z) {
        csz.A0n(str);
        csz.A0o(str2);
        csz.A0j(mgl);
        this.A04 = str;
        this.A0C = str2;
        this.A06 = str3;
        this.A0A = str4;
        this.A09 = str5;
        this.A02 = mcf;
        this.A03 = mgl;
        this.A0E = r16;
        this.A01 = c4840McX;
        this.A0F = z;
        this.A08 = str6;
        this.A07 = str7;
        this.A05 = str8;
        this.A0B = str9;
        this.A0D = str10;
        this.A00 = nr9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4840McX) {
                C4840McX c4840McX = (C4840McX) obj;
                if (!this.A04.equals(c4840McX.A04) || !this.A0C.equals(c4840McX.A0C) || !this.A06.equals(c4840McX.A06) || !csz.areEqual(this.A0A, c4840McX.A0A) || !csz.areEqual(this.A09, c4840McX.A09) || this.A02 != c4840McX.A02 || this.A03 != c4840McX.A03 || !this.A0E.equals(c4840McX.A0E) || !csz.areEqual(this.A01, c4840McX.A01) || this.A0F != c4840McX.A0F || !csz.areEqual(this.A08, c4840McX.A08) || !csz.areEqual(this.A07, c4840McX.A07) || !csz.areEqual(this.A05, c4840McX.A05) || !csz.areEqual(this.A0B, c4840McX.A0B) || !csz.areEqual(this.A0D, c4840McX.A0D) || !csz.areEqual(this.A00, c4840McX.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((2n6.A03(this.A0F, (002.A05(this.A0E, 002.A05(this.A03, 002.A05(this.A02, (((002.A06(this.A06, 002.A06(this.A0C, 18k.A0A(this.A04))) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A09)) * 31))) + 002.A04(this.A01)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A0B)) * 31) + 18o.A03(this.A0D)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A04;
        String str2 = this.A0C;
        String str3 = this.A06;
        String str4 = this.A0A;
        String str5 = this.A09;
        MCF mcf = this.A02;
        MGL mgl = this.A03;
        02y r11 = this.A0E;
        C4840McX c4840McX = this.A01;
        boolean z = this.A0F;
        String str6 = this.A08;
        String str7 = this.A07;
        String str8 = this.A05;
        String str9 = this.A0B;
        String str10 = this.A0D;
        NR9 nr9 = this.A00;
        StringBuilder sbA0w = 001.A0w("ImagineCanvasGeneratedMedia(id=", str);
        AbstractC1604L6x.A13(", uri=", str2, str3, sbA0w);
        AbstractC1604L6x.A17(", responseId=", str4, str5, sbA0w);
        AbstractC1604L6x.A11(mcf, mgl, ", mediaType=", sbA0w);
        sbA0w.append(", mediaResolution=");
        sbA0w.append(r11);
        sbA0w.append(", unanimatedResult=");
        sbA0w.append(c4840McX);
        sbA0w.append(", isExistingMedia=");
        sbA0w.append(z);
        AbstractC1604L6x.A16(", promptSubmissionEventId=", str6, str7, sbA0w);
        sbA0w.append(", imageRemoteUrl=");
        sbA0w.append(str8);
        AbstractC1604L6x.A1T(sbA0w, str9);
        sbA0w.append(", userInteractionInfoId=");
        sbA0w.append(str10);
        return 18n.A0U(nr9, ", userUploadedImageData=", sbA0w);
    }
}
