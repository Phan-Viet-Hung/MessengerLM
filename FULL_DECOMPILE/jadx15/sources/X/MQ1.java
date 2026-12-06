package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ1 {
    public float A00;
    public float A01;
    public long A02;
    public Integer A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ1) {
                MQ1 mq1 = (MQ1) obj;
                if (!csz.areEqual(this.A06, mq1.A06) || !csz.areEqual(this.A07, mq1.A07) || !csz.areEqual(this.A05, mq1.A05) || Float.compare(this.A01, mq1.A01) != 0 || Float.compare(this.A00, mq1.A00) != 0 || this.A02 != mq1.A02 || !csz.A11() || !csz.areEqual(this.A04, mq1.A04) || !csz.areEqual(this.A03, mq1.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((Dhl.A03(this.A02, 18o.A01(18o.A01(((((18o.A03(this.A06) * 31) + 18o.A03(this.A07)) * 31) + 18o.A03(this.A05)) * 31, this.A01), this.A00)) * 31) + 18o.A03(this.A04)) * 31) + 18l.A04(this.A03);
    }

    public String toString() {
        String str = this.A06;
        String str2 = this.A07;
        String str3 = this.A05;
        float f = this.A01;
        float f2 = this.A00;
        long j = this.A02;
        String str4 = this.A04;
        Integer num = this.A03;
        StringBuilder sbA0w = 001.A0w("UnifiedResponseMediaVideo(uri=", str);
        AbstractC1604L6x.A15(", uriFallback=", str2, str3, sbA0w);
        sbA0w.append(", width=");
        sbA0w.append(f);
        sbA0w.append(", height=");
        sbA0w.append(f2);
        sbA0w.append(", expirationTimestampMs=");
        sbA0w.append(j);
        sbA0w.append(", encryptionData=");
        sbA0w.append((Object) null);
        sbA0w.append(", mediaId=");
        sbA0w.append(str4);
        return 18n.A0U(num, ANQ.A00(28), sbA0w);
    }
}
