package X;

import android.content.Context;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDL implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        18m.A1C(interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        Hq8 hq8 = null;
        if (interfaceC6721NSp instanceof if2) {
            if2 if2Var = (if2) interfaceC6721NSp;
            if (c4837McT != null && (c6403NEb = c4837McT.A05) != null) {
                N6C n6c = if2Var.A00;
                C4740Mas c4740Mas = n6c.A02;
                InterfaceC6704NRy interfaceC6704NRy = c4740Mas != null ? c4740Mas.A00 : null;
                NEU neu = interfaceC6704NRy instanceof NEU ? (NEU) interfaceC6704NRy : null;
                String str = n6c.A01;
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
                MGV mgv = c6403NEb.A09;
                if (mgv == null) {
                    mgv = C3437Lt3.A0A;
                }
                NTK ntk = c4837McT.A07;
                boolean z = n6c.A03;
                C5135MhZ c5135MhZ = C3437Lt3.A0C;
                csz.A0f(mgv);
                C3437Lt3 c3437Lt3 = new C3437Lt3();
                c3437Lt3.A04 = str;
                c3437Lt3.A01 = hq8;
                c3437Lt3.A03 = mgv;
                c3437Lt3.A06 = c5309Mm7;
                c3437Lt3.A05 = neu;
                c3437Lt3.A00 = interfaceC6707NSb;
                c3437Lt3.A02 = c6403NEb;
                c3437Lt3.A07 = ntk;
                c3437Lt3.A08 = z;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3437Lt3;
            }
        }
        return null;
    }
}
