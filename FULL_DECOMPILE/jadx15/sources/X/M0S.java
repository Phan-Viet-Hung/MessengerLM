package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0S extends MIP {
    public final C2461LcT A00;
    public final Exception A01;
    public final String A02;
    public final boolean A03;
    public final C2492Ld0 A04;

    public M0S(C2461LcT c2461LcT, C2492Ld0 c2492Ld0, Exception exc, String str, boolean z) {
        csz.A0n(c2492Ld0);
        this.A04 = c2492Ld0;
        this.A00 = c2461LcT;
        this.A02 = str;
        this.A03 = z;
        this.A01 = exc;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M0S) {
                M0S m0s = (M0S) obj;
                if (!csz.areEqual(this.A04, m0s.A04) || !csz.areEqual(this.A00, m0s.A00) || !csz.areEqual(this.A02, m0s.A02) || this.A03 != m0s.A03 || !csz.areEqual(this.A01, m0s.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A03(this.A03, (((18k.A07(this.A04) + 002.A04(this.A00)) * 31) + 18o.A03(this.A02)) * 31) + 18l.A04(this.A01);
    }
}
