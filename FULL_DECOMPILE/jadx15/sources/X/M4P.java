package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M4P extends MYH {
    public int A00;
    public gcE A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M4P) {
                M4P m4p = (M4P) obj;
                if (!csz.areEqual(this.A05, m4p.A05) || !csz.areEqual(this.A06, m4p.A06) || !csz.areEqual(this.A04, m4p.A04) || this.A00 != m4p.A00 || this.A0E != m4p.A0E || !csz.areEqual(this.A07, m4p.A07) || !csz.areEqual(this.A0B, m4p.A0B) || this.A0D != m4p.A0D || !csz.areEqual(this.A08, m4p.A08) || this.A01 != m4p.A01 || !csz.areEqual(this.A02, m4p.A02) || !csz.areEqual(this.A03, m4p.A03) || this.A0C != m4p.A0C || !csz.areEqual(this.A09, m4p.A09) || this.A0G != m4p.A0G || this.A0F != m4p.A0F || !csz.areEqual(this.A0A, m4p.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A0F, 2n6.A03(this.A0G, (2n6.A03(this.A0C, 002.A06(this.A03, (((002.A06(this.A08, 2n6.A03(this.A0D, (((2n6.A03(this.A0E, (002.A06(this.A04, (18k.A0A(this.A05) + 18o.A03(this.A06)) * 31) + this.A00) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A0B)) * 31)) + 002.A04(this.A01)) * 31) + 002.A04(this.A02)) * 31)) + 18o.A03(this.A09)) * 31)) + 4HW.A07(this.A0A);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A06;
        String str3 = this.A04;
        int i = this.A00;
        boolean z = this.A0E;
        String str4 = this.A07;
        String str5 = this.A0B;
        boolean z2 = this.A0D;
        String str6 = this.A08;
        gcE gce = this.A01;
        Integer num = this.A02;
        String str7 = this.A03;
        boolean z3 = this.A0C;
        String str8 = this.A09;
        boolean z4 = this.A0G;
        boolean z5 = this.A0F;
        String str9 = this.A0A;
        StringBuilder sbA0w = 001.A0w("AiHomePersonaItem(personaId=", str);
        sbA0w.append(", personaVersionId=");
        AbstractC1604L6x.A1C(str2, str3, sbA0w);
        sbA0w.append(", socialMessagesCount=");
        sbA0w.append(i);
        sbA0w.append(", isParody=");
        sbA0w.append(z);
        sbA0w.append(", profileImageUrl=");
        sbA0w.append(str4);
        sbA0w.append(", yourAiStatus=");
        sbA0w.append(str5);
        sbA0w.append(", isInFirstColumn=");
        sbA0w.append(z2);
        AbstractC1604L6x.A1R(sbA0w, str6);
        sbA0w.append(", sectionTitle=");
        sbA0w.append(gce);
        sbA0w.append(", indexInSection=");
        sbA0w.append(num);
        sbA0w.append(", creatorName=");
        sbA0w.append(str7);
        sbA0w.append(", isEmbodimentEnabled=");
        sbA0w.append(z3);
        AbstractC1604L6x.A1G(", tagline=", str8, sbA0w, z4);
        sbA0w.append(", isPosingAsProfessional=");
        sbA0w.append(z5);
        return 4HX.A0l(", videoIntroSourceImageUri=", str9, sbA0w);
    }
}
