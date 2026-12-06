package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4O extends MYH {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public Yod A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4O) {
                M4O m4o = (M4O) obj;
                if (!csz.areEqual(this.A05, m4o.A05) || !csz.areEqual(this.A07, m4o.A07) || !csz.areEqual(this.A01, m4o.A01) || !csz.areEqual(this.A04, m4o.A04) || this.A00 != m4o.A00 || this.A0D != m4o.A0D || !csz.areEqual(this.A06, m4o.A06) || !csz.areEqual(this.A0A, m4o.A0A) || !csz.areEqual(this.A08, m4o.A08) || !csz.areEqual(this.A02, m4o.A02) || !csz.areEqual(this.A03, m4o.A03) || this.A0C != m4o.A0C || !csz.areEqual(this.A09, m4o.A09) || this.A0F != m4o.A0F || !csz.areEqual(this.A0B, m4o.A0B) || this.A0E != m4o.A0E) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A0E, (2n6.A03(this.A0F, (2n6.A03(this.A0C, (002.A06(this.A02, 002.A06(this.A08, (((2n6.A03(this.A0D, (002.A06(this.A04, (002.A06(this.A07, 18k.A0A(this.A05)) + 18o.A03(this.A01)) * 31) + this.A00) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A0A)) * 31)) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A09)) * 31) + 18l.A04(this.A0B)) * 31);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A07;
        String str3 = this.A01;
        String str4 = this.A04;
        int i = this.A00;
        boolean z = this.A0D;
        String str5 = this.A06;
        String str6 = this.A0A;
        String str7 = this.A08;
        String str8 = this.A02;
        String str9 = this.A03;
        boolean z2 = this.A0C;
        String str10 = this.A09;
        boolean z3 = this.A0F;
        Yod yod = this.A0B;
        boolean z4 = this.A0E;
        StringBuilder sbA0w = 001.A0w("AiHomePersonaHeroItem(personaId=", str);
        sbA0w.append(", publishedVersionId=");
        sbA0w.append(str2);
        sbA0w.append(", botId=");
        AbstractC1604L6x.A1C(str3, str4, sbA0w);
        sbA0w.append(", socialMessagesCount=");
        sbA0w.append(i);
        sbA0w.append(", isParody=");
        sbA0w.append(z);
        sbA0w.append(", profileImageUrl=");
        sbA0w.append(str5);
        sbA0w.append(", yourAiStatus=");
        sbA0w.append(str6);
        AbstractC1604L6x.A1R(sbA0w, str7);
        sbA0w.append(", creatorName=");
        sbA0w.append(str8);
        sbA0w.append(", creatorProfileUrl=");
        sbA0w.append(str9);
        sbA0w.append(", isEmbodimentEnabled=");
        sbA0w.append(z2);
        AbstractC1604L6x.A1G(", tagline=", str10, sbA0w, z3);
        sbA0w.append(", textGradientList=");
        sbA0w.append(yod);
        return 7Bt.A0w(", isPosingAsProfessional=", sbA0w, z4);
    }
}
