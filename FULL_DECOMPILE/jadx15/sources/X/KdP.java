package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class KdP implements 5Vb, InterfaceC0656KnV {
    public final /* synthetic */ hRL A00;

    public KdP(hRL hrl) {
        this.A00 = hrl;
    }

    @Override // X.InterfaceC0656KnV
    public final void cancel() {
        this.A00.A01();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC0656KnV) && (obj instanceof 5Vb)) {
            return 5Vb.A00(obj, getFunctionDelegate());
        }
        return false;
    }

    public final 0V4 getFunctionDelegate() {
        return new ct3(0, this.A00, hRL.class, "cancel", css.A00(61), 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
