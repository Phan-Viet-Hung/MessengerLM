package X;

import com.meta.metaai.task.topicsubscriptions.viewmodel.TopicSubscriptionsViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LmY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3034LmY extends 1NX {
    public 1Jx A00;
    public TopicSubscriptionsViewModel A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;
    public Function1 A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r83) throws 0S4 {
        csz.A0q(r83, 0);
        r83.A09(1740828585, 0);
        try {
            C5247MkX c5247MkX = (C5247MkX) 4a9.A01(r83, this.A01.A07);
            r83.A07();
            r83.A09(1740828586, 0);
            Function1 function1A0r = Fv4.A0r(r83, C6615NOm.A04(c5247MkX, this, 157));
            r83.A09(1740828587, 0);
            Function0 function0A11 = Fv3.A11(r83, C6562NMk.A04(this, 156));
            r83.A09(1740828588, 0);
            List list = c5247MkX.A05;
            List listA15 = Fv6.A15(r83, C6562NMk.A04(c5247MkX, 155), new Object[]{list});
            r83.A09(1740828589, 0);
            List listA16 = Fv6.A15(r83, C6562NMk.A04(c5247MkX, 157), new Object[]{list});
            int iA06 = AbstractC5346Mmq.A06(r83, MGY.A3K, null);
            20X r7 = 1Rt.A02;
            1Rt r72 = 20Y.A0G(2H1.A00(r7), iA06);
            ArrayList arrayListA0z = 001.A0z();
            1Jx r0 = this.A00;
            if (r0 != null) {
                arrayListA0z.add(r0);
            }
            1Rt r29 = 2QL.A0Q(r7, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            long jA07 = ANS.A07();
            6C6 r24 = 8et.A0U;
            1PS r14 = r83.A0D;
            04s r1 = r14.A03.A01;
            XTE xte = r1.A06;
            boolean z = r1.A0O;
            boolean z2 = r1.A0g;
            Integer num = 0Rv.A00;
            8ek r2 = Fv3.A0b(r14);
            String strA0I = 2ZT.A0I(r2, 2132039794);
            MGV mgv = MGV.A0b;
            MGY mgy = MGY.A2d;
            1QN r53 = 1QN.A01;
            long jA0J = 2J6.A0J();
            long jA08 = 2J6.A08();
            long jA0G = 2J6.A0G();
            1Rt r52 = 2H1.A0a(Fv6.A0h(r7, 1S9.A06(jA0G), 1S9.A06(jA0J), jA08), 1S9.A06(jA0J), Fv5.A0l());
            1RT r55 = 1RT.A03;
            GqK gqK = GqK.A00;
            8ek.A02(new C3489Ltt(null, null, r52, r53, null, r55, mgy, mgv, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false), r2, "heading");
            String strA0I2 = 2ZT.A0I(r2, 2132039795);
            MGV mgv2 = MGV.A05;
            MGY mgy2 = MGY.A2p;
            8ek.A02(new C3489Ltt(null, null, Fv6.A0M(Fv9.A0N(r7, jA0G), jA0G), r53, null, r55, mgy2, mgv2, gqK, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false), r2, "subtitle");
            csz.A0q(function0A11, 0);
            C2650LgM c2650LgM = new C2650LgM();
            c2650LgM.A00 = function0A11;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c2650LgM, r2, "create_custom");
            String strA0I3 = 2ZT.A0I(r2, 2132039799);
            MGV mgv3 = MGV.A03;
            1Rt r54 = Fv6.A0c(Fv6.A0e(r7, 1S9.A06(jA0G), jA0G), 1S9.A06(jA0G), jA0G);
            1QN r56 = 1QN.A07;
            8ek.A02(new C3489Ltt(null, null, r54, r56, null, r55, mgy2, mgv3, gqK, strA0I3, null, null, null, null, null, 0, 0, 0, false, false, false, false), r2, "inferred_header");
            if (listA15.isEmpty() && c5247MkX.A0B) {
                int i = 1;
                do {
                    String strA0V = 0SF.A0V("inferred_shimmer_", i);
                    C3215LpT c3215LpT = new C3215LpT();
                    c3215LpT.A00 = i;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    8ek.A02(c3215LpT, r2, strA0V);
                    i++;
                } while (i < 4);
            } else {
                int i2 = 0;
                for (Object obj : listA15) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C4821McD c4821McD = (C4821McD) obj;
                    String str = c4821McD.A02;
                    String strA0b = 0SF.A0b("inferred_", str);
                    boolean zContains = c5247MkX.A07.contains(str);
                    boolean zA1S = ANS.A1S(i2, 18k.A0C(listA15));
                    csz.A0f(function1A0r);
                    C2908LkW c2908LkW = new C2908LkW();
                    c2908LkW.A00 = c4821McD;
                    c2908LkW.A02 = zContains;
                    c2908LkW.A01 = function1A0r;
                    c2908LkW.A03 = zA1S;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    8ek.A02(c2908LkW, r2, strA0b);
                    i2 = i3;
                }
            }
            8ek.A02(new C3489Ltt(null, null, 2H1.A0a(Fv6.A0h(r7, 1S9.A06(jA0G), 1S9.A06(2J6.A0K()), jA0G), 1S9.A06(jA0G), Fv5.A0u()), r56, null, r55, mgy2, mgv3, gqK, 2ZT.A0I(r2, 2132039800), null, null, null, null, null, 0, 0, 0, false, false, false, false), r2, "trending_header");
            if (listA16.isEmpty() && c5247MkX.A0C) {
                int i4 = 1;
                do {
                    String strA0V2 = 0SF.A0V("trending_shimmer_", i4);
                    C3215LpT c3215LpT2 = new C3215LpT();
                    c3215LpT2.A00 = i4 + 3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    8ek.A02(c3215LpT2, r2, strA0V2);
                    i4++;
                } while (i4 < 4);
            } else {
                int i5 = 0;
                for (Object obj2 : listA16) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C4821McD c4821McD2 = (C4821McD) obj2;
                    String str2 = c4821McD2.A02;
                    String strA0b2 = 0SF.A0b("trending_", str2);
                    boolean zContains2 = c5247MkX.A07.contains(str2);
                    boolean zA1S2 = ANS.A1S(i5, 18k.A0C(listA16));
                    csz.A0f(function1A0r);
                    C2908LkW c2908LkW2 = new C2908LkW();
                    c2908LkW2.A00 = c4821McD2;
                    c2908LkW2.A02 = zContains2;
                    c2908LkW2.A01 = function1A0r;
                    c2908LkW2.A03 = zA1S2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    8ek.A02(c2908LkW2, r2, strA0b2);
                    i5 = i6;
                }
            }
            8ek.A02(new 2IP(Fv5.A0U(r7, 80), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r2, "spacer");
            1Rt r17 = Fv6.A0e(r7, AbstractC1601L6u.A0i(new 8er(r24, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r29, (2rI) null, (5pK) null, 9Pv.A0A(r14, xte, AbstractC1601L6u.A03(r14, 1, jA07), z, z2), r2.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false), arrayListA0z, jA0G), jA0G);
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I4 = 2ZT.A0I(r83, 2132039790);
            Integer num2 = 0Rv.A01;
            boolean z3 = !c5247MkX.A07.isEmpty();
            C6562NMk c6562NMkA04 = C6562NMk.A04(this, 154);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z2.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I4, num2, num, num2, numA0w, numA0w, c6562NMkA04, z3, false));
            arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r72, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r83.A07();
            throw th;
        }
    }
}
