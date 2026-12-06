package X;

/* JADX INFO: renamed from: X.MbU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4777MbU {
    public final int A00;
    public final 1Jx A01;
    public final boolean A02;

    public C4777MbU(1Jx r1, int i, boolean z) {
        this.A01 = r1;
        this.A00 = i;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4777MbU) {
                C4777MbU c4777MbU = (C4777MbU) obj;
                if (!csz.areEqual(this.A01, c4777MbU.A01) || this.A00 != c4777MbU.A00 || this.A02 != c4777MbU.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A02, ((002.A04(this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        1Jx r1 = this.A01;
        int i = this.A00;
        boolean z = this.A02;
        StringBuilder sbA0t = 001.A0t(r1, "ResolvedSection(component=");
        sbA0t.append(", sectionsConsumed=");
        sbA0t.append(i);
        return 7Bt.A0w(", hasIndicator=", sbA0t, z);
    }
}
