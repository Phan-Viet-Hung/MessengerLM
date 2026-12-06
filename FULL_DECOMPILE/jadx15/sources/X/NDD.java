package X;

import android.content.Context;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDD implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        Hq8 hq8;
        1NX r3;
        18m.A1C(interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        if (!(interfaceC6721NSp instanceof C6421NEt) || c4837McT == null || (c6403NEb = c4837McT.A05) == null) {
            return null;
        }
        String strA00 = C5309Mm7.A00(Hq8.class, c5309Mm7);
        java.util.Map map = c5309Mm7.A00;
        Iterator itA17 = 001.A17(map);
        while (true) {
            if (!itA17.hasNext()) {
                hq8 = null;
                break;
            }
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            5wd r0 = Fv3.A15(entryA1A);
            Object value = entryA1A.getValue();
            if (Fv4.A1b(Hq8.class, r0)) {
                if (!(value instanceof Hq8)) {
                    value = null;
                }
                hq8 = (Hq8) value;
                break;
            }
        }
        Iterator itA01 = C5309Mm7.A01(InterfaceC7027Nbw.class, strA00, map, c5309Mm7);
        while (itA01.hasNext()) {
            java.util.Map.Entry entryA1A2 = 001.A1A(itA01);
            5wd r1 = Fv3.A15(entryA1A2);
            Object value2 = entryA1A2.getValue();
            if (Fv4.A1b(InterfaceC7027Nbw.class, r1)) {
                if (!(value2 instanceof InterfaceC7027Nbw) || value2 == null || c6403NEb.A0j != MGN.A06 || !C5267Mkt.A01(interfaceC6707NSb)) {
                    break;
                }
                N5W n5w = ((C6421NEt) interfaceC6721NSp).A00;
                C6568NMq c6568NMqA01 = C6568NMq.A01(value2, c4837McT, 37);
                20X r2 = 1Rt.A02;
                csz.A0n(n5w);
                C2900LkO c2900LkO = new C2900LkO();
                c2900LkO.A02 = n5w;
                c2900LkO.A01 = c6403NEb;
                c2900LkO.A03 = c6568NMqA01;
                c2900LkO.A00 = r2;
                r3 = c2900LkO;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return r3;
            }
        }
        N5W n5w2 = ((C6421NEt) interfaceC6721NSp).A00;
        5lx r4 = C3634LwG.A05;
        7Bs.A1O(n5w2, c6403NEb, c5309Mm7);
        C3634LwG c3634LwG = new C3634LwG();
        c3634LwG.A03 = n5w2;
        c3634LwG.A02 = c6403NEb;
        c3634LwG.A00 = interfaceC6707NSb;
        c3634LwG.A01 = hq8;
        c3634LwG.A04 = c5309Mm7;
        r3 = c3634LwG;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r3;
    }
}
