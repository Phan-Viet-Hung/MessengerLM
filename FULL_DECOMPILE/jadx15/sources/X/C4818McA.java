package X;

import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.McA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4818McA {
    public final long A00;
    public final String A01;
    public final MGN A02;
    public final boolean A03;
    public final boolean A04;
    public final long A05;

    @NeverInline
    public C4818McA(String str, MGN mgn, long j, long j2, boolean z, boolean z2) {
        this.A04 = z;
        this.A00 = j;
        this.A02 = mgn;
        this.A05 = j2;
        this.A01 = str;
        this.A03 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4818McA) {
                C4818McA c4818McA = (C4818McA) obj;
                if (this.A04 != c4818McA.A04 || !csz.A11() || this.A00 != c4818McA.A00 || this.A02 != c4818McA.A02 || this.A05 != c4818McA.A05 || !csz.areEqual(this.A01, c4818McA.A01) || this.A03 != c4818McA.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A03, (002.A02(this.A05, 002.A05(this.A02, 002.A02(this.A00, 4HW.A0A(this.A04) * 31))) + 18o.A03(this.A01)) * 31) * 31;
    }

    public String toString() {
        boolean z = this.A04;
        long j = this.A00;
        MGN mgn = this.A02;
        long j2 = this.A05;
        String str = this.A01;
        boolean z2 = this.A03;
        StringBuilder sbA0u = 18l.A0u("UnifiedResponseRepositoryConfigs(isStreaming=", z);
        sbA0u.append(", ttftMs=");
        sbA0u.append((Object) null);
        sbA0u.append(", messageSentTimeMs=");
        sbA0u.append(j);
        sbA0u.append(", productSurface=");
        sbA0u.append(mgn);
        sbA0u.append(", timestamp=");
        sbA0u.append(j2);
        sbA0u.append(", threadType=");
        sbA0u.append(str);
        sbA0u.append(", isForwarded=");
        sbA0u.append(z2);
        sbA0u.append(7Bq.A00(642));
        sbA0u.append((Object) null);
        return 4HX.A0l(", pollId=", (String) null, sbA0u);
    }
}
