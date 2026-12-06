package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQX implements InterfaceC0760KpB {
    public final int $t;
    public final Object A00;

    public KQX(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC0760KpB
    public void Edf(Throwable th) {
        if (this.$t != 0) {
            csz.A0n(th);
            19I.A0H(((K5Y) this.A00).A07);
        } else {
            0MK r0 = ((19I) this.A00).A00;
            K1g.A00(K4g.A00(((7hV) r0.get()).A00), (7hV) r0.get(), 2132024463);
        }
    }

    @Override // X.InterfaceC0760KpB
    public void onSuccess() {
        if (this.$t != 0) {
            19I.A0H(((K5Y) this.A00).A07);
        }
    }
}
