package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M3b extends AbstractC4258MIh {
    public final long A00;
    public final long A01;

    public M3b(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M3b) {
                M3b m3b = (M3b) obj;
                if (this.A01 != m3b.A01 || this.A00 != m3b.A00) {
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
