package X;

/* JADX INFO: renamed from: X.N1n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6089N1n implements NRG {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6089N1n) {
                C6089N1n c6089N1n = (C6089N1n) obj;
                if (!csz.areEqual(this.A00, c6089N1n.A00) || !csz.areEqual(this.A02, c6089N1n.A02) || !csz.areEqual(this.A03, c6089N1n.A03) || !csz.areEqual(this.A01, c6089N1n.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((18k.A0A(this.A00) + 18o.A03(this.A02)) * 31) + 18o.A03(this.A03)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        return 0SF.A1H("LogImagineMediaImpression(mediaId=", this.A00, ", promptSubmissionEventId=", this.A02, ", requestId=", this.A03, ", promptId=", this.A01, ")");
    }
}
