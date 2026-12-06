package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N17 implements NR9 {
    public bFi A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N17) {
                N17 n17 = (N17) obj;
                if (!csz.areEqual(this.A01, n17.A01) || !csz.areEqual(this.A00, n17.A00)) {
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
        return 18n.A0U(this.A00, ", extraInfo=", 001.A0w("MediaId(mediaId=", this.A01));
    }
}
