package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2X implements NRK {
    public int A00;
    public EnumC4205MFx A01;
    public MC4 A02;
    public String A03;
    public boolean A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2X) {
                N2X n2x = (N2X) obj;
                if (this.A04 != n2x.A04 || this.A00 != n2x.A00 || this.A05 != n2x.A05 || this.A01 != n2x.A01 || this.A02 != n2x.A02 || !csz.areEqual(this.A03, n2x.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A08(this.A03, 002.A05(this.A02, 002.A05(this.A01, 2n6.A03(this.A05, (4HW.A0A(this.A04) + this.A00) * 31))));
    }

    public String toString() {
        boolean z = this.A04;
        int i = this.A00;
        boolean z2 = this.A05;
        EnumC4205MFx enumC4205MFx = this.A01;
        MC4 mc4 = this.A02;
        String str = this.A03;
        StringBuilder sbA0u = 18l.A0u("SuggestionVisible(isMemu=", z);
        AbstractC1603L6w.A1U(sbA0u, i);
        sbA0u.append(", isPregen=");
        sbA0u.append(z2);
        sbA0u.append(", promptSource=");
        sbA0u.append(enumC4205MFx);
        sbA0u.append(", intent=");
        sbA0u.append(mc4);
        return 4HX.A0l(", promptId=", str, sbA0u);
    }
}
