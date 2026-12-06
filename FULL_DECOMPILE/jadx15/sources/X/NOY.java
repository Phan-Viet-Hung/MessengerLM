package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOY extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOY(L9P l9p, C2893LkH c2893LkH, C5331Mmb c5331Mmb, String str, String str2, String str3, String str4, Calendar calendar, List list, Yoq yoq, boolean z) {
        super(1);
        this.$t = 0;
        this.A05 = c2893LkH;
        this.A04 = c5331Mmb;
        this.A02 = list;
        this.A0A = z;
        this.A00 = l9p;
        this.A07 = str;
        this.A08 = str2;
        this.A09 = str3;
        this.A06 = str4;
        this.A03 = yoq;
        this.A01 = calendar;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:93:0x04e2  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        String strA0J;
        if (this.$t != 0) {
            csz.A0n(obj);
            Object obj2 = this.A04;
            C6568NMq c6568NMqA01 = obj2 != null ? C6568NMq.A01(obj2, obj, 52) : null;
            Object obj3 = this.A03;
            if (obj3 == null) {
                throw 18l.A0W();
            }
            C6568NMq c6568NMqA02 = C6568NMq.A01(obj3, obj, 52);
            Object obj4 = this.A05;
            C6568NMq c6568NMqA03 = obj4 != null ? C6568NMq.A01(obj4, obj, 52) : null;
            Object obj5 = this.A00;
            C6568NMq c6568NMqA04 = obj5 != null ? C6568NMq.A01(obj5, obj, 52) : null;
            Object obj6 = this.A02;
            C6568NMq c6568NMqA05 = obj6 != null ? C6568NMq.A01(obj6, obj, 52) : null;
            Object obj7 = this.A01;
            C6568NMq c6568NMqA06 = obj7 != null ? C6568NMq.A01(obj7, obj, 52) : null;
            String str = this.A07;
            String str2 = this.A06;
            String str3 = this.A08;
            String str4 = this.A09;
            boolean z = this.A0A;
            C3454LtK c3454LtK = new C3454LtK();
            c3454LtK.A08 = c6568NMqA01;
            c3454LtK.A07 = c6568NMqA02;
            c3454LtK.A09 = c6568NMqA03;
            c3454LtK.A04 = c6568NMqA04;
            c3454LtK.A06 = c6568NMqA05;
            c3454LtK.A05 = c6568NMqA06;
            c3454LtK.A01 = str;
            c3454LtK.A00 = str2;
            c3454LtK.A02 = str3;
            c3454LtK.A03 = str4;
            c3454LtK.A0A = z;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3454LtK;
        }
        5aO r3 = (5aO) obj;
        csz.A0q(r3, 0);
        C2893LkH c2893LkH = (C2893LkH) this.A05;
        C5331Mmb c5331Mmb = (C5331Mmb) this.A04;
        List list = (List) this.A02;
        boolean z2 = this.A0A;
        L9P l9p = (L9P) this.A00;
        String str5 = this.A07;
        String str6 = this.A08;
        String str7 = this.A09;
        String str8 = this.A06;
        Yoq yoq = (Yoq) this.A03;
        Object obj8 = this.A01;
        20X r8 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        C5165Mi4 c5165Mi4 = c2893LkH.A01;
        Integer num = c5165Mi4.A01;
        Integer num2 = 0Rv.A0N;
        if (num != num2 || c5165Mi4.A07 == null) {
            i = 0;
        } else {
            List list2 = c5331Mmb.A04.A01;
            ArrayList arrayListA0z2 = 001.A0z();
            for (Object obj9 : list2) {
                if (((C5165Mi4) obj9).A01 == num2) {
                    arrayListA0z2.add(obj9);
                }
            }
            Iterator it = arrayListA0z2.iterator();
            i = 0;
            while (true) {
                if (it.hasNext()) {
                    C5165Mi4 c5165Mi5 = (C5165Mi4) it.next();
                    String str9 = c5165Mi4.A06;
                    if ((str9 == null || !str9.equals(c5165Mi5.A06)) && !c5165Mi5.A05.equals(c5165Mi4.A05)) {
                        i++;
                    } else if (i < 0) {
                    }
                }
                i = 0;
            }
        }
        long jA0G = 2J6.A0G();
        1Rt r73 = 2H1.A0U(r8, 1S9.A06(jA0G));
        ArrayList arrayListA0z3 = 001.A0z();
        C5165Mi4 c5165Mi6 = c2893LkH.A01;
        2JS r23 = 2JS.A04;
        1S9 r4 = 1S9.A06(jA0G);
        long jA09 = 2J6.A09();
        1Rt r63 = AbstractC1602L6v.A0d(r8, r4, jA09);
        ArrayList arrayListA0z4 = 001.A0z();
        String str10 = c5165Mi6.A08;
        if (str10 == null) {
            str10 = c5165Mi6.A09;
        }
        String str11 = c5165Mi6.A07;
        if (str10 != null) {
            arrayListA0z4.add(new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, 8f6.A05, 8f3.A04(str10, (java.util.Map) null), (1Jx) null, Fv5.A0W(r8, 2J6.A0d(100)), (MC9) null, (CharSequence) null, (Object) null, "UpcomingMomentDetailHeader", (Function1) null, 0, true, false, true, false, false));
        } else if (str11 != null) {
            2JR r58 = 2JR.A03;
            1Rt r9 = Fv5.A0W(r8, 2J6.A0d(100));
            List list3 = iPU.A00;
            1Rt r52 = Fv7.A0R(new G2i(0, 0, 0, 0, true), 20Y.A02(new GradientDrawable(GradientDrawable.Orientation.TL_BR, (int[]) list3.get(MQV.A00(i, list3.size()))), r9));
            ArrayList arrayListA0z5 = 001.A0z();
            arrayListA0z5.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A0Z, GqK.A00, str11, null, null, null, null, null, 0, 0, 48, false, false, false, false));
            arrayListA0z4.add(new 2JV(r52, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, r58, (5tT) null, (String) null, arrayListA0z5, false));
        }
        Integer num3 = c5165Mi6.A01;
        Integer num4 = 0Rv.A00;
        if (num3 == num4) {
            String str12 = c5165Mi6.A02;
            if (str12.length() > 0) {
                strA0J = 2ZT.A0J(r3, str12, 2132024065);
            } else {
                strA0J = c5165Mi6.A05;
            }
        } else {
            strA0J = c5165Mi6.A05;
        }
        MGV mgv = MGV.A0b;
        MGY mgy = MGY.A2d;
        1Rt r32 = 2QL.A0R(ANS.A0P(r8, jA0G), r23);
        1QN r33 = 1QN.A07;
        1RT r35 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z4.add(new C3489Ltt(null, null, r32, r33, null, r35, mgy, mgv, gqK, strA0J, null, null, null, null, null, 2, 0, 0, false, false, false, false));
        String strA0y = c5165Mi6.A04;
        if (strA0y == null) {
            if (num3 == num4) {
                String str13 = c5165Mi6.A02;
                if (str13.length() > 0) {
                    long j = c5165Mi6.A00;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(j);
                    String strA0p = AbstractC1603L6w.A0p("EEEE, MMM d", calendar, Locale.getDefault());
                    Calendar calendar2 = Calendar.getInstance();
                    Calendar calendar3 = Calendar.getInstance();
                    calendar3.setTimeInMillis(j);
                    strA0y = (calendar3.get(1) == calendar2.get(1) && calendar3.get(6) == calendar2.get(6)) ? 2ZT.A0J(r3, str13, 2132024064) : Fv5.A0y(r3, str13, strA0p, 2132024063);
                } else {
                    long j2 = c5165Mi6.A00;
                    Calendar calendar4 = Calendar.getInstance();
                    calendar4.setTimeInMillis(j2);
                    strA0y = AbstractC1603L6w.A0p("EEEE, MMM d", calendar4, Locale.getDefault());
                }
            } else if (num3 == num2) {
                String str14 = c5165Mi6.A05;
                long j3 = c5165Mi6.A00;
                Calendar calendar5 = Calendar.getInstance();
                calendar5.setTimeInMillis(j3);
                strA0y = Fv5.A0y(r3, str14, AbstractC1603L6w.A0p("EEEE, MMM d", calendar5, Locale.getDefault()), 2132024069);
            } else {
                long j4 = c5165Mi6.A00;
                Calendar calendar6 = Calendar.getInstance();
                calendar6.setTimeInMillis(j4);
                strA0y = AbstractC1603L6w.A0p("EEEE, MMM d", calendar6, Locale.getDefault());
            }
        }
        MGV mgv2 = MGV.A05;
        MGY mgy2 = MGY.A2p;
        1QN r43 = 1QN.A01;
        long jA07 = 2J6.A07();
        arrayListA0z4.add(new C3489Ltt(null, null, 2QL.A0R(ANS.A0P(r8, jA07), r23), r43, null, r35, mgy2, mgv2, gqK, strA0y, null, null, null, null, null, 3, 0, 0, false, false, false, false));
        if (num3 == num4 && c5165Mi6.A03.length() > 0) {
            arrayListA0z4.add(new C3489Ltt(null, null, C6615NOm.A01(2QL.A0R(ANS.A0P(r8, jA07), r23), c5165Mi6, c2893LkH, 100), r33, null, r35, MGY.A1x, mgv2, gqK, 2ZT.A0I(r3, 2132024071), null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        if (num3 == 0Rv.A0C && !c5165Mi6.A0B.isEmpty()) {
            arrayListA0z4.add(new C3489Ltt(null, null, C6615NOm.A01(2QL.A0R(ANS.A0P(r8, jA07), r23), c5165Mi6, c2893LkH, 101), r33, null, r35, MGY.A1x, mgv2, gqK, 2ZT.A0I(r3, 2132024072), null, null, null, null, null, 1, 0, 0, false, false, false, false));
        }
        arrayListA0z3.add(new 2IP(r63, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z.add(new 2IP(r73, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        List list4 = C3369Lrx.A0C;
        C6615NOm c6615NOmA04 = C6615NOm.A04(l9p, c2893LkH, 102);
        C5305Mm2 c5305Mm2 = c2893LkH.A00;
        1Rt r1 = ANS.A0P(r8, jA09);
        csz.A0q(list, 0);
        C3369Lrx c3369Lrx = new C3369Lrx();
        c3369Lrx.A02 = list;
        c3369Lrx.A04 = z2;
        c3369Lrx.A03 = c6615NOmA04;
        c3369Lrx.A01 = c5305Mm2;
        c3369Lrx.A00 = r1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z.add(c3369Lrx);
        1Rt r10 = Fv6.A0O(r8, jA0G);
        ArrayList arrayListA0z6 = 001.A0z();
        String strA0I = 2ZT.A0I(r3, 2132029752);
        MGY mgy3 = MGY.A07;
        7HS r56 = 7HS.A0z;
        String strA0I2 = 2ZT.A0I(r3, 2132024066);
        MGY mgy4 = MGY.A2n;
        MGY mgy5 = MGY.A3c;
        C6570NMs c6570NMs = new C6570NMs(l9p, c2893LkH, 155);
        MGT mgt = MGT.A0m;
        MGX mgx = MGX.A2N;
        arrayListA0z6.add(new C3490Ltu(null, ANS.A0P(r8, jA09), l9p, null, mgy3, mgy3, mgy3, mgy3, MGT.A0l, MGW.A2D, C6050Mzy.A0G, C6050Mzy.A0H, new C4036M9h(r56, mgy5, mgy4, mgt, MGU.A1D, null, MGW.A2B, mgx, mgx, 0Rv.A0Y, 0Rv.A01, strA0I2, c6570NMs, true), null, strA0I, str5, null, new C6570NMs(l9p, c2893LkH, 156), null, null, 6, true));
        1Rt r53 = C6605NOc.A00(ANS.A0P(2H1.A0V(r8, Fv5.A0l()), jA0G), l9p, c2893LkH, c5331Mmb, 7);
        ArrayList arrayListA0z7 = 001.A0z();
        arrayListA0z7.add(new C3489Ltt(null, null, 2QL.A0Q(r8, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), r33, null, r35, mgy, MGV.A0H, gqK, 2ZT.A0I(r3, 2132024070), null, null, null, null, null, 0, 0, 0, false, false, false, false));
        7HS r11 = 7HS.A1k;
        7HS r6 = 7HS.A1j;
        String strA0I3 = 2ZT.A0I(r3, 2132024070);
        csz.A0q(yoq, 2);
        C2982Lli c2982Lli = new C2982Lli();
        c2982Lli.A00 = r11;
        c2982Lli.A01 = r6;
        c2982Lli.A03 = yoq;
        c2982Lli.A02 = strA0I3;
        c2982Lli.A04 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z7.add(c2982Lli);
        arrayListA0z6.add(new 2JV(r53, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
        if (c5331Mmb.A0E) {
            arrayListA0z6.add(new C3287Lqd(2ZT.A0I(r3, 2132029747), str6, L7M.A00(l9p, c2893LkH, r3, obj8, 51)));
            arrayListA0z6.add(new C3287Lqd(2ZT.A0I(r3, 2132029754), 0SF.A0b(str7, str8), L7M.A00(l9p, c2893LkH, c5331Mmb, r3, 52)));
            arrayListA0z6.add(new C3287Lqd(2ZT.A0I(r3, 2132024089), c5331Mmb.A07, new C6570NMs(l9p, c2893LkH, 157)));
        }
        arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
        return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOY(String str, String str2, String str3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5) {
        super(1);
        this.$t = 1;
        this.A04 = function0;
        this.A03 = function1;
        this.A05 = function2;
        this.A00 = function3;
        this.A02 = function4;
        this.A01 = function5;
        this.A07 = str;
        this.A06 = str2;
        this.A08 = null;
        this.A09 = str3;
        this.A0A = false;
    }
}
