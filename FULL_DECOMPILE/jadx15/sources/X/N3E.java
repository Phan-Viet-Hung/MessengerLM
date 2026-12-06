package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N3E implements NRN {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3E) {
                N3E n3e = (N3E) obj;
                if (!csz.areEqual(this.A00, n3e.A00) || !csz.areEqual(this.A02, n3e.A02) || !csz.areEqual(this.A01, n3e.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A01, 002.A06(this.A02, 18k.A0A(this.A00)));
    }

    public String toString() {
        return 0SF.A1E("LogSuggestionPillImpression(id=", this.A00, ", title=", this.A02, ", pillIndex=", this.A01, ")");
    }
}
