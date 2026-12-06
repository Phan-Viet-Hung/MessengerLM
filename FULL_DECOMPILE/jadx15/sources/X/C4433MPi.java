package X;

/* JADX INFO: renamed from: X.MPi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4433MPi {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4433MPi) {
                C4433MPi c4433MPi = (C4433MPi) obj;
                if (!csz.areEqual(this.A01, c4433MPi.A01) || !csz.areEqual(this.A04, c4433MPi.A04) || !csz.areEqual(this.A03, c4433MPi.A03) || !csz.areEqual(this.A02, c4433MPi.A02) || !csz.areEqual(this.A05, c4433MPi.A05) || this.A00 != c4433MPi.A00) {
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
        StringBuilder sbA0w = 001.A0w("EncryptedMedia(directPath=", str);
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
