package X;

/* JADX INFO: renamed from: X.M9g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4035M9g extends Gsw {
    public final long A00;
    public final long A01;

    public C4035M9g(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public static C4035M9g A00(long j) {
        return new C4035M9g(j, j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4035M9g) {
                C4035M9g c4035M9g = (C4035M9g) obj;
                if (this.A01 != c4035M9g.A01 || this.A00 != c4035M9g.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A03(this.A00, 002.A01(this.A01));
    }

    public String toString() {
        return AbstractC1600L6t.A12("BaselineCap(capSpacing=", 1S9.A09(this.A01), ", baselineSpacing=", 1S9.A09(this.A00));
    }
}
