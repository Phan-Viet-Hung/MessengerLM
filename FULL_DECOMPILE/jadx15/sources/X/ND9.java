package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND9 implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        csz.A0f(interfaceC6721NSp);
        if (!(interfaceC6721NSp instanceof ien)) {
            return null;
        }
        String str = ((ien) interfaceC6721NSp).A00.A00;
        C2646LgI c2646LgI = new C2646LgI();
        c2646LgI.A00 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2646LgI;
    }
}
