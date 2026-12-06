package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lgc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2666Lgc extends 1NX {
    public InterfaceC6707NSb A00;
    public Function0 A01;

    public 1Jx render(2Gk r53) {
        csz.A0q(r53, 0);
        r53.A09(-817753632, 0);
        try {
            2Vu r4 = 2Vk.A01(r53, new Hib(this, 47), 1OA.A00);
            if (!Fv8.A1W(r53, r4)) {
                return null;
            }
            20X r3 = 1Rt.A02;
            1Rt r5 = AbstractC5346Mmq.A0H(r53, 2H1.A02(Fv5.A0O(r3)), MGY.A08, null);
            long jA0G = 2J6.A0G();
            1Rt r42 = 2QR.A07(Fv6.A0a(Fv6.A0X(r5, jA0G), 1S9.A06(jA0G), jA0G), new FzH(this, 150), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            2JR r37 = 2JR.A08;
            ArrayList arrayListA0z2 = 001.A0z();
            ArrayList arrayListA0z3 = 001.A0z();
            1Rt r17 = 2Jv.A02(20Y.A0f(r3, true));
            MGY mgy = MGY.A2d;
            MGV mgv = MGV.A0d;
            String strA0I = 2ZT.A0I(r53, 2132029894);
            1QN r18 = 1QN.A07;
            1RT r20 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z3.add(new C3489Ltt(null, null, r17, r18, null, r20, mgy, mgv, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z3.add(new C3489Ltt(null, null, 2Jv.A02(20Y.A0f(r3, true)), r18, null, r20, mgy, MGV.A0A, gqK, 2ZT.A0I(r53, 2132029897), null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z2.add(new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            7HS r19 = 7HS.A10;
            int iA06 = AbstractC5346Mmq.A06(r53, mgy, null);
            int iA07 = AbstractC5346Mmq.A06(r53, MGY.A2j, null);
            String strA0I2 = 2ZT.A0I(r53, 2132029909);
            Float fValueOf = Float.valueOf(0.0f);
            arrayListA0z2.add(new Gad(Fv4.A0V(2H1.A0W(Fv4.A0S(2QL.A0Q(r3, (1S9) null, fValueOf, fValueOf, (Float) null), 2J6.A0K()), Fv5.A0t()), r53, 2132029909), r19, Integer.valueOf(iA07), Integer.valueOf(iA06), strA0I2, new FzH(r4, 151), 18, 1, true));
            arrayListA0z.add(new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r37, (5tT) null, (String) null, arrayListA0z2, false));
            String strA0I3 = 2ZT.A0I(r53, 2132029896);
            Integer num = 0Rv.A01;
            Integer num2 = 0Rv.A0N;
            G08 g08 = new G08(r4, this, 100);
            1Rt r13 = new 1Rt((1Rt) null, (1Rx) null).A00(2Jv.A07(r3, 2ZT.A0I(r53, 2132029895)));
            1Rt r14 = Fv4.A0V(2H1.A02(r3), r53, 2132029895);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z.add(new C3485Ltp(r13, r14, null, null, mgy, null, null, null, strA0I3, num, num2, num, numA0w, numA0w, g08, true, false));
            return new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r53.A07();
            throw th;
        }
    }
}
