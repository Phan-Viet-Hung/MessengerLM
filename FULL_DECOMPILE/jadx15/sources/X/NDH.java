package X;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDH implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        18m.A1C(interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        if (!(interfaceC6721NSp instanceof C6417NEp)) {
            return null;
        }
        C6417NEp c6417NEp = (C6417NEp) interfaceC6721NSp;
        if (c4837McT == null || (c6403NEb = c4837McT.A05) == null || !c4837McT.A0B) {
            return null;
        }
        N69 n69 = c6417NEp.A00;
        List list = n69.A03;
        if (list != null) {
            list.isEmpty();
        }
        Iterator itA0i = Fv9.A0i(InterfaceC7014Nbj.class, c5309Mm7);
        while (itA0i.hasNext() && !Fv9.A1X(InterfaceC7014Nbj.class, itA0i)) {
        }
        NTK ntk = c4837McT.A07;
        boolean z = c4837McT.A09;
        csz.A0f(c6403NEb);
        C3032LmW c3032LmW = new C3032LmW();
        c3032LmW.A02 = n69;
        c3032LmW.A00 = interfaceC6707NSb;
        c3032LmW.A01 = c6403NEb;
        c3032LmW.A03 = c5309Mm7;
        c3032LmW.A04 = ntk;
        c3032LmW.A05 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3032LmW;
    }
}
