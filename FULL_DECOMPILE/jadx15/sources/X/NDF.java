package X;

import android.content.Context;
import java.util.Iterator;
import java.util.Objects;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDF implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        Object value;
        csz.A0q(context, 0);
        7Bs.A17(1, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Object obj = null;
        if (!(interfaceC6721NSp instanceof iey) || c4837McT == null || (c6403NEb = c4837McT.A05) == null) {
            return null;
        }
        N6H n6h = ((iey) interfaceC6721NSp).A00;
        String strA00 = C5309Mm7.A00(Hq8.class, c5309Mm7);
        java.util.Map map = c5309Mm7.A00;
        Iterator itA17 = 001.A17(map);
        while (true) {
            if (itA17.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA17);
                5wd r0 = Fv3.A15(entryA1A);
                value = entryA1A.getValue();
                if (Fv4.A1b(Hq8.class, r0)) {
                    if (!(value instanceof Hq8)) {
                        break;
                    }
                    break;
                }
            }
            value = null;
            break;
        }
        Iterator itA01 = C5309Mm7.A01(InterfaceC7025Nbu.class, strA00, map, c5309Mm7);
        while (itA01.hasNext()) {
            java.util.Map.Entry entryA1A2 = 001.A1A(itA01);
            5wd r1 = Fv3.A15(entryA1A2);
            Object value2 = entryA1A2.getValue();
            if (Fv4.A1b(InterfaceC7025Nbu.class, r1)) {
                if (!(value2 instanceof InterfaceC7025Nbu)) {
                    break;
                }
                obj = value2;
                break;
            }
        }
        if (c6403NEb.A0w) {
            Objects.requireNonNull("DEFAULT");
            throw AbstractC1603L6w.A0j("DEFAULT");
        }
        Integer num = C3409Lsb.A09;
        NNX nnx = new NNX(18, n6h, context, obj, c4837McT, interfaceC6707NSb, value);
        L7M l7mA00 = L7M.A00(c6403NEb, c4837McT, value, n6h, 58);
        csz.A0q(n6h, 0);
        C3409Lsb c3409Lsb = new C3409Lsb();
        c3409Lsb.A03 = n6h;
        c3409Lsb.A02 = c6403NEb;
        c3409Lsb.A04 = "MetaAIReelComponentMapper";
        c3409Lsb.A06 = nnx;
        c3409Lsb.A05 = l7mA00;
        c3409Lsb.A00 = 0;
        c3409Lsb.A01 = 0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3409Lsb;
    }
}
