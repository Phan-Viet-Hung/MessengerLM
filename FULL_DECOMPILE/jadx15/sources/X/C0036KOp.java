package X;

import android.os.Bundle;

/* JADX INFO: renamed from: X.KOp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0036KOp implements InterfaceC0751Kp2 {
    public final /* synthetic */ I0R A00;

    public C0036KOp(I0R i0r) {
        this.A00 = i0r;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0751Kp2
    public void FBL(int i) throws 0S4 {
        I0R i0r = this.A00;
        int i2 = I0R.A0N;
        InterfaceC0751Kp2 interfaceC0751Kp2 = i0r.A00;
        if (interfaceC0751Kp2 == null) {
            csz.A0x("threadActionHandler");
            throw 0S4.createAndThrow();
        }
        interfaceC0751Kp2.FBL(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0751Kp2
    public void FBM(int i, Bundle bundle) throws 0S4 {
        I0R i0r = this.A00;
        int i2 = I0R.A0N;
        InterfaceC0751Kp2 interfaceC0751Kp2 = i0r.A00;
        if (interfaceC0751Kp2 == null) {
            csz.A0x("threadActionHandler");
            throw 0S4.createAndThrow();
        }
        interfaceC0751Kp2.FBM(i, bundle);
    }
}
