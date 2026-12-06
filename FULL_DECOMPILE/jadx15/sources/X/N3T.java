package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N3T implements NRO {
    public b8p A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3T) {
                N3T n3t = (N3T) obj;
                if (!csz.areEqual(this.A01, n3t.A01) || !csz.areEqual(this.A00, n3t.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A0A(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", profilePhoto=", 001.A0w("Success(prompt=", this.A01));
    }
}
