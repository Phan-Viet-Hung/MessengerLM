package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND5 implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        csz.A0o(interfaceC6707NSb);
        csz.A0f(interfaceC6721NSp);
        if (!(interfaceC6721NSp instanceof C6414NEm)) {
            return null;
        }
        C6414NEm c6414NEm = (C6414NEm) interfaceC6721NSp;
        if (c4837McT == null || (c6403NEb = c4837McT.A05) == null) {
            return null;
        }
        NEW r1 = c6414NEm.A00;
        20X r0 = 1Rt.A02;
        csz.A0n(r1);
        C2898LkM c2898LkM = new C2898LkM();
        c2898LkM.A03 = r1;
        c2898LkM.A01 = interfaceC6707NSb;
        c2898LkM.A02 = c6403NEb;
        c2898LkM.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2898LkM;
    }
}
