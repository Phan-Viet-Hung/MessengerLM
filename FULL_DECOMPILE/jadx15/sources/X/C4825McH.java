package X;

/* JADX INFO: renamed from: X.McH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4825McH {
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public C4825McH(String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7) {
        this.A06 = str;
        this.A07 = str2;
        this.A05 = str3;
        this.A03 = str4;
        this.A02 = str5;
        this.A00 = num;
        this.A04 = str6;
        this.A01 = str7;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4825McH) {
                C4825McH c4825McH = (C4825McH) obj;
                if (!this.A06.equals(c4825McH.A06) || !this.A07.equals(c4825McH.A07) || !csz.areEqual(this.A05, c4825McH.A05) || !csz.areEqual(this.A03, c4825McH.A03) || !csz.areEqual(this.A02, c4825McH.A02) || this.A00 != c4825McH.A00 || !csz.areEqual(this.A04, c4825McH.A04) || !csz.areEqual(this.A01, c4825McH.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = (((((002.A06(this.A07, 18k.A0A(this.A06)) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A02)) * 31;
        Integer num = this.A00;
        return ((((iA06 + (num == null ? 0 : 4HX.A06(num, AbstractC4551MUc.A00(num)))) * 31) + 18o.A03(this.A04)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        String str = this.A06;
        String str2 = this.A07;
        String str3 = this.A05;
        String str4 = this.A03;
        String str5 = this.A02;
        Integer num = this.A00;
        String str6 = this.A04;
        String str7 = this.A01;
        StringBuilder sbA0w = 001.A0w("SourceAttributionLinkUIModel(title=", str);
        sbA0w.append(", uri=");
        sbA0w.append(str2);
        AbstractC1604L6x.A1Q(sbA0w, str3);
        sbA0w.append(", favIconUrl=");
        sbA0w.append(str4);
        sbA0w.append(", dateText=");
        sbA0w.append(str5);
        sbA0w.append(", sourceType=");
        sbA0w.append(num != null ? AbstractC4551MUc.A00(num) : "null");
        sbA0w.append(", sourceEntityId=");
        sbA0w.append(str6);
        return 4HX.A0l(", authorProfilePictureUrl=", str7, sbA0w);
    }
}
