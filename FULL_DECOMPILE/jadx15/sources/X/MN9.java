package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MN9 {
    public NR1 A00;
    public NR7 A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MN9) {
                MN9 mn9 = (MN9) obj;
                if (!csz.areEqual(this.A01, mn9.A01) || !csz.areEqual(this.A00, mn9.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 18k.A07(this.A01));
    }

    public String toString() {
        NR7 nr7 = this.A01;
        return 18n.A0U(this.A00, ANQ.A00(406), 001.A0t(nr7, "PrefetchToken(args="));
    }
}
