package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Lcs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2484Lcs extends DataClassSuper {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final Float A06;

    public C2484Lcs(Float f, long j, long j2, long j3, long j4, long j5, long j6) {
        this.A04 = j;
        this.A02 = j2;
        this.A06 = f;
        this.A03 = j3;
        this.A01 = j4;
        this.A00 = j5;
        this.A05 = j6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2484Lcs) {
                C2484Lcs c2484Lcs = (C2484Lcs) obj;
                if (this.A04 != c2484Lcs.A04 || this.A02 != c2484Lcs.A02 || !csz.areEqual(this.A06, c2484Lcs.A06) || this.A03 != c2484Lcs.A03 || this.A01 != c2484Lcs.A01 || this.A00 != c2484Lcs.A00 || this.A05 != c2484Lcs.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 002.A03(this.A05, 002.A02(this.A00, 002.A02(this.A01, 002.A02(this.A03, (002.A02(this.A02, 002.A01(this.A04)) + 002.A04(this.A06)) * 31))));
    }
}
