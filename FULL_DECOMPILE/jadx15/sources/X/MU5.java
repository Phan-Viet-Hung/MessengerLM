package X;

import android.content.Context;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MU5 {
    /* JADX WARN: Code duplicated, block: B:20:0x007e A[PHI: r1
      0x007e: PHI (r1v6 boolean) = (r1v2 boolean), (r1v7 boolean) binds: [B:28:0x00fe, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0081 A[PHI: r1 r14
      0x0081: PHI (r1v3 boolean) = (r1v6 boolean), (r1v7 boolean) binds: [B:21:0x007f, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r14v1 boolean) = (r14v4 boolean), (r14v5 boolean) binds: [B:21:0x007f, B:19:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0086 A[PHI: r1 r14
      0x0086: PHI (r1v5 boolean) = (r1v3 boolean), (r1v6 boolean) binds: [B:23:0x0084, B:21:0x007f] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r14v3 boolean) = (r14v1 boolean), (r14v4 boolean) binds: [B:23:0x0084, B:21:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0081, please report this as an issue */
    public static final C3606Lvn A00(Context context, InterfaceC6707NSb interfaceC6707NSb, C4713MaP c4713MaP, Hq8 hq8, N5H n5h, C6403NEb c6403NEb, Function0 function0, Function1 function1, C5309Mm7 c5309Mm7, boolean z) {
        boolean zA1Y;
        boolean z2;
        boolean z3;
        Function0 function2;
        Function0 nmu = function0;
        csz.A0n(context);
        csz.A0k(c5309Mm7);
        Iterator itA0i = Fv9.A0i(InterfaceC7012Nbh.class, c5309Mm7);
        do {
            if (!itA0i.hasNext()) {
                break;
            }
        } while (!Fv9.A1X(InterfaceC7012Nbh.class, itA0i));
        String str = c6403NEb != null ? c6403NEb.A0M : null;
        NPP npp = new NPP(11, c4713MaP, c6403NEb, c5309Mm7, interfaceC6707NSb);
        C6615NOm c6615NOmA04 = C6615NOm.A04(context, npp, 129);
        if (function0 == null) {
            nmu = new NMU(17, context, npp, n5h, interfaceC6707NSb, c6403NEb, c5309Mm7);
        }
        boolean z4 = !AbstractC1603L6w.A1Y();
        C4812Mc4 c4812Mc4 = new C4812Mc4();
        c4812Mc4.A03 = true;
        c4812Mc4.A01 = 1;
        c4812Mc4.A04 = true;
        c4812Mc4.A00 = 1;
        c4812Mc4.A02 = z4;
        c4812Mc4.A05 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c6403NEb == null || (function2 = c6403NEb.A0X) == null) {
            zA1Y = AbstractC1603L6w.A1Y();
            if (c6403NEb == null) {
                z2 = false;
                if (c6403NEb != null) {
                    if (c6403NEb.A16) {
                    }
                }
                C6568NMq c6568NMq = new C6568NMq(23, nmu);
                C6568NMq c6568NMq2 = new C6568NMq(24, nmu);
                L81 l81A0K = L81.A0K(c6403NEb, interfaceC6707NSb, 65);
                C6564NMm c6564NMmA05 = C6564NMm.A05(151);
                C6564NMm c6564NMmA06 = C6564NMm.A05(152);
                C6564NMm c6564NMmA07 = C6564NMm.A05(153);
                C6564NMm c6564NMmA08 = C6564NMm.A05(154);
                C6564NMm c6564NMmA09 = C6564NMm.A05(155);
                C3606Lvn c3606Lvn = new C3606Lvn();
                c3606Lvn.A02 = n5h;
                c3606Lvn.A0D = c6615NOmA04;
                c3606Lvn.A07 = c6568NMq;
                c3606Lvn.A08 = c6568NMq2;
                c3606Lvn.A0E = l81A0K;
                c3606Lvn.A03 = c4812Mc4;
                c3606Lvn.A01 = hq8;
                c3606Lvn.A00 = c4713MaP;
                c3606Lvn.A04 = str;
                c3606Lvn.A0K = zA1Y;
                c3606Lvn.A0L = true;
                c3606Lvn.A09 = c6564NMmA05;
                c3606Lvn.A06 = c6564NMmA06;
                c3606Lvn.A0F = true;
                c3606Lvn.A0C = function1;
                c3606Lvn.A0J = true;
                c3606Lvn.A05 = c6564NMmA07;
                c3606Lvn.A0A = c6564NMmA08;
                c3606Lvn.A0B = c6564NMmA09;
                c3606Lvn.A0I = z2;
                c3606Lvn.A0G = z;
                c3606Lvn.A0H = z3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3606Lvn;
            }
            C6568NMq c6568NMq3 = new C6568NMq(23, nmu);
            C6568NMq c6568NMq4 = new C6568NMq(24, nmu);
            L81 l81A0K2 = L81.A0K(c6403NEb, interfaceC6707NSb, 65);
            C6564NMm c6564NMmA010 = C6564NMm.A05(151);
            C6564NMm c6564NMmA011 = C6564NMm.A05(152);
            C6564NMm c6564NMmA012 = C6564NMm.A05(153);
            C6564NMm c6564NMmA013 = C6564NMm.A05(154);
            C6564NMm c6564NMmA014 = C6564NMm.A05(155);
            C3606Lvn c3606Lvn2 = new C3606Lvn();
            c3606Lvn2.A02 = n5h;
            c3606Lvn2.A0D = c6615NOmA04;
            c3606Lvn2.A07 = c6568NMq3;
            c3606Lvn2.A08 = c6568NMq4;
            c3606Lvn2.A0E = l81A0K2;
            c3606Lvn2.A03 = c4812Mc4;
            c3606Lvn2.A01 = hq8;
            c3606Lvn2.A00 = c4713MaP;
            c3606Lvn2.A04 = str;
            c3606Lvn2.A0K = zA1Y;
            c3606Lvn2.A0L = true;
            c3606Lvn2.A09 = c6564NMmA010;
            c3606Lvn2.A06 = c6564NMmA011;
            c3606Lvn2.A0F = true;
            c3606Lvn2.A0C = function1;
            c3606Lvn2.A0J = true;
            c3606Lvn2.A05 = c6564NMmA012;
            c3606Lvn2.A0A = c6564NMmA013;
            c3606Lvn2.A0B = c6564NMmA014;
            c3606Lvn2.A0I = z2;
            c3606Lvn2.A0G = z;
            c3606Lvn2.A0H = z3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3606Lvn2;
        }
        zA1Y = 18m.A1b(function2);
        z2 = true;
        if (!c6403NEb.A0y) {
            z2 = false;
            if (c6403NEb != null) {
                z3 = c6403NEb.A16;
            }
        } else {
            if (c6403NEb.A16) {
            }
        }
        C6568NMq c6568NMq5 = new C6568NMq(23, nmu);
        C6568NMq c6568NMq6 = new C6568NMq(24, nmu);
        L81 l81A0K3 = L81.A0K(c6403NEb, interfaceC6707NSb, 65);
        C6564NMm c6564NMmA015 = C6564NMm.A05(151);
        C6564NMm c6564NMmA016 = C6564NMm.A05(152);
        C6564NMm c6564NMmA017 = C6564NMm.A05(153);
        C6564NMm c6564NMmA018 = C6564NMm.A05(154);
        C6564NMm c6564NMmA019 = C6564NMm.A05(155);
        C3606Lvn c3606Lvn3 = new C3606Lvn();
        c3606Lvn3.A02 = n5h;
        c3606Lvn3.A0D = c6615NOmA04;
        c3606Lvn3.A07 = c6568NMq5;
        c3606Lvn3.A08 = c6568NMq6;
        c3606Lvn3.A0E = l81A0K3;
        c3606Lvn3.A03 = c4812Mc4;
        c3606Lvn3.A01 = hq8;
        c3606Lvn3.A00 = c4713MaP;
        c3606Lvn3.A04 = str;
        c3606Lvn3.A0K = zA1Y;
        c3606Lvn3.A0L = true;
        c3606Lvn3.A09 = c6564NMmA015;
        c3606Lvn3.A06 = c6564NMmA016;
        c3606Lvn3.A0F = true;
        c3606Lvn3.A0C = function1;
        c3606Lvn3.A0J = true;
        c3606Lvn3.A05 = c6564NMmA017;
        c3606Lvn3.A0A = c6564NMmA018;
        c3606Lvn3.A0B = c6564NMmA019;
        c3606Lvn3.A0I = z2;
        c3606Lvn3.A0G = z;
        c3606Lvn3.A0H = z3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3606Lvn3;
    }
}
