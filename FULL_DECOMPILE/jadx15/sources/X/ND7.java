package X;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND7 implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        java.util.Map mapA0N;
        Fv7.A1X(context, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Object obj = null;
        if (!(interfaceC6721NSp instanceof C6415NEn)) {
            return null;
        }
        C6415NEn c6415NEn = (C6415NEn) interfaceC6721NSp;
        C6403NEb c6403NEb = c4837McT != null ? c4837McT.A05 : null;
        Iterator itA0i = Fv9.A0i(Hq8.class, c5309Mm7);
        while (itA0i.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA0i);
            5wd r0 = Fv3.A15(entryA1A);
            Object value = entryA1A.getValue();
            if (Fv4.A1b(Hq8.class, r0)) {
                if (!(value instanceof Hq8)) {
                    break;
                }
                obj = value;
                break;
            }
        }
        N6F n6f = c6415NEn.A00;
        if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
            mapA0N = 4NS.A0N();
        }
        return new C3564Lv7(8f6.A00(0.0f), null, interfaceC6707NSb, n6f, null, null, null, mapA0N, C6612NOj.A03(obj, 134), false);
    }
}
