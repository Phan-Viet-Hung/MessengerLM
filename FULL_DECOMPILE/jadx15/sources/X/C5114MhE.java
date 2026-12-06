package X;

/* JADX INFO: renamed from: X.MhE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5114MhE {
    public final String A00;
    public final boolean A01;

    public C5114MhE(String str, boolean z) {
        this.A00 = str;
        this.A01 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5114MhE) {
                C5114MhE c5114MhE = (C5114MhE) obj;
                if (!csz.areEqual(this.A00, c5114MhE.A00) || this.A01 != c5114MhE.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18o.A03(this.A00) * 31);
    }

    public String toString() {
        return 0SF.A1K("ErrorInfo(errorMessage=", this.A00, ", canRetry=", ")", this.A01);
    }

    public C5114MhE() {
        this(null, true);
    }
}
