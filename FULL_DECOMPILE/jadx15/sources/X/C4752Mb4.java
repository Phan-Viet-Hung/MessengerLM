package X;

/* JADX INFO: renamed from: X.Mb4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4752Mb4 {
    public final int A00;
    public final int A01;

    public C4752Mb4(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4752Mb4) {
                C4752Mb4 c4752Mb4 = (C4752Mb4) obj;
                if (this.A01 != c4752Mb4.A01 || this.A00 != c4752Mb4.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }

    public String toString() {
        return 0SF.A0q("HeaderSpacing(topSpacingPx=", ", bottomSpacingPx=", ")", this.A01, this.A00);
    }
}
