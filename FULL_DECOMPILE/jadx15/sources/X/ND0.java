package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND0 implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        csz.A0o(interfaceC6707NSb);
        csz.A0f(interfaceC6721NSp);
        if (!(interfaceC6721NSp instanceof if9)) {
            return null;
        }
        if9 if9Var = (if9) interfaceC6721NSp;
        C4837McT c4837McT2 = null;
        if (c4837McT != null) {
            c4837McT2 = c4837McT;
        }
        N5T n5t = if9Var.A00;
        C6403NEb c6403NEb = c4837McT2 != null ? c4837McT2.A05 : null;
        csz.A0n(n5t);
        C2814Lj0 c2814Lj0 = new C2814Lj0();
        c2814Lj0.A02 = n5t;
        c2814Lj0.A00 = interfaceC6707NSb;
        c2814Lj0.A01 = c6403NEb;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2814Lj0;
    }
}
