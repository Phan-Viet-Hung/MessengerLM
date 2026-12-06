package X;

import com.google.common.base.Function;

/* JADX INFO: renamed from: X.KXh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0257KXh implements Function {
    public static final C0257KXh A00 = new C0257KXh();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC1408Kzf interfaceC1408Kzf = (InterfaceC1408Kzf) obj;
        if ((interfaceC1408Kzf != null ? interfaceC1408Kzf.CWp() : null) == null) {
            throw 001.A0Q("Required value was null.");
        }
        InterfaceC1407Kze interfaceC1407KzeCWp = interfaceC1408Kzf.CWp();
        if (interfaceC1407KzeCWp != null) {
            InterfaceC1409Kzg interfaceC1409KzgAOS = interfaceC1407KzeCWp.AOS();
            if (interfaceC1409KzgAOS.CuU() != null) {
                L56 l56CuU = interfaceC1409KzgAOS.CuU();
                if (l56CuU == null) {
                    throw 001.A0Q("Required value was null.");
                }
                Jko jkoA00 = Jko.A00(l56CuU);
                if (jkoA00 != null) {
                    return jkoA00;
                }
            }
        }
        throw 001.A0Q("Required value was null.");
    }
}
