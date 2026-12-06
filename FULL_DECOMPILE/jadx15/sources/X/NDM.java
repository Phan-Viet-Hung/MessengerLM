package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDM implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        InterfaceC7030Nbz interfaceC7030Nbz;
        csz.A0f(interfaceC6721NSp);
        if (!(interfaceC6721NSp instanceof if3) || c4837McT == null || !c4837McT.A0B || (interfaceC7030Nbz = c4837McT.A04) == null) {
            return null;
        }
        C2647LgJ c2647LgJ = new C2647LgJ();
        c2647LgJ.A00 = interfaceC7030Nbz;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2647LgJ;
    }
}
