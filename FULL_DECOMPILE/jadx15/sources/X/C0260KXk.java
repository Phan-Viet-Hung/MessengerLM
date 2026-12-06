package X;

import com.google.common.base.Function;

/* JADX INFO: renamed from: X.KXk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0260KXk implements Function {
    public static final C0260KXk A00 = new C0260KXk();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.fYH */
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws fYH {
        InterfaceC1478L1x interfaceC1478L1xBoZ;
        InterfaceC1480L1z interfaceC1480L1z = (InterfaceC1480L1z) obj;
        if (interfaceC1480L1z == null || (interfaceC1478L1xBoZ = interfaceC1480L1z.AEs().BoZ()) == null) {
            throw new fYH(0, "", "No server key response.");
        }
        return interfaceC1478L1xBoZ.DM9();
    }
}
