package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N0Y implements NR7 {
    public 7HZ A00;
    public InterfaceC6707NSb A01;
    public String A02;
    public boolean A03;

    public static C5227Mk6 A00(AbstractC1735LCe abstractC1735LCe) {
        return new C5227Mk6(((N0Y) abstractC1735LCe.A0D()).A00, ((N0Y) abstractC1735LCe.A0D()).A01, ((N0Y) abstractC1735LCe.A0D()).A02, ((N0Y) abstractC1735LCe.A0D()).A03);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N0Y) {
                N0Y n0y = (N0Y) obj;
                if (!csz.areEqual(this.A01, n0y.A01) || !csz.areEqual(this.A02, n0y.A02) || this.A03 != n0y.A03 || this.A00 != n0y.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 2n6.A03(this.A03, 002.A06(this.A02, 18k.A07(this.A01))));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", entryPoint=", AbstractC1605L6y.A05(this.A01, "SelectTopicsFragmentArgs(foaUserSession=", this.A02, this.A03));
    }
}
