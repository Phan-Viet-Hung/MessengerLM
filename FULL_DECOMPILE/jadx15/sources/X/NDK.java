package X;

import android.content.Context;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDK implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        Fv7.A1X(context, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Hq8 hq8 = null;
        if (interfaceC6721NSp instanceof C6419NEr) {
            C6419NEr c6419NEr = (C6419NEr) interfaceC6721NSp;
            if (c4837McT != null && (c6403NEb = c4837McT.A05) != null && c6403NEb.A1I) {
                N6B n6b = c6419NEr.A00;
                String strA00 = C5309Mm7.A00(InterfaceC7022Nbr.class, c5309Mm7);
                java.util.Map map = c5309Mm7.A00;
                Iterator itA17 = 001.A17(map);
                while (itA17.hasNext() && !Fv9.A1X(InterfaceC7022Nbr.class, itA17)) {
                }
                C4853Mck c4853Mck = n6b.A00;
                String str = c4853Mck.A00;
                List list = c4853Mck.A01;
                MGV mgv = c6403NEb.A0A;
                boolean z = c6403NEb.A12;
                boolean z2 = c6403NEb.A1N;
                Integer num = c6419NEr.A01;
                Iterator itA01 = C5309Mm7.A01(Hq8.class, strA00, map, c5309Mm7);
                while (itA01.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA01);
                    5wd r0 = Fv3.A15(entryA1A);
                    Object value = entryA1A.getValue();
                    if (Fv4.A1b(Hq8.class, r0)) {
                        hq8 = (Hq8) (value instanceof Hq8 ? value : null);
                        break;
                    }
                }
                return new C3614Lvv(interfaceC6707NSb, hq8, c6403NEb, null, mgv, num, str, list, c5309Mm7, z, z2, false);
            }
        }
        return null;
    }
}
