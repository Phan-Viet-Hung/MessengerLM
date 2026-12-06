package X;

/* JADX INFO: renamed from: X.MPj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4434MPj {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4434MPj) {
                C4434MPj c4434MPj = (C4434MPj) obj;
                if (!this.A01.equals(c4434MPj.A01) || !this.A04.equals(c4434MPj.A04) || !this.A03.equals(c4434MPj.A03) || !this.A02.equals(c4434MPj.A02) || !this.A05.equals(c4434MPj.A05) || this.A00 != c4434MPj.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Dhl.A02(this.A00, 002.A06(this.A05, 002.A06(this.A02, 002.A06(this.A03, 002.A06(this.A04, 18k.A0A(this.A01))))));
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A04;
        String str3 = this.A03;
        String str4 = this.A02;
        String str5 = this.A05;
        long j = this.A00;
        StringBuilder sbA0w = 001.A0w("GenAiEncryptedMediaContent(directPath=", str);
        sbA0w.append(", mediaKey=");
        sbA0w.append(str2);
        sbA0w.append(", fileSha256=");
        sbA0w.append(str3);
        AbstractC1604L6x.A15(", fileEncSha256=", str4, str5, sbA0w);
        sbA0w.append(", fileLength=");
        sbA0w.append(j);
        return 002.A0P(sbA0w);
    }
}
