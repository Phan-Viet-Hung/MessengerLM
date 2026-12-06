package X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import java.util.ArrayList;

/* JADX INFO: renamed from: X.Lpr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3239Lpr extends 1NX {
    public ArenaMarketOutcome A00;
    public MBQ A01;

    public static final 2JV A03(Integer num, String str, String str2, int i) {
        2JS r33 = 2JS.A04;
        2JR r34 = 2JR.A08;
        20X r0 = 1Rt.A02;
        1Rt r28 = 2H1.A0V(r0, Fv5.A0s());
        ArrayList arrayListA0z = 001.A0z();
        MGR mgr = MGR.A02;
        Integer numValueOf = Integer.valueOf(i);
        1Rt r5 = 2H1.A0O(2QL.A0Q(r0, (1S9) null, (Float) null, ANR.A0i(), (Float) null), Fv5.A0m());
        2QN r7 = 2QN.A04;
        Integer num2 = 0Rv.A00;
        arrayListA0z.add(new C3462LtS(null, r5, null, r7, null, mgr, null, str, numValueOf, num2, Integer.MAX_VALUE, true));
        MGR mgr2 = MGR.A03;
        if (num != null) {
            i = num.intValue();
        }
        arrayListA0z.add(new C3462LtS(TextUtils.TruncateAt.END, 2QL.A0Q(r0, (1S9) null, (Float) null, 7Bs.A0d(), (Float) null), null, r7, null, mgr2, null, str2, Integer.valueOf(i), num2, 1, true));
        return new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r33, r34, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r75) throws 0Up {
        int iIntValue;
        int i;
        csz.A0q(r75, 0);
        ArenaMarketOutcome arenaMarketOutcome = this.A00;
        Integer num = arenaMarketOutcome.A08;
        if (num == null || (iIntValue = num.intValue()) < 0) {
            iIntValue = 0;
        }
        int i2 = arenaMarketOutcome.A01;
        int i3 = i2 - iIntValue;
        float f = (i2 <= 0 || iIntValue <= 0) ? 0.0f : i2 / iIntValue;
        r75.A09(-567302842, 0);
        try {
            MCS mcs = MCS.TEXT_SUCCESS;
            int iA00 = AbstractC5293Mln.A00(r75, mcs);
            r75.A09(-567302841, 0);
            MCS mcs2 = MCS.TEXT_ERROR;
            int iA01 = AbstractC5293Mln.A00(r75, mcs2);
            MBQ mbq = this.A01;
            MBQ mbq2 = MBQ.WON;
            if (mbq == mbq2) {
                iA01 = iA00;
            }
            r75.A09(-567302840, 0);
            int iA02 = AbstractC5293Mln.A00(r75, mcs);
            r75.A09(-567302839, 0);
            int iA03 = AbstractC5293Mln.A00(r75, mcs2);
            r75.A09(-567302838, 0);
            int iA04 = AbstractC5293Mln.A00(r75, MCS.SURFACE_CARD);
            r75.A09(-567302837, 0);
            int iA05 = AbstractC5293Mln.A00(r75, MCS.SURFACE_INSET);
            r75.A09(-567302836, 0);
            int iA06 = AbstractC5293Mln.A00(r75, MCS.TEXT_ON_MEDIA);
            r75.A09(-567302835, 0);
            int iA07 = AbstractC5293Mln.A00(r75, MCS.TEXT_PRIMARY);
            r75.A09(-567302834, 0);
            int iA08 = AbstractC5293Mln.A00(r75, MCS.DIVIDER_STRONG);
            r75.A09(-567302833, 0);
            AbstractC5293Mln.A01(r75, MCS.BUTTON_PRIMARY_TEXT);
            r75.A07();
            r75.A09(-406518839, 0);
            AbstractC5293Mln.A01(r75, MCS.BUTTON_PRIMARY_BG);
            r75.A07();
            r75.A09(-406518838, 0);
            AbstractC5293Mln.A01(r75, MCS.BUTTON_SECONDARY_TEXT);
            r75.A07();
            r75.A09(-406518837, 0);
            AbstractC5293Mln.A01(r75, MCS.BUTTON_SECONDARY_BG);
            r75.A07();
            MBQ mbq3 = MBQ.REFUNDED;
            boolean zA1W = 001.A1W(mbq, mbq3);
            int iOrdinal = mbq.ordinal();
            if (iOrdinal == 0) {
                i = 2132019099;
            } else if (iOrdinal == 1) {
                iA02 = iA03;
                i = 2132019107;
            } else {
                if (iOrdinal != 2) {
                    throw 18k.A1A();
                }
                iA02 = iA07;
                i = 2132019142;
            }
            int i4 = mbq == mbq2 ? 2132019124 : 2132019125;
            String strA0e = AbstractC1604L6x.A0e(18l.A0A(Fv3.A05(r75)), r75, i3, i3 >= 0 ? 2132019128 : 2132019127);
            20X r12 = 1Rt.A02;
            1Rt r5 = 20Y.A0G(r12, iA04);
            AU4 au4 = AU3.A00;
            long jA0H = 2J6.A0H();
            1Rt r64 = 2H1.A0m(Fv6.A0U(r5, jA0H), 1S9.A06(jA0H), Fv5.A0m());
            ArrayList arrayListA0z = 001.A0z();
            2JS r51 = 2JS.A04;
            2JR r52 = 2JR.A08;
            long jA0E = 2J6.A0E();
            1Rt r46 = Fv6.A0S(r12, jA0E);
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r75, i);
            MGR mgr = MGR.A0C;
            Integer numValueOf = Integer.valueOf(iA02);
            2QN r37 = 2QN.A04;
            Integer num2 = 0Rv.A00;
            arrayListA0z2.add(new C3462LtS(null, r12, null, r37, null, mgr, null, strA0I, numValueOf, num2, Integer.MAX_VALUE, true));
            long jA0N = 2J6.A0N();
            1Rt r11 = Fv4.A0S(r12, jA0N);
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            9A6 r8 = new 9A6(orientation, (int[]) null);
            r8.setShape(1);
            r8.setColor(iA05);
            2IP r33 = new 2IP(20Y.A02(r8, r11), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
            1Rt r54 = Fv4.A0S(r12, jA0N);
            ArrayList arrayListA0z3 = 001.A0z();
            arrayListA0z3.add(new 2IP(AbstractC1605L6y.A03(r12), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r33), false));
            if (mbq != mbq3) {
                2JR r39 = 2JR.A03;
                1Rt r7 = Fv4.A0S(Fv8.A0U(2QL.A06(r12), 2J6.A0c(-2.0f)), 2J6.A0Y());
                9A6 r1 = new 9A6(orientation, (int[]) null);
                r1.setShape(1);
                r1.setColor(iA01);
                1Rt r34 = 20Y.A02(r1, r7);
                ArrayList arrayListA0z4 = 001.A0z();
                arrayListA0z4.add(C5136Mhb.A00(mbq == mbq2 ? MWB.A00 : MWB.A0A, num2, iA06, jA0E));
                arrayListA0z3.add(new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, r51, r39, (5tT) null, (String) null, arrayListA0z4, false));
            }
            arrayListA0z2.add(new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2JV(r46, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, r52, (5tT) null, (String) null, arrayListA0z2, false));
            arrayListA0z.add(A03(null, 2ZT.A0I(r75, 2132019122), arenaMarketOutcome.A0G, iA07));
            if (iIntValue > 0) {
                arrayListA0z.add(A03(null, 2ZT.A0I(r75, 2132019113), AbstractC1604L6x.A0e(Fv7.A08(r75), r75, iIntValue, 2132019111), iA07));
            }
            if (!zA1W) {
                if (f > 0.0f) {
                    arrayListA0z.add(A03(null, 2ZT.A0I(r75, 2132019120), 2ZT.A0J(r75, HA9.A00(Fv7.A08(r75), f), 2132019121), iA07));
                }
                arrayListA0z.add(A03(numValueOf, 2ZT.A0I(r75, 2132019119), AbstractC1604L6x.A0e(18l.A0A(Fv3.A05(r75)), r75, i2, i3 >= 0 ? 2132019128 : 2132019127), iA07));
                arrayListA0z.add(new Ga0(2H1.A0a(r12, 1S9.A06(jA0E), Fv5.A0t()), iA08, 2J6.A0d(1)));
                arrayListA0z.add(A03(numValueOf, 2ZT.A0I(r75, i4), strA0e, iA07));
            }
            return new 2IP(r64, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r75.A07();
            throw th;
        }
    }
}
