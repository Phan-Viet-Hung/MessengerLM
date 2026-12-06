package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N6B implements InterfaceC7007Nbc {
    public final C4853Mck A00;
    public final boolean A01;
    public final boolean A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;

    public N6B(C4853Mck c4853Mck, Integer num, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.A00 = c4853Mck;
        this.A06 = str;
        this.A07 = str2;
        this.A04 = str3;
        this.A08 = str4;
        this.A09 = z;
        this.A03 = num;
        this.A05 = str5;
        this.A01 = ANR.A1Y(c4853Mck.A00());
        this.A02 = QJX.A19(c4853Mck.A00) && !ANR.A1Y(c4853Mck.A00());
    }

    @Override // X.InterfaceC6732NTa
    public String BMd() {
        return "markdown";
    }

    @Override // X.InterfaceC6732NTa
    public boolean BqX() {
        return this.A01;
    }

    @Override // X.InterfaceC6732NTa
    public boolean Duv() {
        return this.A02;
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
    public boolean E65() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N6B) {
                N6B n6b = (N6B) obj;
                if (!this.A00.equals(n6b.A00) || !csz.areEqual(this.A06, n6b.A06) || !csz.areEqual(this.A07, n6b.A07) || !csz.areEqual(this.A04, n6b.A04) || !csz.areEqual(this.A08, n6b.A08) || this.A09 != n6b.A09 || !csz.areEqual(this.A03, n6b.A03) || !csz.areEqual(this.A05, n6b.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((2n6.A03(this.A09, (((((((18k.A07(this.A00) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A08)) * 31) + 002.A04(this.A03)) * 31) + 4HW.A07(this.A05);
    }

    public String toString() {
        C4853Mck c4853Mck = this.A00;
        String str = this.A06;
        String str2 = this.A07;
        String str3 = this.A04;
        String str4 = this.A08;
        boolean z = this.A09;
        Integer num = this.A03;
        String str5 = this.A05;
        StringBuilder sbA0t = 001.A0t(c4853Mck, "GenAiMarkdownSectionContent(richTextParams=");
        sbA0t.append(", artifactUrl=");
        sbA0t.append(str);
        sbA0t.append(", artifactUuid=");
        sbA0t.append(str2);
        sbA0t.append(", artifactThumbnailUrl=");
        sbA0t.append(str3);
        sbA0t.append(", artifactXmaThumbnailUrl=");
        sbA0t.append(str4);
        sbA0t.append(", isStatefulArtifact=");
        sbA0t.append(z);
        sbA0t.append(", artifactBlobVersion=");
        sbA0t.append(num);
        return 4HX.A0l(", artifactTitle=", str5, sbA0t);
    }
}
