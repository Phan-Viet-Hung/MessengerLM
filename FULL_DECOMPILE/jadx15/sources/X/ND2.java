package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ND2 implements InterfaceC6720NSo {
    /* JADX WARN: Code duplicated, block: B:11:0x0017 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x001b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x001d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    /* JADX WARN: Code duplicated, block: B:22:0x002b  */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x001d, please report this as an issue */
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        C6403NEb c6403NEb;
        MGN mgn;
        boolean z;
        java.util.Map mapA0N;
        7Bs.A17(1, interfaceC6707NSb, interfaceC6721NSp, c5309Mm7);
        if (!(interfaceC6721NSp instanceof C6412NEk)) {
            return null;
        }
        C6412NEk c6412NEk = (C6412NEk) interfaceC6721NSp;
        if (c4837McT != null) {
            c6403NEb = c4837McT.A05;
            if (c6403NEb != null) {
                mgn = c6403NEb.A0j;
            }
            if (mgn == MGN.A06) {
                return null;
            }
            if (c6403NEb != null) {
                z = c6403NEb.A0x;
            }
            N6I n6i = c6412NEk.A00;
            if (c6403NEb != null || (mapA0N = c6403NEb.A0V) == null) {
                mapA0N = 4NS.A0N();
            }
            long j = C3391LsJ.A0I;
            20X r0 = 1Rt.A02;
            csz.A0n(n6i);
            csz.A0g(mapA0N);
            C3391LsJ c3391LsJ = new C3391LsJ();
            c3391LsJ.A02 = n6i;
            c3391LsJ.A01 = interfaceC6707NSb;
            c3391LsJ.A04 = c5309Mm7;
            c3391LsJ.A03 = mapA0N;
            c3391LsJ.A00 = r0;
            c3391LsJ.A05 = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3391LsJ;
        }
        c6403NEb = null;
        mgn = null;
        if (mgn == MGN.A06) {
            return null;
        }
        if (c6403NEb != null) {
            if (c6403NEb.A0x) {
            }
        }
        N6I n6i2 = c6412NEk.A00;
        if (c6403NEb != null) {
            mapA0N = 4NS.A0N();
        } else {
            mapA0N = 4NS.A0N();
        }
        long j2 = C3391LsJ.A0I;
        20X r1 = 1Rt.A02;
        csz.A0n(n6i2);
        csz.A0g(mapA0N);
        C3391LsJ c3391LsJ2 = new C3391LsJ();
        c3391LsJ2.A02 = n6i2;
        c3391LsJ2.A01 = interfaceC6707NSb;
        c3391LsJ2.A04 = c5309Mm7;
        c3391LsJ2.A03 = mapA0N;
        c3391LsJ2.A00 = r1;
        c3391LsJ2.A05 = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3391LsJ2;
    }
}
