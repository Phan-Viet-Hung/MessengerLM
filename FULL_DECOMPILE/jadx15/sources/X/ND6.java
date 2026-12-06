package X;

import android.content.Context;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND6 implements InterfaceC6720NSo {
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        Hq8 hq8;
        boolean z;
        C6403NEb c6403NEb;
        C6403NEb c6403NEb2;
        Function0 function0;
        C6403NEb c6403NEb3;
        csz.A0n(context);
        7Bs.A17(1, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        C4713MaP c4713MaP = null;
        if (!(interfaceC6721NSp instanceof iem)) {
            return null;
        }
        iem iemVar = (iem) interfaceC6721NSp;
        C4837McT c4837McT2 = null;
        if (c4837McT != null) {
            c4837McT2 = c4837McT;
        }
        Iterator itA0i = Fv9.A0i(Hq8.class, c5309Mm7);
        while (true) {
            if (!itA0i.hasNext()) {
                hq8 = null;
                break;
            }
            java.util.Map.Entry entryA1A = 001.A1A(itA0i);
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
        if (c4837McT2 != null && c4837McT2.A08 && (c6403NEb3 = c4837McT2.A05) != null) {
            z = c6403NEb3.A0n;
        }
        boolean zA1Y = AbstractC1603L6w.A1Y();
        N5H n5h = iemVar.A00.A00;
        if (zA1Y) {
            if (c4837McT2 != null) {
                c6403NEb2 = c4837McT2.A05;
                function0 = c4837McT2.A06;
                c4713MaP = c4837McT2.A03;
            } else {
                c6403NEb2 = null;
                function0 = null;
            }
            return MU5.A00(context, interfaceC6707NSb, c4713MaP, hq8, n5h, c6403NEb2, function0, C6612NOj.A03(c4837McT2, 132), c5309Mm7, z);
        }
        if (c4837McT2 != null) {
            c6403NEb = c4837McT2.A05;
            c4713MaP = c4837McT2.A06;
        } else {
            c6403NEb = null;
        }
        C6564NMm c6564NMmA05 = C6564NMm.A05(149);
        C6564NMm c6564NMmA06 = C6564NMm.A05(150);
        C3555Luy c3555Luy = new C3555Luy();
        c3555Luy.A00 = interfaceC6707NSb;
        c3555Luy.A02 = n5h;
        c3555Luy.A03 = c6403NEb;
        c3555Luy.A05 = c4713MaP;
        c3555Luy.A01 = hq8;
        c3555Luy.A07 = c5309Mm7;
        c3555Luy.A06 = c6564NMmA05;
        c3555Luy.A04 = c6564NMmA06;
        c3555Luy.A08 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3555Luy;
    }
}
