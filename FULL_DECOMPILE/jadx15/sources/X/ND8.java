package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND8 implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        Hq8 hq8;
        NEV nev;
        18m.A1C(interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Hf7 hf7 = null;
        if (!(interfaceC6721NSp instanceof if5)) {
            return null;
        }
        if5 if5Var = (if5) interfaceC6721NSp;
        if (c4837McT == null || (c6403NEb = c4837McT.A05) == null) {
            return null;
        }
        List list = if5Var.A00.A00;
        Object objA12 = QJb.A12(list);
        if ((objA12 instanceof NEV) && (nev = (NEV) objA12) != null && c6403NEb.A13) {
            java.util.Map map = c6403NEb.A0V;
            1Rt r0 = C3334LrO.A04;
            20X r1 = 1Rt.A02;
            18m.A1A(nev, map, c5309Mm7);
            C3334LrO c3334LrO = new C3334LrO();
            c3334LrO.A02 = nev;
            c3334LrO.A01 = map;
            c3334LrO.A03 = c5309Mm7;
            c3334LrO.A00 = r1;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3334LrO;
        }
        if (!c6403NEb.A1G) {
            return null;
        }
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (obj instanceof N6F) {
                arrayListA0z.add(obj);
            }
        }
        String strA00 = C5309Mm7.A00(Hq8.class, c5309Mm7);
        java.util.Map map2 = c5309Mm7.A00;
        Iterator itA17 = 001.A17(map2);
        while (true) {
            if (!itA17.hasNext()) {
                hq8 = null;
                break;
            }
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            5wd r2 = Fv3.A15(entryA1A);
            Object value = entryA1A.getValue();
            if (Fv4.A1b(Hq8.class, r2)) {
                if (!(value instanceof Hq8)) {
                    value = null;
                }
                hq8 = (Hq8) value;
                break;
            }
        }
        Iterator itA01 = C5309Mm7.A01(Hf7.class, strA00, map2, c5309Mm7);
        while (itA01.hasNext()) {
            java.util.Map.Entry entryA1A2 = 001.A1A(itA01);
            5wd r3 = Fv3.A15(entryA1A2);
            Object value2 = entryA1A2.getValue();
            if (Fv4.A1b(Hf7.class, r3)) {
                hf7 = (Hf7) (value2 instanceof Hf7 ? value2 : null);
                break;
            }
        }
        boolean z = c6403NEb.A0t;
        int i = c4837McT.A02;
        C3594Lvb c3594Lvb = new C3594Lvb();
        c3594Lvb.A05 = arrayListA0z;
        c3594Lvb.A02 = interfaceC6707NSb;
        c3594Lvb.A04 = c6403NEb;
        c3594Lvb.A03 = hq8;
        c3594Lvb.A01 = hf7;
        c3594Lvb.A06 = z;
        c3594Lvb.A00 = i;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3594Lvb;
    }
}
