package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2481Lcp extends DataClassSuper {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public C2481Lcp(long j, long j2, long j3, long j4, long j5) {
        this.A00 = j;
        this.A02 = j2;
        this.A04 = j3;
        this.A03 = j4;
        this.A01 = j5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2481Lcp) {
                C2481Lcp c2481Lcp = (C2481Lcp) obj;
                if (this.A00 != c2481Lcp.A00 || this.A02 != c2481Lcp.A02 || this.A04 != c2481Lcp.A04 || this.A03 != c2481Lcp.A03 || this.A01 != c2481Lcp.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A03(this.A01, 002.A02(this.A03, 002.A02(this.A04, 002.A02(this.A02, 002.A01(this.A00)))));
    }
}
