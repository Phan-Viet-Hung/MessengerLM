package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N2N implements NRK {
    public int A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2N) {
                N2N n2n = (N2N) obj;
                if (this.A01 != n2n.A01 || this.A00 != n2n.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 4HW.A0A(this.A01) + this.A00;
    }

    public String toString() {
        boolean z = this.A01;
        int i = this.A00;
        return AbstractC1604L6x.A0j(000.A00(100), 18l.A0u("EmuFlashMediaRendered(isMemu=", z), i);
    }
}
