package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3024LmO extends 1NX {
    public C6403NEb A00;
    public C4824McG A01;
    public Function1 A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    public 1Jx render(2Gk r77) {
        boolean z;
        csz.A0q(r77, 0);
        C4824McG c4824McG = this.A01;
        String str = c4824McG.A00;
        if (str != null && this.A03 != null) {
            z = AbstractC4994Mf3.A00(str);
        }
        r77.A09(1794960905, 0);
        try {
            Function1 function1A02 = C6612NOj.A02(r77, this, 27);
            20X r3 = 1Rt.A02;
            1Rt r4 = 2H1.A02(r3);
            long jA09 = 2J6.A09();
            1Rt r66 = 20Y.A0X(2H1.A0V(r4, 1S9.A06(jA09)), function1A02, z);
            ArrayList arrayListA0z = 001.A0z();
            1Rt r48 = 2H1.A02(r3);
            2JS r53 = 2JS.A04;
            ArrayList arrayListA0z2 = 001.A0z();
            String str2 = c4824McG.A06;
            boolean z2 = this.A04;
            MGV mgv = z2 ? MGV.A0e : MGV.A03;
            MGY mgy = MGY.A2d;
            Float fA0d = 7Bs.A0d();
            1Rt r20 = 2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null);
            1QN r21 = 1QN.A07;
            1RT r23 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z2.add(new C3489Ltt(null, null, r20, r21, null, r23, mgy, mgv, gqK, str2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            String str3 = c4824McG.A05;
            MGV mgv2 = z2 ? MGV.A02 : MGV.A03;
            Float fValueOf = Float.valueOf(0.0f);
            1Rt r5 = 2QL.A0Q(r3, (1S9) null, (Float) null, fValueOf, (Float) null);
            long jA0E = 2J6.A0E();
            arrayListA0z2.add(new C3489Ltt(null, null, Fv6.A0T(r5, jA0E), r21, null, r23, mgy, mgv2, gqK, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r53, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            String str4 = c4824McG.A03;
            if (str4 != null || c4824McG.A02 != null) {
                1Rt r55 = 2H1.A02(r3);
                ArrayList arrayListA0z3 = 001.A0z();
                if (str4 == null) {
                    str4 = "";
                }
                MGV mgv3 = MGV.A02;
                MGY mgy2 = MGY.A2p;
                arrayListA0z3.add(new C3489Ltt(null, null, 2QL.A0Q(r3, (1S9) null, fA0d, (Float) null, (Float) null), r21, null, r23, mgy2, mgv3, gqK, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                String str5 = c4824McG.A02;
                arrayListA0z3.add(new C3489Ltt(null, null, Fv6.A0T(2QL.A0Q(r3, (1S9) null, (Float) null, fValueOf, (Float) null), jA0E), r21, null, r23, mgy2, mgv3, gqK, str5 != null ? str5 : "", null, null, null, null, null, 1, 0, 0, false, false, false, false));
                arrayListA0z.add(new 2JV(r55, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r53, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            String str6 = c4824McG.A04;
            if (str6 != null) {
                arrayListA0z.add(new 2IP(2H1.A09(r3, 2J6.A07()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                arrayListA0z.add(new C3489Ltt(null, null, null, r21, null, r23, MGY.A2p, MGV.A05, gqK, str6, null, null, null, null, null, 2, 0, 0, false, false, false, false));
            }
            String str7 = c4824McG.A01;
            if (this.A05 && str7 != null) {
                arrayListA0z.add(new 2IP(2H1.A09(r3, jA09), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                arrayListA0z.add(new Ga0(r3, AbstractC5346Mmq.A06(r77, MGY.A1N, this.A00.A0S), 2J6.A0d(1)));
                arrayListA0z.add(new 2IP(2H1.A09(r3, jA09), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                arrayListA0z.add(new C3489Ltt(null, null, null, r21, null, r23, MGY.A2p, MGV.A02, gqK, str7, null, null, null, null, null, 2, 0, 0, false, false, false, false));
            }
            List list = c4824McG.A07;
            if (!list.isEmpty()) {
                arrayListA0z.add(new 2IP(2H1.A09(r3, jA09), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                C6403NEb c6403NEb = this.A00;
                Function1 function1 = this.A02;
                1Rt r6 = 2H1.A02(r3);
                csz.A0q(c6403NEb, 1);
                GWO gwo = new GWO();
                gwo.A02 = list;
                gwo.A01 = c6403NEb;
                gwo.A03 = function1;
                gwo.A00 = r6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(gwo);
            }
            return new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r77.A07();
            throw th;
        }
    }
}
