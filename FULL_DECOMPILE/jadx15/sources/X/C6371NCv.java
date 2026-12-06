package X;

import android.content.Context;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6371NCv implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        csz.A0f(interfaceC6721NSp);
        csz.A0g(c5309Mm7);
        if (!(interfaceC6721NSp instanceof ieh) || c4837McT == null) {
            return null;
        }
        C6403NEb c6403NEb = c4837McT.A05;
        NTK ntk = c4837McT.A07;
        if (ntk == null) {
            return null;
        }
        long j = C3363Lrr.A05;
        List list = ((ieh) interfaceC6721NSp).A00.A00;
        Fvk fvk = c4837McT.A06;
        if (fvk == null) {
            fvk = new Fvk(143);
        }
        4HX.A1O(list, ntk, c5309Mm7);
        C3363Lrr c3363Lrr = new C3363Lrr();
        c3363Lrr.A01 = list;
        c3363Lrr.A00 = c6403NEb;
        c3363Lrr.A04 = ntk;
        c3363Lrr.A03 = c5309Mm7;
        c3363Lrr.A02 = fvk;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3363Lrr;
    }
}
