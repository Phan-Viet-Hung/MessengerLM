package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KRT implements InterfaceC0806Kpw {
    public final int $t;
    public final Object A00;
    public final boolean A01;

    public KRT(int i, Object obj, boolean z) {
        this.$t = i;
        this.A01 = z;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0806Kpw
    public final void FEB() {
        int i = this.$t;
        boolean z = this.A01;
        if (i == 0) {
            IyZ iyZ = (IyZ) this.A00;
            (z ? iyZ.A05 : iyZ.A02).invoke();
            return;
        }
        JtB jtB = (JtB) this.A00;
        if (z) {
            jtB.A01();
        } else {
            jtB.A00();
        }
    }
}
