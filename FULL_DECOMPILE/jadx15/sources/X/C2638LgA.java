package X;

import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LgA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2638LgA extends 1NX {
    public LDL A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r43) throws 0Up {
        Object c3200LpE;
        csz.A0q(r43, 0);
        r43.A09(1622319631, 0);
        try {
            LDL ldl = this.A00;
            C5141Mhg c5141Mhg = (C5141Mhg) 4a9.A01(r43, ldl.A07);
            20X r8 = Fv3.A0R(r43);
            1Rt r32 = 2H1.A0U(2H1.A02(r8), Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            String str = c5141Mhg.A05;
            if (str != null && str.length() > 0) {
                1Rt r12 = Fv6.A0S(r8, 2J6.A08());
                MGV mgv = MGV.A0e;
                arrayListA0z.add(new C3489Ltt(null, null, r12, 1QN.A04, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            }
            InterfaceC6682NRc interfaceC6682NRc = c5141Mhg.A02;
            if (interfaceC6682NRc instanceof C6155N4i) {
                C4855Mcm c4855Mcm = ((C6155N4i) interfaceC6682NRc).A03;
                InterfaceC6707NSb interfaceC6707NSb = ldl.A02;
                NIY niyA13 = AbstractC1600L6t.A13(ldl, 103);
                C6570NMs c6570NMsA00 = C6570NMs.A00(interfaceC6682NRc, this, 134);
                C4733Mal c4733Mal = c5141Mhg.A03;
                csz.A0f(interfaceC6707NSb);
                C2969LlV c2969LlV = new C2969LlV();
                c2969LlV.A04 = c4855Mcm;
                c2969LlV.A00 = interfaceC6707NSb;
                c2969LlV.A03 = niyA13;
                c2969LlV.A02 = c6570NMsA00;
                c2969LlV.A01 = c4733Mal;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3200LpE = c2969LlV;
            } else if (interfaceC6682NRc instanceof C6157N4k) {
                c3200LpE = new C3496Lu0();
            } else {
                if (!(interfaceC6682NRc instanceof C6156N4j)) {
                    throw 18k.A1A();
                }
                c3200LpE = new C3200LpE();
            }
            arrayListA0z.add(c3200LpE);
            return new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r43.A07();
            throw th;
        }
    }
}
