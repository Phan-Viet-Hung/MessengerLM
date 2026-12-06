package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ6 {
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ6) {
                MQ6 mq6 = (MQ6) obj;
                if (!csz.areEqual(this.A08, mq6.A08) || !csz.areEqual(this.A07, mq6.A07) || !csz.areEqual(this.A04, mq6.A04) || !csz.areEqual(this.A05, mq6.A05) || !csz.areEqual(this.A01, mq6.A01) || !csz.areEqual(this.A03, mq6.A03) || !csz.areEqual(this.A02, mq6.A02) || !csz.areEqual(this.A06, mq6.A06) || !csz.areEqual(this.A09, mq6.A09) || !csz.areEqual(this.A00, mq6.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((18o.A03(this.A08) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A04)) * 31) + 18o.A03(this.A05)) * 31) + 18o.A03(this.A01)) * 31) + 18o.A03(this.A03)) * 31) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A09)) * 31) + 18l.A04(this.A00);
    }

    public String toString() {
        String str = this.A08;
        String str2 = this.A07;
        String str3 = this.A04;
        String str4 = this.A05;
        String str5 = this.A01;
        String str6 = this.A03;
        String str7 = this.A02;
        String str8 = this.A06;
        String str9 = this.A09;
        Integer num = this.A00;
        StringBuilder sbA0w = 001.A0w("SupportingContentData(text=", str);
        sbA0w.append(", source=");
        sbA0w.append(str2);
        sbA0w.append(", mediaUrl=");
        sbA0w.append(str3);
        sbA0w.append(", permalinkUrl=");
        sbA0w.append(str4);
        sbA0w.append(", fbid=");
        sbA0w.append(str5);
        sbA0w.append(", mediaType=");
        sbA0w.append(str6);
        sbA0w.append(", mediaThumbnailUrl=");
        sbA0w.append(str7);
        sbA0w.append(7Bq.A00(42));
        sbA0w.append(str8);
        sbA0w.append(", username=");
        sbA0w.append(str9);
        return 18n.A0U(num, ", reactionCount=", sbA0w);
    }
}
