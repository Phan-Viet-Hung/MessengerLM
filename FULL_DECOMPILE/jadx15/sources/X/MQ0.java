package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MQ0 {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MQ0) {
                MQ0 mq0 = (MQ0) obj;
                if (!csz.areEqual(this.A05, mq0.A05) || this.A01 != mq0.A01 || !csz.areEqual(this.A02, mq0.A02) || !csz.areEqual(this.A04, mq0.A04) || !csz.areEqual(this.A03, mq0.A03) || this.A00 != mq0.A00 || !csz.areEqual(this.A06, mq0.A06) || !csz.areEqual(this.A07, mq0.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A07, 002.A06(this.A06, (002.A06(this.A03, 002.A06(this.A04, 002.A06(this.A02, (18k.A0A(this.A05) + this.A01) * 31))) + this.A00) * 31));
    }

    public String toString() {
        String str = this.A05;
        int i = this.A01;
        String str2 = this.A02;
        String str3 = this.A04;
        String str4 = this.A03;
        int i2 = this.A00;
        String str5 = this.A06;
        List list = this.A07;
        StringBuilder sbA0w = 001.A0w("MediaEncryptionData(mediaKey=", str);
        sbA0w.append(", mediaKeyTimestamp=");
        sbA0w.append(i);
        sbA0w.append(", directPath=");
        sbA0w.append(str2);
        sbA0w.append(", fileSha256=");
        sbA0w.append(str3);
        sbA0w.append(", fileEncSha256=");
        sbA0w.append(str4);
        sbA0w.append(", fileLength=");
        sbA0w.append(i2);
        sbA0w.append(", scansSidecar=");
        sbA0w.append(str5);
        return 18n.A0U(list, ", scanLengths=", sbA0w);
    }
}
