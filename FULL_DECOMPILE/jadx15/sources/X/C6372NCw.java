package X;

import android.content.Context;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6372NCw implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        Fv7.A1X(context, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Hq8 hq8 = null;
        if (interfaceC6721NSp instanceof iej) {
            iej iejVar = (iej) interfaceC6721NSp;
            if (c4837McT == null || (c6403NEb = c4837McT.A05) == null) {
                c6403NEb = new C6403NEb(null, -1, -1, false, false, false, false, false, false, false, false, false, false, false);
            }
            if (c6403NEb.A0j != MGN.A06) {
                C6174N5e c6174N5e = iejVar.A00;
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
                C6615NOm c6615NOmA04 = C6615NOm.A04(context, c5309Mm7, 112);
                C6605NOc c6605NOc = new C6605NOc(14, context, c5309Mm7, interfaceC6707NSb);
                FxY fxY = new FxY(context, c5309Mm7, 23);
                csz.A0o(c6174N5e);
                C3408Lsa c3408Lsa = new C3408Lsa();
                c3408Lsa.A00 = interfaceC6707NSb;
                c3408Lsa.A03 = c6174N5e;
                c3408Lsa.A02 = c6403NEb;
                c3408Lsa.A01 = hq8;
                c3408Lsa.A05 = c6615NOmA04;
                c3408Lsa.A06 = c6605NOc;
                c3408Lsa.A04 = fxY;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3408Lsa;
            }
        }
        return null;
    }
}
