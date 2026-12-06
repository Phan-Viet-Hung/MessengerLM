package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPL implements InterfaceC0690Ko3 {
    public final /* synthetic */ HtI A00;

    public KPL(HtI htI) {
        this.A00 = htI;
    }

    @Override // X.InterfaceC0690Ko3
    public final void FEB() {
        HtI htI = this.A00;
        int i = HtI.A0S;
        InterfaceC0756Kp7 interfaceC0756Kp7 = htI.A06;
        if (interfaceC0756Kp7 != null) {
            interfaceC0756Kp7.FEB();
            return;
        }
        0sS.A0E("ThreadSettingsFragment", "Thread settings action dispatched before the host attached an ActionListener");
        0YG parentFragmentManager = htI.getParentFragmentManager();
        if (parentFragmentManager.A1W()) {
            return;
        }
        parentFragmentManager.A0v();
    }
}
