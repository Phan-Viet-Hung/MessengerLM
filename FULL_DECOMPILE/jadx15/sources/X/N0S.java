package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N0S implements NR7 {
    public 7HZ A00;
    public InterfaceC6707NSb A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N0S) {
                N0S n0s = (N0S) obj;
                if (!csz.areEqual(this.A01, n0s.A01) || !csz.areEqual(this.A02, n0s.A02) || this.A03 != n0s.A03 || this.A00 != n0s.A00) {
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
        return 18n.A0U(this.A00, ", entryPoint=", AbstractC1605L6y.A05(this.A01, "ReviewTopicsFragmentArgs(foaUserSession=", this.A02, this.A03));
    }
}
