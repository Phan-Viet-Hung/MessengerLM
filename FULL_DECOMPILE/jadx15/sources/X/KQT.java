package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQT implements InterfaceC0759KpA {
    public final /* synthetic */ KCK A00;

    public KQT(KCK kck) {
        this.A00 = kck;
    }

    @Override // X.InterfaceC0759KpA
    public void Edf(Throwable th) {
        ((JtL) 19I.A0F(this.A00.A00)).A01("Business inbox ban action graphql mutation failed.");
    }

    @Override // X.InterfaceC0759KpA
    public void onSuccess() {
        JtL jtL = (JtL) 19I.A0F(this.A00.A00);
        if (18n.A1T(Boolean.TRUE)) {
            long j = jtL.A00;
            if (j != 0) {
                jtL.A01.flowEndSuccess(j);
                jtL.A00 = 0L;
            }
        }
    }
}
