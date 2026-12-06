package X;

import android.content.Context;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6368NCs implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        csz.A0n(context);
        7Bs.A17(1, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Hq8 hq8 = null;
        if (interfaceC6721NSp instanceof C6410NEi) {
            C6410NEi c6410NEi = (C6410NEi) interfaceC6721NSp;
            if (c4837McT != null && (c6403NEb = c4837McT.A05) != null) {
                3Bf r11 = Dhh.A0z(true);
                N52 n52 = new N52(r11, 4);
                N65 n65 = c6410NEi.A00;
                csz.A0f(n65);
                C6555NMd c6555NMd = new C6555NMd(4, n65, context, c6403NEb, interfaceC6707NSb, r11, c5309Mm7, n52);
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
                csz.A0n(n65);
                C2973LlZ c2973LlZ = new C2973LlZ();
                c2973LlZ.A02 = n65;
                c2973LlZ.A01 = c6403NEb;
                c2973LlZ.A03 = c6555NMd;
                c2973LlZ.A04 = r11;
                c2973LlZ.A00 = hq8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2973LlZ;
            }
        }
        return null;
    }
}
