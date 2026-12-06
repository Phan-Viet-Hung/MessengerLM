package X;

import android.content.Context;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDG implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        18m.A1C(interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Hf7 hf7 = null;
        if (interfaceC6721NSp instanceof iez) {
            iez iezVar = (iez) interfaceC6721NSp;
            if (18k.A1Y(1B2.A09(), 36319677975772184L) && c4837McT != null && (c6403NEb = c4837McT.A05) != null) {
                Iterator itA0i = Fv9.A0i(Hf7.class, c5309Mm7);
                while (itA0i.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                    5wd r0 = Fv3.A15(entryA1A);
                    Object value = entryA1A.getValue();
                    if (Fv4.A1b(Hf7.class, r0)) {
                        hf7 = (Hf7) (value instanceof Hf7 ? value : null);
                        break;
                    }
                }
                C6180N5k c6180N5k = iezVar.A00;
                18m.A1B(c6180N5k, c6403NEb, c5309Mm7);
                C2974Lla c2974Lla = new C2974Lla();
                c2974Lla.A03 = c6180N5k;
                c2974Lla.A02 = c6403NEb;
                c2974Lla.A01 = interfaceC6707NSb;
                c2974Lla.A04 = c5309Mm7;
                c2974Lla.A00 = hf7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2974Lla;
            }
        }
        return null;
    }
}
