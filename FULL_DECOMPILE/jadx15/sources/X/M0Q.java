package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0Q extends MIO {
    public final C2461LcT A00;
    public final long A01;

    public M0Q(C2461LcT c2461LcT, long j) {
        this.A01 = j;
        this.A00 = c2461LcT;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M0Q) {
                M0Q m0q = (M0Q) obj;
                if (this.A01 != m0q.A01 || !csz.areEqual(this.A00, m0q.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 7Bt.A04(this.A01) + 002.A04(this.A00);
    }
}
