package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N1M implements NRC {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N1M) {
                N1M n1m = (N1M) obj;
                if (!csz.areEqual(this.A02, n1m.A02) || !csz.areEqual(this.A03, n1m.A03) || !csz.areEqual(this.A00, n1m.A00) || !csz.areEqual(this.A01, n1m.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((002.A06(this.A03, 18k.A0A(this.A02)) + 18o.A03(this.A00)) * 31) + 4HW.A07(this.A01);
    }

    public String toString() {
        return 0SF.A1H("MetaAIReelsData(reelsUrl=", this.A02, ", thumbnailUrl=", this.A03, ", author=", this.A00, ", profilePictureUrl=", this.A01, ")");
    }
}
