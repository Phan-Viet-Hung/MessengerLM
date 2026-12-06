package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N7D implements InterfaceC6718NSm {
    public final int A00;
    public final C4816Mc8 A01;
    public final boolean A02;

    public N7D(C4816Mc8 c4816Mc8, int i, boolean z) {
        csz.A0f(c4816Mc8);
        this.A00 = i;
        this.A02 = z;
        this.A01 = c4816Mc8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N7D) {
                N7D n7d = (N7D) obj;
                if (this.A00 != n7d.A00 || this.A02 != n7d.A02 || !this.A01.equals(n7d.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC6718NSm
    public int getIndex() {
        return this.A00;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 2n6.A03(this.A02, this.A00 * 31));
    }

    public String toString() {
        int i = this.A00;
        boolean z = this.A02;
        C4816Mc8 c4816Mc8 = this.A01;
        StringBuilder sbA0s = 001.A0s(i, "TaskRow(index=");
        sbA0s.append(18j.A00(234));
        sbA0s.append(z);
        return 18n.A0U(c4816Mc8, ", task=", sbA0s);
    }
}
