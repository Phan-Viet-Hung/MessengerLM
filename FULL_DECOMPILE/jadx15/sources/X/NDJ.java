package X;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDJ implements InterfaceC6720NSo {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) throws 0S4 {
        C6403NEb c6403NEb;
        boolean z;
        18m.A1C(interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Hq8 hq8 = null;
        if (interfaceC6721NSp instanceof C6418NEq) {
            C6418NEq c6418NEq = (C6418NEq) interfaceC6721NSp;
            if (c4837McT != null && (c6403NEb = c4837McT.A05) != null) {
                N5G n5gA01 = AbstractC4955MeP.A01(c6418NEq.A00);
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
                boolean z2 = c6403NEb.A1N;
                if (c4837McT.A08) {
                    z = c6403NEb.A0n;
                }
                return new C3543Lum(interfaceC6707NSb, hq8, n5gA01, c6403NEb, c5309Mm7, z2, z);
            }
        }
        return null;
    }
}
