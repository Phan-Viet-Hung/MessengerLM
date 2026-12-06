package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6370NCu implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        InterfaceC7030Nbz interfaceC7030Nbz;
        csz.A0f(interfaceC6721NSp);
        if (!(interfaceC6721NSp instanceof C6420NEs) || c4837McT == null || (interfaceC7030Nbz = c4837McT.A04) == null) {
            return null;
        }
        C2723LhX c2723LhX = new C2723LhX();
        c2723LhX.A00 = interfaceC7030Nbz;
        c2723LhX.A01 = (C6420NEs) interfaceC6721NSp;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2723LhX;
    }
}
