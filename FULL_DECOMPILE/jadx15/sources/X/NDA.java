package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDA implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        18m.A1C(interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        if (!(interfaceC6721NSp instanceof iep)) {
            return null;
        }
        C6170N5a c6170N5a = ((iep) interfaceC6721NSp).A00;
        FwJ fwJA00 = FwJ.A00(c5309Mm7, 48);
        csz.A0o(c6170N5a);
        C2815Lj1 c2815Lj1 = new C2815Lj1();
        c2815Lj1.A00 = interfaceC6707NSb;
        c2815Lj1.A01 = c6170N5a;
        c2815Lj1.A02 = fwJA00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2815Lj1;
    }
}
