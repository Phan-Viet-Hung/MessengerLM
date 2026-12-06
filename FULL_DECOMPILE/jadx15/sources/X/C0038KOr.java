package X;

/* JADX INFO: renamed from: X.KOr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0038KOr implements InterfaceC0752Kp3 {
    public final /* synthetic */ HtI A00;

    public C0038KOr(HtI htI) {
        this.A00 = htI;
    }

    @Override // X.InterfaceC0752Kp3
    public void ElT() {
        HtI htI = this.A00;
        int i = HtI.A0S;
        InterfaceC0756Kp7 interfaceC0756Kp7 = htI.A06;
        if (interfaceC0756Kp7 == null) {
            0sS.A0E("ThreadSettingsFragment", "Thread settings action dispatched before the host attached an ActionListener");
        } else {
            interfaceC0756Kp7.FBM(106, null);
        }
    }

    @Override // X.InterfaceC0752Kp3
    public void FBj() {
        HtI htI = this.A00;
        int i = HtI.A0S;
        InterfaceC0756Kp7 interfaceC0756Kp7 = htI.A06;
        if (interfaceC0756Kp7 == null) {
            0sS.A0E("ThreadSettingsFragment", "Thread settings action dispatched before the host attached an ActionListener");
        } else {
            interfaceC0756Kp7.FBM(104, null);
        }
    }
}
