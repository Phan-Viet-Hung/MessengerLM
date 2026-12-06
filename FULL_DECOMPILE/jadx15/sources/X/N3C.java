package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N3C implements NRN {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N3C) {
                N3C n3c = (N3C) obj;
                if (!csz.areEqual(this.A00, n3c.A00) || !csz.areEqual(this.A01, n3c.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A0A(this.A00) + 18o.A03(this.A01);
    }

    public String toString() {
        return AbstractC1600L6t.A12("AnimateMediaRendered(mediaId=", this.A00, ", requestId=", this.A01);
    }
}
