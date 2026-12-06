package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6I implements InterfaceC7007Nbc {
    public final C4434MPj A00;
    public final C4434MPj A01;
    public final Integer A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final boolean A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final List A0G = QJa.A00;
    public final boolean A0H;

    public N6I(C4434MPj c4434MPj, C4434MPj c4434MPj2, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z, boolean z2) {
        this.A0A = str;
        this.A05 = str2;
        this.A04 = str3;
        this.A02 = num;
        this.A03 = num2;
        this.A06 = str4;
        this.A0B = z;
        this.A0C = str5;
        this.A09 = str6;
        this.A08 = str7;
        this.A0E = str8;
        this.A0D = str9;
        this.A0F = str10;
        this.A0H = z2;
        this.A07 = str11;
        this.A00 = c4434MPj;
        this.A01 = c4434MPj2;
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "genai_file";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean Duv() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean DzX() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E4f() {
        return false;
    }

    @Override // X.InterfaceC6732NTa
    public /* synthetic */ boolean E65() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N6I) {
                N6I n6i = (N6I) obj;
                if (!this.A0A.equals(n6i.A0A) || !this.A05.equals(n6i.A05) || !csz.areEqual(this.A04, n6i.A04) || !csz.areEqual(this.A02, n6i.A02) || !csz.areEqual(this.A03, n6i.A03) || !csz.areEqual(this.A06, n6i.A06) || this.A0B != n6i.A0B || !csz.areEqual(this.A0C, n6i.A0C) || !csz.areEqual(this.A09, n6i.A09) || !csz.areEqual(this.A08, n6i.A08) || !csz.areEqual(this.A0E, n6i.A0E) || !csz.areEqual(this.A0D, n6i.A0D) || !csz.areEqual(this.A0F, n6i.A0F) || this.A0H != n6i.A0H || !csz.areEqual(this.A07, n6i.A07) || !csz.areEqual(this.A00, n6i.A00) || !csz.areEqual(this.A01, n6i.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((2n6.A03(this.A0H, (((((((((((2n6.A03(this.A0B, (((((((002.A06(this.A05, 18k.A0A(this.A0A)) + 18o.A03(this.A04)) * 31) + 002.A04(this.A02)) * 31) + 002.A04(this.A03)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A0C)) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A0E)) * 31) + 18o.A03(this.A0D)) * 31) + 18o.A03(this.A0F)) * 31) + 18o.A03(this.A07)) * 31) + 002.A04(this.A00)) * 31) + 18l.A04(this.A01);
    }

    public String toString() {
        String str = this.A0A;
        String str2 = this.A05;
        String str3 = this.A04;
        Integer num = this.A02;
        Integer num2 = this.A03;
        String str4 = this.A06;
        boolean z = this.A0B;
        String str5 = this.A0C;
        String str6 = this.A09;
        String str7 = this.A08;
        String str8 = this.A0E;
        String str9 = this.A0D;
        String str10 = this.A0F;
        boolean z2 = this.A0H;
        String str11 = this.A07;
        C4434MPj c4434MPj = this.A00;
        C4434MPj c4434MPj2 = this.A01;
        StringBuilder sbA0w = 001.A0w("GenAiFileSectionContent(title=", str);
        sbA0w.append(", fileUrl=");
        sbA0w.append(str2);
        sbA0w.append(", fileExtension=");
        sbA0w.append(str3);
        sbA0w.append(", fileLengthBytes=");
        sbA0w.append(num);
        sbA0w.append(", pageCount=");
        sbA0w.append(num2);
        sbA0w.append(", previewImageUrl=");
        sbA0w.append(str4);
        sbA0w.append(", isSpaceCard=");
        sbA0w.append(z);
        sbA0w.append(", spaceArtifactRef=");
        sbA0w.append(str5);
        sbA0w.append(", spaceSource=");
        sbA0w.append(str6);
        sbA0w.append(", spaceSlug=");
        sbA0w.append(str7);
        sbA0w.append(", spaceSourceUrl=");
        sbA0w.append(str8);
        sbA0w.append(", spaceShareUrl=");
        sbA0w.append(str9);
        sbA0w.append(", spaceStatus=");
        sbA0w.append(str10);
        sbA0w.append(", spaceCanOpen=");
        sbA0w.append(z2);
        sbA0w.append(", spaceIconUrl=");
        sbA0w.append(str11);
        sbA0w.append(", spaceIconMedia=");
        sbA0w.append(c4434MPj);
        return 18n.A0U(c4434MPj2, ", spacePreviewMedia=", sbA0w);
    }
}
