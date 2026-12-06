package X;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND3 implements InterfaceC6720NSo {
    /* JADX WARN: Code duplicated, block: B:13:0x0023 A[PHI: r1
      0x0023: PHI (r1v8 boolean) = (r1v6 boolean), (r1v5 boolean) binds: [B:18:0x0037, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075 A[PHI: r3
      0x0075: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:39:0x0073, B:37:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        Hf7 hf7;
        boolean z;
        C4713MaP c4713MaP;
        java.util.Map mapA0N;
        1NX r10;
        String str;
        csz.A0n(context);
        7Bs.A17(1, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        if (!(interfaceC6721NSp instanceof C6413NEl)) {
            return null;
        }
        C6413NEl c6413NEl = (C6413NEl) interfaceC6721NSp;
        if (c4837McT != null) {
            c6403NEb = c4837McT.A05;
        } else {
            c4837McT = null;
            c6403NEb = null;
        }
        N6E n6e = c6413NEl.A00;
        if (n6e.A04 == 0Rv.A01) {
            boolean z2 = true;
            if (c6403NEb == null || !c6403NEb.A11) {
                z2 = false;
                str = c6403NEb != null ? c6403NEb.A0J : null;
            }
            C3586LvT c3586LvT = new C3586LvT();
            c3586LvT.A00 = n6e;
            c3586LvT.A02 = c5309Mm7;
            c3586LvT.A03 = z2;
            c3586LvT.A01 = str;
            r10 = c3586LvT;
        } else {
            Iterator itA0i = Fv9.A0i(Hf7.class, c5309Mm7);
            while (true) {
                if (!itA0i.hasNext()) {
                    hf7 = null;
                    break;
                }
                java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                5wd r0 = Fv3.A15(entryA1A);
                Object value = entryA1A.getValue();
                if (Fv4.A1b(Hf7.class, r0)) {
                    if (!(value instanceof Hf7)) {
                        value = null;
                    }
                    hf7 = (Hf7) value;
                    break;
                }
            }
            boolean z3 = c6403NEb != null ? c6403NEb.A0t : false;
            int i = c4837McT != null ? c4837McT.A02 : 0;
            Function1 function1 = c6403NEb != null ? c6403NEb.A0a : null;
            if (c4837McT != null) {
                z = true;
                if (c4837McT.A08) {
                    z = false;
                    c4713MaP = c4837McT != null ? c4837McT.A03 : null;
                }
            } else {
                z = false;
                if (c4837McT != null) {
                }
            }
            if (c6403NEb == null || (mapA0N = c6403NEb.A0V) == null) {
                mapA0N = 4NS.A0N();
            }
            Set set = C3459LtP.A0D;
            csz.A0d(mapA0N);
            C3459LtP c3459LtP = new C3459LtP();
            c3459LtP.A04 = n6e;
            c3459LtP.A02 = interfaceC6707NSb;
            c3459LtP.A01 = hf7;
            c3459LtP.A09 = z3;
            c3459LtP.A00 = i;
            c3459LtP.A08 = function1;
            c3459LtP.A0A = z;
            c3459LtP.A05 = null;
            c3459LtP.A06 = null;
            c3459LtP.A03 = c4713MaP;
            c3459LtP.A07 = mapA0N;
            r10 = c3459LtP;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r10;
    }
}
