package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LkU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2906LkU extends 1NX {
    public 1Jx A00;
    public LDB A01;
    public Function1 A02;
    public fum A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r81) throws 0S4 {
        csz.A0q(r81, 0);
        r81.A09(421934853, 0);
        try {
            C4765MbI c4765MbI = (C4765MbI) 4a9.A01(r81, this.A01.A07);
            r81.A07();
            int iA06 = AbstractC5346Mmq.A06(r81, MGY.A3K, null);
            20X r3 = 1Rt.A02;
            1Rt r70 = 20Y.A0G(2H1.A00(r3), iA06);
            ArrayList arrayListA0z = 001.A0z();
            1Jx r0 = this.A00;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            1Rt r27 = 2QL.A0Q(r3, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            long jA07 = ANS.A07();
            6C6 r22 = 8et.A0U;
            1PS r12 = r81.A0D;
            04s r1 = r12.A03.A01;
            XTE xte = r1.A06;
            boolean z = r1.A0O;
            boolean z2 = r1.A0g;
            Integer num = 0Rv.A00;
            8ek r2 = Fv3.A0b(r12);
            String strA0I = 2ZT.A0I(r2, 2132039791);
            MGV mgv = MGV.A0b;
            MGY mgy = MGY.A2d;
            1QN r51 = 1QN.A01;
            long jA0J = 2J6.A0J();
            long jA0G = 2J6.A0G();
            1Rt r50 = 2H1.A0a(Fv6.A0Z(r3, 1S9.A06(jA0G), jA0J), 1S9.A06(jA0J), Fv5.A0l());
            1RT r53 = 1RT.A03;
            GqK gqK = GqK.A00;
            8ek.A02(new C3489Ltt(null, null, r50, r51, null, r53, mgy, mgv, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false), r2, "heading");
            String strA0I2 = 2ZT.A0I(r2, 2132039792);
            8ek.A02(new C3489Ltt(null, null, Fv6.A0M(Fv9.A0N(r3, jA0G), jA0G), r51, null, r53, MGY.A2p, MGV.A05, gqK, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false), r2, "subtitle");
            List list = c4765MbI.A00;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                MO0 mo0 = (MO0) obj;
                String strA0b = 0SF.A0b("topic_", mo0.A00.A02);
                Function1 function1 = this.A02;
                boolean zA1S = ANS.A1S(i, 18k.A0C(list));
                csz.A0o(function1);
                C2826LjC c2826LjC = new C2826LjC();
                c2826LjC.A00 = mo0;
                c2826LjC.A01 = function1;
                c2826LjC.A02 = zA1S;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                8ek.A02(c2826LjC, r2, strA0b);
                i = i2;
            }
            8ek.A02(new 2IP(Fv5.A0U(r3, 80), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r2, "spacer");
            1Rt r4 = Fv6.A0h(r3, AbstractC1601L6u.A0i(new 8er(r22, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r27, (2rI) null, (5pK) null, 9Pv.A0A(r12, xte, AbstractC1600L6t.A08(r12.A0E, 1, jA07), z, z2), r2.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false), arrayListA0z, jA0G), 1S9.A06(jA0G), jA0J);
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I3 = 2ZT.A0I(r81, 2132039767);
            Integer num2 = 0Rv.A01;
            boolean z3 = !c4765MbI.A01;
            C6568NMq c6568NMqA01 = C6568NMq.A01(c4765MbI, this, 68);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z2.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I3, num2, num, num2, numA0w, numA0w, c6568NMqA01, z3, false));
            arrayListA0z.add(new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r70, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r81.A07();
            throw th;
        }
    }
}
