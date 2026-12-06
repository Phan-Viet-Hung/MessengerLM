package X;

import android.content.Context;
import com.meta.arenafoa.market.models.ArenaMarket;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lnz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3123Lnz extends 1NX {
    public long A00;
    public ML8 A01;
    public C4845Mcc A02;
    public String A03;
    public Locale A04;
    public Function0 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public Function1 A09;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:98:0x0383  */
    public 1Jx render(2Gk r84) throws 0S4 {
        boolean z;
        Object next;
        Object next2;
        int i;
        int i2;
        1Jx c3210LpO;
        boolean z2;
        ArenaMarketOutcome arenaMarketOutcome;
        csz.A0q(r84, 0);
        r84.A09(-391141151, 0);
        try {
            C4845Mcc c4845Mcc = this.A02;
            MPJ mpj = (MPJ) L7G.A01(r84, this, new Object[]{c4845Mcc}, 113);
            r84.A07();
            C4410MOl c4410MOl = c4845Mcc.A03;
            r84.A09(-391141150, 0);
            int iA00 = AbstractC5293Mln.A00(r84, MCS.ACCENT);
            r84.A09(-391141149, 0);
            int iA01 = AbstractC5293Mln.A00(r84, MCS.TEXT_PRIMARY);
            r84.A09(-391141148, 0);
            int iA02 = AbstractC5293Mln.A00(r84, MCS.BUTTON_SECONDARY_BG);
            r84.A09(-391141147, 0);
            int iA03 = AbstractC5293Mln.A00(r84, MCS.BUTTON_TERTIARY_BG);
            r84.A09(-391141146, 0);
            int iA04 = AbstractC5293Mln.A00(r84, MCS.TEXT_PLACEHOLDER);
            r84.A09(-391141145, 0);
            2Vu r41 = C6567NMp.A03(r84, 7);
            r84.A09(-391141144, 0);
            List list = mpj.A01;
            boolean z3 = c4845Mcc.A0K;
            List listA15 = Fv6.A15(r84, C1664L9f.A03(mpj, this, 112), new Object[]{list, Boolean.valueOf(z3)});
            r84.A09(-391141143, 0);
            List listA16 = Fv6.A15(r84, new C1664L9f(r41, listA15, 114), new Object[]{listA15, r41.getValue()});
            r84.A09(-391141142, 0);
            List listA17 = Fv6.A15(r84, L7G.A03(listA15, 117), new Object[]{listA15});
            r84.A09(759526286, 0);
            java.util.Map map = mpj.A03;
            List listA13 = Fv7.A13(r84, C1664L9f.A03(mpj, listA15, 109), new Object[]{listA15, map});
            if (!(listA15 instanceof Collection) || !listA15.isEmpty()) {
                Iterator it = listA15.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    List listA11 = ANR.A11(((ArenaMarketOutcome) it.next()).A0F, map);
                    if (listA11 != null && ANR.A1Y(listA11)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            r84.A09(759526287, 0);
            boolean z4 = true;
            java.util.Map map2 = (java.util.Map) 2Gp.A00(r84, new NML(iA00, mpj, iA04, iA01, 2), new Object[]{list, Integer.valueOf(iA00), Integer.valueOf(iA01), Integer.valueOf(iA04)});
            r84.A07();
            r84.A09(759526288, 0);
            java.util.Map map3 = (java.util.Map) L7G.A01(r84, mpj, new Object[]{list}, 114);
            r84.A07();
            r84.A09(759526289, 0);
            java.util.Map map4 = (java.util.Map) L7G.A01(r84, mpj, new Object[]{list}, 118);
            r84.A07();
            r84.A09(759526290, 0);
            Function1 function1A02 = C1612L7f.A02(r84, this, 44);
            r84.A09(759526291, 0);
            java.util.Map map5 = (java.util.Map) C1664L9f.A01(r84, function1A02, listA16, new Object[]{listA16, function1A02}, 111);
            r84.A07();
            r84.A09(759526292, 0);
            Function0 function0A11 = Fv3.A11(r84, C1664L9f.A03(r41, this, 113));
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((ArenaMarketOutcome) next).A05 != MBQ.WON);
            ArenaMarketOutcome arenaMarketOutcome2 = (ArenaMarketOutcome) next;
            Iterator it3 = list.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                arenaMarketOutcome = (ArenaMarketOutcome) next2;
                csz.A0q(arenaMarketOutcome, 0);
            } while (!arenaMarketOutcome.A0K);
            ArenaMarketOutcome arenaMarketOutcome3 = (ArenaMarketOutcome) next2;
            ArenaMarket arenaMarket = mpj.A00;
            String str = arenaMarket.A0N;
            if (str != null && !QJX.A19(str)) {
                z4 = false;
            }
            boolean z5 = !z4;
            r84.A09(759526293, 0);
            int iA05 = AbstractC5293Mln.A00(r84, MCS.SURFACE_PAGE);
            r84.A09(759526294, 0);
            1PX r21 = Fv7.A0Q(r84, 0.0f);
            int iA06 = Fv4.A01(r84, 64);
            r84.A09(759526295, 0);
            LEJ lej = (LEJ) 2Gp.A00(r84, L7X.A00(r21, iA06, 28), new Object[]{r21, Integer.valueOf(iA06)});
            r84.A07();
            r84.A09(759526317, 0);
            List listA14 = Fv7.A13(r84, L7G.A03(lej, 119), new Object[]{lej});
            r84.A09(759526318, 0);
            2Vw.A00(r84, L7G.A03(lej, 112), new Object[]{lej});
            r84.A07();
            r84.A09(759526319, 0);
            1Rt r9 = (1Rt) L7G.A01(r84, lej, new Object[]{lej}, 116);
            20X r6 = Fv3.A0R(r84);
            Float fA0d = 7Bs.A0d();
            1Rt r50 = 2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null);
            long jA07 = ANS.A07();
            6C6 r45 = 8et.A0U;
            1PS r0 = r84.A0D;
            04s r1 = r0.A03.A01;
            XTE xte = r1.A06;
            boolean z6 = r1.A0O;
            boolean z7 = r1.A0g;
            Integer num = 0Rv.A00;
            8ek r4 = Fv3.A0b(r0);
            ArrayList arrayListA0z = 001.A0z();
            ML8 ml8 = this.A01;
            csz.A0q(ml8, 1);
            csz.A0q(r9, 2);
            C2789Lib c2789Lib = new C2789Lib();
            c2789Lib.A02 = arenaMarket;
            c2789Lib.A01 = ml8;
            c2789Lib.A00 = r9;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2789Lib);
            1Rt r10 = 20Y.A0G(r6, iA05);
            long jA0J = 2J6.A0J();
            1Rt r72 = Fv6.A0S(r10, jA0J);
            ArrayList arrayListA0z2 = 001.A0z();
            Long l = c4845Mcc.A09;
            Long l2 = arenaMarket.A0E;
            Long l3 = arenaMarket.A0B;
            Locale locale = this.A04;
            Integer num2 = 0Rv.A04;
            csz.A0g(locale);
            C3052Lmq c3052Lmq = new C3052Lmq();
            c3052Lmq.A03 = l;
            c3052Lmq.A02 = l2;
            c3052Lmq.A01 = l3;
            c3052Lmq.A04 = locale;
            c3052Lmq.A06 = true;
            c3052Lmq.A05 = true;
            c3052Lmq.A00 = num2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c3052Lmq);
            if (z3) {
                MCH mch = arenaMarket.A05;
                String str2 = arenaMarketOutcome2 != null ? arenaMarketOutcome2.A0G : null;
                Boolean bool = arenaMarket.A07;
                String str3 = arenaMarket.A0U;
                csz.A0q(mch, 0);
                C2869Ljt c2869Ljt = new C2869Ljt();
                c2869Ljt.A00 = mch;
                c2869Ljt.A03 = str2;
                c2869Ljt.A01 = bool;
                c2869Ljt.A02 = str3;
                iA01 = AbstractC1600L6t.A0B(c2869Ljt, arrayListA0z2, iA01);
                i = 3;
                i2 = 21;
            } else {
                MDP mdp = c4845Mcc.A04;
                Long l4 = c4845Mcc.A07;
                Function1 function1 = this.A09;
                boolean z8 = c4845Mcc.A0L;
                int size = list.size();
                i = 3;
                QJa qJa = QJa.A00;
                4NT r12 = 4NS.A0N();
                csz.A0q(map3, 1);
                AbstractC1602L6v.A19(2, 4, map4, map2, mdp);
                csz.A0q(function1, 13);
                C3147LoN c3147LoN = new C3147LoN();
                c3147LoN.A02 = c4410MOl;
                c3147LoN.A08 = map3;
                c3147LoN.A09 = map4;
                c3147LoN.A01 = size;
                c3147LoN.A07 = map2;
                c3147LoN.A03 = mdp;
                c3147LoN.A04 = l4;
                c3147LoN.A05 = qJa;
                c3147LoN.A06 = r12;
                c3147LoN.A00 = 240;
                c3147LoN.A0A = function1;
                c3147LoN.A0B = z8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c3147LoN);
                i2 = 10;
            }
            arrayListA0z2.add(new 2IP(Fv6.A0K(r6, i2), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
            int iA0B = 0;
            for (Object obj : listA16) {
                int i3 = iA0B + 1;
                if (iA0B < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                ArenaMarketOutcome arenaMarketOutcome4 = (ArenaMarketOutcome) obj;
                int iA0A = 7Bt.A0A(listA17, iA0B);
                String str4 = arenaMarketOutcome4.A0F;
                QJa qJaA11 = ANR.A11(str4, map);
                if (qJaA11 == null) {
                    qJaA11 = QJa.A00;
                }
                if (this.A08 != null) {
                    z2 = z3 ? false : true;
                }
                int i4 = iA03;
                int i5 = iA01;
                if (iA0B == 0) {
                    i4 = iA02;
                    i5 = iA00;
                }
                csz.A0q(map5, 0);
                Function0 function0 = (Function0) 39C.A01(str4, map5);
                Integer numValueOf = Integer.valueOf(i4);
                Integer numValueOf2 = Integer.valueOf(i5);
                Float fValueOf = Float.valueOf(20.0f);
                String str5 = arenaMarketOutcome4.A0G;
                csz.A0q(str5, 1);
                csz.A0q(function0, 12);
                C3154LoU c3154LoU = new C3154LoU();
                c3154LoU.A03 = arenaMarketOutcome4;
                c3154LoU.A07 = str5;
                c3154LoU.A01 = iA0B;
                c3154LoU.A00 = iA0A;
                c3154LoU.A08 = qJaA11;
                c3154LoU.A0C = z;
                c3154LoU.A0B = z2;
                c3154LoU.A0A = z3;
                c3154LoU.A09 = function0;
                c3154LoU.A05 = numValueOf;
                c3154LoU.A06 = numValueOf2;
                c3154LoU.A02 = i;
                c3154LoU.A04 = fValueOf;
                iA0B = AbstractC1600L6t.A0B(c3154LoU, arrayListA0z2, i3);
            }
            if (listA15.size() > i) {
                1Rt r52 = 2H1.A0U(r6, Fv5.A0l());
                ArrayList arrayListA0z3 = 001.A0z();
                int size2 = listA15.size();
                boolean zA1X = 4HX.A1X(r41);
                csz.A0q(function0A11, 2);
                csz.A0q(listA13, 4);
                C2954LlG c2954LlG = new C2954LlG();
                c2954LlG.A00 = size2;
                c2954LlG.A04 = zA1X;
                c2954LlG.A03 = function0A11;
                c2954LlG.A01 = i;
                c2954LlG.A02 = listA13;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z3.add(c2954LlG);
                arrayListA0z2.add(new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            arrayListA0z.add(new 2IP(r72, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            8ek.A02(new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r4, "hero_and_market");
            if (arenaMarketOutcome3 != null) {
                MBQ mbq = z3 ? arenaMarketOutcome3.A05 : null;
                8ek.A02(new 2IP(2H1.A09(r6, 2J6.A0G()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r4, "position_spacing");
                if (mbq != null) {
                    c3210LpO = new C3239Lpr();
                    c3210LpO.A00 = arenaMarketOutcome3;
                    c3210LpO.A01 = mbq;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c3210LpO = new C3210LpO();
                    c3210LpO.A00 = arenaMarketOutcome3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                8ek.A02(c3210LpO, r4, "viewer_position");
            }
            8ek.A02(new 2IP(2H1.A09(r6, jA0J), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r4, "details_spacing");
            Function1 function2 = this.A06;
            String str6 = arenaMarket.A0J;
            String str7 = c4845Mcc.A0D;
            Context context = r4.A00.A0B;
            long j = this.A00;
            csz.A0q(context, 0);
            C2694Lh4 c2694Lh4 = null;
            if (l3 != null) {
                long jLongValue = l3.longValue();
                if (jLongValue > 0) {
                    Mm1 mm1 = Mm1.A00;
                    if (Mm1.A02(18l.A0A(context), Long.valueOf(jLongValue - j)) != null && mm1.A04(context, j, jLongValue).length() != 0) {
                        Long lValueOf = Long.valueOf(j);
                        c2694Lh4 = new C2694Lh4();
                        c2694Lh4.A00 = l3;
                        c2694Lh4.A01 = lValueOf;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
            }
            csz.A0k(function2);
            C2953LlF c2953LlF = new C2953LlF();
            c2953LlF.A01 = str6;
            c2953LlF.A03 = locale;
            c2953LlF.A00 = c2694Lh4;
            c2953LlF.A02 = str7;
            c2953LlF.A04 = function2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            8ek.A02(c2953LlF, r4, "details");
            long jA0E = 2J6.A0E();
            1Rt r33 = Fv6.A0h(r6, 1S9.A06(jA0E), Fv5.A0n(), jA0E);
            ArrayList arrayListA0z4 = 001.A0z();
            String strA0I = 2ZT.A0I(r4, 2132030254);
            1Rt r2 = 2Jv.A0A(r6, true);
            C2693Lh3 c2693Lh3 = new C2693Lh3();
            c2693Lh3.A01 = strA0I;
            c2693Lh3.A00 = r2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z4.add(c2693Lh3);
            String str8 = this.A03;
            Integer num3 = 0Rv.A1P;
            MCS mcs = MCS.TEXT_SECONDARY;
            arrayListA0z4.add(AbstractC5293Mln.A03(2H1.A0S(r6, Fv6.A0u(4)), mcs, str8, num3));
            8ek.A02(new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false), r4, "takes_header");
            List list2 = mpj.A02;
            if (list2.isEmpty()) {
                8ek.A02(AbstractC5293Mln.A03(2H1.A0U(r6, Fv5.A0m()), mcs, 2ZT.A0I(r4, 2132019133), 0Rv.A15), r4, "takes_empty");
            } else {
                8ek.A05(r4, list2, L82.A01(73), new L95(18, mpj, listA15, this));
            }
            8ek.A02(new 2IP(2H1.A09(r6, 2J6.A0G()), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r4, "bottom_spacing");
            return new 2IM(2QL.A0Q(r6, (1S9) null, fA0d, (Float) null, (Float) null), (2JS) null, (2JR) null, new Hjs(14, new 8er(r45, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r50, (2rI) null, (5pK) null, 9Pv.A0A(r0, xte, AbstractC1601L6u.A03(r0, 1, jA07), z6, z7), r4.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, listA14, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false), this, r21, z5));
        } catch (Throwable th) {
            r84.A07();
            throw th;
        }
    }
}
