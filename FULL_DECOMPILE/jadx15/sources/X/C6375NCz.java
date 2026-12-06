package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6375NCz implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        csz.A0o(interfaceC6707NSb);
        csz.A0f(interfaceC6721NSp);
        if (!(interfaceC6721NSp instanceof C6409NEh)) {
            return null;
        }
        C6409NEh c6409NEh = (C6409NEh) interfaceC6721NSp;
        if (c4837McT == null || (c6403NEb = c4837McT.A05) == null) {
            return null;
        }
        long j = C3608Lvp.A05;
        N6J n6j = c6409NEh.A00;
        java.util.Map map = c6403NEb.A0V;
        20X r0 = 1Rt.A02;
        csz.A0n(n6j);
        csz.A0f(map);
        C3608Lvp c3608Lvp = new C3608Lvp();
        c3608Lvp.A02 = n6j;
        c3608Lvp.A01 = interfaceC6707NSb;
        c3608Lvp.A03 = map;
        c3608Lvp.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3608Lvp;
    }
}
