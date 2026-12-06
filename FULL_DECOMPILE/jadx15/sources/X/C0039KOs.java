package X;

/* JADX INFO: renamed from: X.KOs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0039KOs implements InterfaceC0752Kp3 {
    public final /* synthetic */ I0R A00;

    public C0039KOs(I0R i0r) {
        this.A00 = i0r;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0752Kp3
    public void ElT() throws 0S4 {
        I0R i0r = this.A00;
        int i = I0R.A0N;
        InterfaceC0752Kp3 interfaceC0752Kp3 = i0r.A01;
        if (interfaceC0752Kp3 == null) {
            csz.A0x("threadChangeListener");
            throw 0S4.createAndThrow();
        }
        interfaceC0752Kp3.ElT();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0752Kp3
    public void FBj() throws 0S4 {
        I0R i0r = this.A00;
        int i = I0R.A0N;
        InterfaceC0752Kp3 interfaceC0752Kp3 = i0r.A01;
        if (interfaceC0752Kp3 == null) {
            csz.A0x("threadChangeListener");
            throw 0S4.createAndThrow();
        }
        interfaceC0752Kp3.FBj();
    }
}
