package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N3F implements NRN {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3F) {
                N3F n3f = (N3F) obj;
                if (!csz.areEqual(this.A00, n3f.A00) || !csz.areEqual(this.A01, n3f.A01) || !csz.areEqual(this.A02, n3f.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, 002.A06(this.A01, 18k.A0A(this.A00)));
    }

    public String toString() {
        return 0SF.A1E("LogSuggestionTileImpression(id=", this.A00, ", prompt=", this.A01, ", tileIndex=", this.A02, ")");
    }
}
