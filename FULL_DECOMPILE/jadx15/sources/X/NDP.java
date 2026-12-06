package X;

import android.content.Context;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDP implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        18m.A1C(interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        C6404NEc c6404NEc = null;
        if (interfaceC6721NSp instanceof if8) {
            if8 if8Var = (if8) interfaceC6721NSp;
            if (c4837McT != null && (c6403NEb = c4837McT.A05) != null) {
                String str = if8Var.A00.A00;
                MGV mgv = c6403NEb.A0A;
                boolean z = c6403NEb.A1N;
                Iterator itA0i = Fv9.A0i(C6404NEc.class, c5309Mm7);
                while (itA0i.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                    5wd r0 = Fv3.A15(entryA1A);
                    Object value = entryA1A.getValue();
                    if (Fv4.A1b(C6404NEc.class, r0)) {
                        c6404NEc = (C6404NEc) (value instanceof C6404NEc ? value : null);
                        break;
                    }
                }
                csz.A0g(mgv);
                C3036Lma c3036Lma = new C3036Lma();
                c3036Lma.A04 = str;
                c3036Lma.A02 = c6403NEb;
                c3036Lma.A01 = interfaceC6707NSb;
                c3036Lma.A03 = mgv;
                c3036Lma.A05 = z;
                c3036Lma.A00 = c6404NEc;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3036Lma;
            }
        }
        return null;
    }
}
