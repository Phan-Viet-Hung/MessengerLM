package X;

/* JADX INFO: renamed from: X.M0m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3854M0m extends MIQ {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3854M0m) {
                C3854M0m c3854M0m = (C3854M0m) obj;
                if (this.A00 != c3854M0m.A00 || this.A01 != c3854M0m.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + this.A01;
    }
}
