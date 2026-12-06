package X;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND4 implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        csz.A0f(interfaceC6721NSp);
        csz.A0g(c5309Mm7);
        Hq8 hq8 = null;
        if (!(interfaceC6721NSp instanceof if4) || c4837McT == null || (c6403NEb = c4837McT.A05) == null) {
            return null;
        }
        C4372MMz c4372MMz = ((if4) interfaceC6721NSp).A00.A00;
        Iterator itA0i = Fv9.A0i(Hq8.class, c5309Mm7);
        while (itA0i.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA0i);
            5wd r0 = Fv3.A15(entryA1A);
            Object value = entryA1A.getValue();
            if (Fv4.A1b(Hq8.class, r0)) {
                hq8 = (Hq8) (value instanceof Hq8 ? value : null);
                break;
            }
        }
        return new C3521LuQ(hq8, c4372MMz, c6403NEb, c6403NEb.A1N);
    }
}
