package X;

import android.content.Context;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDO implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        csz.A0f(interfaceC6721NSp);
        if (!(interfaceC6721NSp instanceof if6)) {
            return null;
        }
        C6194N5y c6194N5y = ((if6) interfaceC6721NSp).A00;
        String str = c6194N5y.A00;
        String str2 = c6194N5y.A01;
        List list = c6194N5y.A02;
        C2835LjL c2835LjL = new C2835LjL();
        c2835LjL.A00 = str;
        c2835LjL.A01 = str2;
        c2835LjL.A02 = list;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2835LjL;
    }
}
