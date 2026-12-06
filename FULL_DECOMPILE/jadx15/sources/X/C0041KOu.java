package X;

import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;

/* JADX INFO: renamed from: X.KOu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0041KOu implements InterfaceC0753Kp4 {
    public final /* synthetic */ I0R A00;

    public C0041KOu(I0R i0r) {
        this.A00 = i0r;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0753Kp4
    public void FJB(int i) throws 0S4 {
        I0R i0r = this.A00;
        int i2 = I0R.A0N;
        InterfaceC0753Kp4 interfaceC0753Kp4 = i0r.A02;
        if (interfaceC0753Kp4 == null) {
            csz.A0x("secondarySurfaceLauncher");
            throw 0S4.createAndThrow();
        }
        interfaceC0753Kp4.FJB(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC0753Kp4
    public void FJC(ThreadCustomization threadCustomization, UserKey userKey, Capabilities capabilities, CompositeThreadThemeInfo compositeThreadThemeInfo, Boolean bool, int i, long j, boolean z, boolean z2) throws 0S4 {
        I0R i0r = this.A00;
        int i2 = I0R.A0N;
        InterfaceC0753Kp4 interfaceC0753Kp4 = i0r.A02;
        if (interfaceC0753Kp4 == null) {
            csz.A0x("secondarySurfaceLauncher");
            throw 0S4.createAndThrow();
        }
        interfaceC0753Kp4.FJC(threadCustomization, userKey, capabilities, compositeThreadThemeInfo, bool, i, j, false, z2);
    }
}
