package X;

import android.content.Context;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6373NCx implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        18n.A1B(context, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Hq8 hq8 = null;
        Hq8 hq9 = null;
        if (interfaceC6721NSp instanceof C6408NEg) {
            C6408NEg c6408NEg = (C6408NEg) interfaceC6721NSp;
            if (c4837McT != null && (c6403NEb = c4837McT.A05) != null) {
                boolean zAqe = AbstractC1600L6t.A0r().Aqe(MGU.A09);
                N63 n63 = c6408NEg.A00;
                if (!zAqe) {
                    N5F n5fA00 = AbstractC4955MeP.A00(n63);
                    Iterator itA02 = C5309Mm7.A02(Hq8.class, "get", c5309Mm7);
                    while (itA02.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA02);
                        5wd r0 = Fv3.A15(entryA1A);
                        Object value = entryA1A.getValue();
                        if (Fv4.A1b(Hq8.class, r0)) {
                            hq8 = (Hq8) (value instanceof Hq8 ? value : null);
                            break;
                        }
                    }
                    boolean z = c6403NEb.A0t;
                    boolean z2 = c6403NEb.A1N;
                    Integer num = C3612Lvt.A09;
                    return new C3612Lvt(1Rt.A02, interfaceC6707NSb, hq8, n5fA00, c6403NEb, c5309Mm7, z, z2);
                }
                N5F n5fA01 = AbstractC4955MeP.A00(n63);
                Iterator itA03 = C5309Mm7.A02(Hq8.class, "get", c5309Mm7);
                while (itA03.hasNext()) {
                    java.util.Map.Entry entryA1A2 = 001.A1A(itA03);
                    5wd r1 = Fv3.A15(entryA1A2);
                    Object value2 = entryA1A2.getValue();
                    if (Fv4.A1b(Hq8.class, r1)) {
                        hq9 = (Hq8) (value2 instanceof Hq8 ? value2 : null);
                        break;
                    }
                }
                boolean z3 = !c4837McT.A08;
                C3333LrN c3333LrN = new C3333LrN();
                c3333LrN.A01 = n5fA01;
                c3333LrN.A02 = c6403NEb;
                c3333LrN.A00 = hq9;
                c3333LrN.A03 = z3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3333LrN;
            }
        }
        return null;
    }
}
