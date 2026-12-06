package X;

import android.content.Context;
import java.util.Iterator;
import java.util.Objects;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDB implements InterfaceC6720NSo {
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        Object obj;
        boolean z;
        1NX r1;
        int iOrdinal;
        18n.A1B(context, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        1NX r2 = null;
        r2 = null;
        r2 = null;
        if ((interfaceC6721NSp instanceof ies) && c4837McT != null && (c6403NEb = c4837McT.A05) != null) {
            N6L n6l = ((ies) interfaceC6721NSp).A00;
            Iterator itA0i = Fv9.A0i(Hq8.class, c5309Mm7);
            while (true) {
                obj = null;
                if (!itA0i.hasNext()) {
                    break;
                }
                java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                5wd r0 = Fv3.A15(entryA1A);
                Object value = entryA1A.getValue();
                if (Fv4.A1b(Hq8.class, r0)) {
                    if (!(value instanceof Hq8)) {
                        break;
                    }
                    obj = value;
                    break;
                }
            }
            csz.A0q(n6l, 0);
            if (AbstractC4960MeU.A01(n6l) != null) {
                z = 18k.A1Y(1B2.A06(), 72344158551162269L);
            }
            N6L n6lA00 = AbstractC4960MeU.A00(n6l, z);
            C6606NOd c6606NOd = new C6606NOd(20, context, interfaceC6707NSb, c5309Mm7, obj, n6lA00);
            C6568NMq c6568NMqA01 = C6568NMq.A01(obj, n6lA00, 29);
            EnumC4084MBe enumC4084MBe = n6lA00.A06;
            if (enumC4084MBe != null && ((iOrdinal = enumC4084MBe.ordinal()) == 1 || iOrdinal == 2)) {
                C3368Lrw c3368Lrw = new C3368Lrw();
                c3368Lrw.A01 = n6lA00;
                c3368Lrw.A00 = c6403NEb;
                c3368Lrw.A02 = "MetaAIPostComponentMapper";
                c3368Lrw.A04 = c6606NOd;
                c3368Lrw.A03 = c6568NMqA01;
                r1 = c3368Lrw;
            } else {
                if (c6403NEb.A0v) {
                    Objects.requireNonNull("DEFAULT");
                    throw AbstractC1603L6w.A0j("DEFAULT");
                }
                Integer num = C3390LsI.A0A;
                C6606NOd c6606NOd2 = new C6606NOd(19, context, interfaceC6707NSb, c5309Mm7, obj, n6lA00);
                C3390LsI c3390LsI = new C3390LsI();
                c3390LsI.A01 = n6lA00;
                c3390LsI.A00 = c6403NEb;
                c3390LsI.A02 = "MetaAIPostComponentMapper";
                c3390LsI.A05 = z;
                c3390LsI.A04 = c6606NOd2;
                c3390LsI.A03 = c6568NMqA01;
                r1 = c3390LsI;
            }
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r2 = r1;
        }
        return r2;
    }
}
