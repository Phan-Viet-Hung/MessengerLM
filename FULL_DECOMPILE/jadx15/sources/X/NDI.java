package X;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDI implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        java.util.Map mapA0N;
        18n.A1B(context, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Hq8 hq8 = null;
        if (interfaceC6721NSp instanceof C6416NEo) {
            C6416NEo c6416NEo = (C6416NEo) interfaceC6721NSp;
            if (c4837McT != null) {
                List listA01 = AbstractC5260Mkm.A01(c6416NEo.A00.A04);
                C6605NOc c6605NOc = new C6605NOc(26, context, c5309Mm7, interfaceC6707NSb);
                C5167Mi6 c5167Mi6A0C = 1Y8.A0C();
                C4713MaP c4713MaP = c4837McT.A03;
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
                C6403NEb c6403NEb = c4837McT.A05;
                if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
                    mapA0N = 4NS.A0N();
                }
                return new C3613Lvu(1Rt.A02, c4713MaP, hq8, c5167Mi6A0C, listA01, mapA0N, c6605NOc, null);
            }
        }
        return null;
    }
}
