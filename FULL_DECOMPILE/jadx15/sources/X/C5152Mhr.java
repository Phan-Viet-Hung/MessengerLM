package X;

/* JADX INFO: renamed from: X.Mhr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5152Mhr {
    public final float A00;
    public final float A01;
    public final long A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final MQ0 A07;

    public C5152Mhr(String str, String str2, String str3, String str4, MQ0 mq0, float f, float f2, long j) {
        this.A05 = str;
        this.A06 = str2;
        this.A04 = str3;
        this.A01 = f;
        this.A00 = f2;
        this.A02 = j;
        this.A07 = mq0;
        this.A03 = str4;
    }

    public static String A00(C5152Mhr c5152Mhr) {
        return H1F.A00(Long.valueOf(c5152Mhr.A02), c5152Mhr.A05, c5152Mhr.A06);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5152Mhr) {
                C5152Mhr c5152Mhr = (C5152Mhr) obj;
                if (!csz.areEqual(this.A05, c5152Mhr.A05) || !csz.areEqual(this.A06, c5152Mhr.A06) || !csz.areEqual(this.A04, c5152Mhr.A04) || Float.compare(this.A01, c5152Mhr.A01) != 0 || Float.compare(this.A00, c5152Mhr.A00) != 0 || this.A02 != c5152Mhr.A02 || !csz.areEqual(this.A07, c5152Mhr.A07) || !csz.areEqual(this.A03, c5152Mhr.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((Dhl.A03(this.A02, 18o.A01(18o.A01(((((18o.A03(this.A05) * 31) + 18o.A03(this.A06)) * 31) + 18o.A03(this.A04)) * 31, this.A01), this.A00)) + 002.A04(this.A07)) * 31) + 4HW.A07(this.A03);
    }

    public String toString() {
        String str = this.A05;
        String str2 = this.A06;
        String str3 = this.A04;
        float f = this.A01;
        float f2 = this.A00;
        long j = this.A02;
        MQ0 mq0 = this.A07;
        String str4 = this.A03;
        StringBuilder sbA0w = 001.A0w("UnifiedResponseMediaImage(uri=", str);
        AbstractC1604L6x.A15(", uriFallback=", str2, str3, sbA0w);
        sbA0w.append(", width=");
        sbA0w.append(f);
        sbA0w.append(", height=");
        sbA0w.append(f2);
        sbA0w.append(", expirationTimestampMs=");
        sbA0w.append(j);
        sbA0w.append(", encryptionData=");
        sbA0w.append(mq0);
        return 4HX.A0l(", mediaId=", str4, sbA0w);
    }
}
