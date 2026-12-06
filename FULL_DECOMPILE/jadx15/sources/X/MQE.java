package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQE {
    public int A00;
    public int A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQE) {
                MQE mqe = (MQE) obj;
                if (!csz.areEqual(this.A0B, mqe.A0B) || !csz.areEqual(this.A02, mqe.A02) || !csz.areEqual(this.A06, mqe.A06) || !csz.areEqual(this.A04, mqe.A04) || !csz.areEqual(this.A07, mqe.A07) || this.A01 != mqe.A01 || this.A00 != mqe.A00 || this.A0D != mqe.A0D || !csz.areEqual(this.A05, mqe.A05) || !csz.areEqual(this.A0A, mqe.A0A) || !csz.areEqual(this.A08, mqe.A08) || !csz.areEqual(this.A09, mqe.A09) || !csz.areEqual(this.A0C, mqe.A0C) || !csz.areEqual(this.A03, mqe.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((2n6.A03(this.A0D, ((((((((((((18o.A03(this.A0B) * 31) + 002.A04(this.A02)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A07)) * 31) + this.A01) * 31) + this.A00) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A0A)) * 31) + 18o.A03(this.A08)) * 31) + 18o.A03(this.A09)) * 31) + 18o.A03(this.A0C)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        String str = this.A0B;
        Long l = this.A02;
        String str2 = this.A06;
        String str3 = this.A04;
        String str4 = this.A07;
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A0D;
        String str5 = this.A05;
        String str6 = this.A0A;
        String str7 = this.A08;
        String str8 = this.A09;
        String str9 = this.A0C;
        String str10 = this.A03;
        StringBuilder sbA0w = 001.A0w("SocialEntityPost(text=", str);
        sbA0w.append(", createdAt=");
        sbA0w.append(l);
        AbstractC1604L6x.A14(", postId=", str2, str3, sbA0w);
        sbA0w.append(", postUrl=");
        sbA0w.append(str4);
        sbA0w.append(", likeCount=");
        sbA0w.append(i);
        sbA0w.append(", commentCount=");
        sbA0w.append(i2);
        sbA0w.append(", isCarousel=");
        sbA0w.append(z);
        sbA0w.append(Yor.A00(5));
        sbA0w.append(str5);
        sbA0w.append(", sourceType=");
        sbA0w.append(str6);
        sbA0w.append(", postingEntityName=");
        sbA0w.append(str7);
        sbA0w.append(", postingEntityProfileImageUrl=");
        sbA0w.append(str8);
        sbA0w.append(", thumbnailUrl=");
        sbA0w.append(str9);
        return 4HX.A0l(", contentType=", str10, sbA0w);
    }
}
