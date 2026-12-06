package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPO implements InterfaceC0807Kpx {
    public CeY A00;
    public InterfaceC0807Kpx A01;

    @Override // X.InterfaceC0807Kpx
    public void DqW() {
        this.A00.A00.set(false);
        this.A01.DqW();
    }

    @Override // X.InterfaceC0807Kpx
    public void FLs(AMx aMx) {
        this.A01.FLs(aMx);
        CeY ceY = this.A00;
        if (ceY.A00.compareAndSet(false, true)) {
            ceY.A01.invoke();
        }
    }
}
