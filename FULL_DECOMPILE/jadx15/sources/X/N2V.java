package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2V implements NRK {
    public int A00;
    public MC4 A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2V) {
                N2V n2v = (N2V) obj;
                if (this.A03 != n2v.A03 || this.A00 != n2v.A00 || this.A04 != n2v.A04 || this.A01 != n2v.A01 || !csz.areEqual(this.A02, n2v.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A02, 002.A05(this.A01, 2n6.A03(this.A04, (4HW.A0A(this.A03) + this.A00) * 31)));
    }

    public String toString() {
        boolean z = this.A03;
        int i = this.A00;
        boolean z2 = this.A04;
        MC4 mc4 = this.A01;
        String str = this.A02;
        StringBuilder sbA0u = 18l.A0u("SpotlightItemVisible(isMemu=", z);
        AbstractC1603L6w.A1U(sbA0u, i);
        sbA0u.append(", isPregen=");
        sbA0u.append(z2);
        sbA0u.append(", intent=");
        sbA0u.append(mc4);
        return 4HX.A0l(", promptId=", str, sbA0u);
    }
}
