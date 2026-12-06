package X;

/* JADX INFO: renamed from: X.M0n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3855M0n extends MIQ {
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3855M0n) {
                C3855M0n c3855M0n = (C3855M0n) obj;
                if (this.A00 != c3855M0n.A00 || this.A01 != c3855M0n.A01) {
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
