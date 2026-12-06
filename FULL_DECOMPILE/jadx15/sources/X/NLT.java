package X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NLT extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLT(Object obj, Object obj2, Object obj3, int i, int i2, boolean z, boolean z2) {
        super(0);
        this.$t = i2;
        this.A03 = obj2;
        this.A05 = z;
        this.A04 = z2;
        this.A01 = obj3;
        this.A02 = obj;
        this.A00 = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:73:0x02c9  */
    public /* bridge */ /* synthetic */ Object invoke() {
        Integer num;
        int i;
        long jA0G;
        int i2;
        String host;
        String str;
        2JV c3288Lqe;
        if (this.$t == 0) {
            Gbd gbd = (Gbd) this.A03;
            java.util.Map map = Gbd.A09;
            String str2 = gbd.A04.A09;
            boolean z = this.A05;
            boolean z2 = this.A04;
            Number number = (Number) this.A01;
            2Gk r8 = (2Gk) this.A02;
            int i3 = this.A00;
            csz.A0q(str2, 0);
            if (!z) {
                return str2;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            TimeZone timeZone = TimeZone.getDefault();
            if (!z2) {
                csz.A0p(timeZone);
                long jLongValue = number != null ? number.longValue() : HA2.A00(timeZone, jCurrentTimeMillis);
                GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
                gregorianCalendar.setTimeInMillis(jLongValue);
                gregorianCalendar.add(5, 1);
                int timeInMillis = (int) ((gregorianCalendar.getTimeInMillis() - jCurrentTimeMillis) / 3600000);
                if (timeInMillis < 1) {
                    timeInMillis = 1;
                }
                String strA11 = Fv8.A11(r8, timeInMillis, 2131886164);
                return i3 > 0 ? Fv5.A0y(r8, strA11, Fv8.A11(r8, i3, 2131886165), 2132022101) : strA11;
            }
            if (number == null) {
                return gbd.A04.A09;
            }
            long jLongValue2 = number.longValue();
            csz.A0p(timeZone);
            long jA00 = HA2.A00(timeZone, jCurrentTimeMillis);
            if (jLongValue2 >= jA00) {
                num = 0Rv.A00;
            } else {
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                gregorianCalendar2.setTimeInMillis(jLongValue2);
                gregorianCalendar2.add(5, 1);
                num = gregorianCalendar2.getTimeInMillis() >= jA00 ? 0Rv.A01 : 0Rv.A0C;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                i = 2132022094;
            } else {
                if (iIntValue != 1) {
                    SimpleDateFormat simpleDateFormatA14 = Fv6.A14("MMMd", Locale.getDefault());
                    simpleDateFormatA14.setTimeZone(timeZone);
                    return 2ZT.A0J(r8, simpleDateFormatA14.format(Long.valueOf(jLongValue2)), 2132022093);
                }
                i = 2132022095;
            }
            return 2ZT.A0I(r8, i);
        }
        long jA09 = 2J6.A09();
        1S9 r61 = 1S9.A06(jA09);
        20X r4 = 1Rt.A02;
        if (this.A04) {
            jA0G = 2J6.A0G();
        } else {
            C5167Mi6 c5167Mi6 = ((C3613Lvu) this.A03).A01;
            if (c5167Mi6.A02 || !c5167Mi6.A03) {
                jA0G = jA09;
            } else {
                jA0G = 2J6.A0G();
            }
        }
        if (this.A05) {
            jA09 = 2J6.A0G();
        } else {
            C5167Mi6 c5167Mi7 = ((C3613Lvu) this.A03).A01;
            if (!c5167Mi7.A02 && c5167Mi7.A03) {
                jA09 = 2J6.A0G();
            }
        }
        65P r2 = (65P) this.A02;
        1Rt r60 = 2H1.A0s(r4, AbstractC5346Mmq.A0K(r2, MGX.A22), 1S9.A06(jA0G), 1S9.A06(jA09));
        C3613Lvu c3613Lvu = (C3613Lvu) this.A03;
        int i4 = this.A00;
        C4825McH c4825McH = (C4825McH) this.A01;
        ArrayList arrayListA0z = 001.A0z();
        1S9 r75 = Fv5.A0r();
        Float fA0d = 7Bs.A0d();
        1Rt r74 = 2QL.A0Q(r4, (1S9) null, fA0d, fA0d, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        C5167Mi6 c5167Mi8 = c3613Lvu.A01;
        String strA0y = c5167Mi8.A06 ? Fv5.A0y(r2, AbstractC1600L6t.A0x(i4), c4825McH.A06, 2132029782) : c4825McH.A06;
        boolean z3 = c5167Mi8.A02;
        MGV mgv = (z3 || !c5167Mi8.A03) ? MGV.A0f : MGV.A1V;
        MGY mgy = MGY.A2d;
        1QN r23 = 1QN.A07;
        1RT r25 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z2.add(new C3489Ltt(null, null, null, r23, null, r25, mgy, mgv, gqK, strA0y, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        2JS r16 = 2JS.A04;
        ArrayList arrayListA0z3 = 001.A0z();
        if (c5167Mi8.A08) {
            String str3 = c4825McH.A03;
            if (str3 != null && str3.length() != 0) {
                C5639Mt9 c5639Mt9 = new C5639Mt9(i4, 3, r2, c3613Lvu);
                1Rt r63 = r4.A00(AbstractC1601L6u.A0R(new L7W(15), r4));
                ArrayList arrayListA0z4 = 001.A0z();
                Fqo fqoA04 = 8f3.A04(str3, c3613Lvu.A04);
                MC9 mc9 = MC9.ICON;
                long jA0G2 = 2J6.A0G();
                arrayListA0z4.add(new GZk((ColorFilter) null, (Drawable) null, ImageView.ScaleType.CENTER_CROP, c5639Mt9, (8f6) null, fqoA04, c5167Mi8.A0B ? new C3288Lqe(Fv4.A0S(r4, jA0G2), 7HS.A1N, null) : null, Fv4.A0S(r4, jA0G2), mc9, (CharSequence) null, str3, "subtitleIcon", (Function1) null, 0, true, false, true, false, false));
                c3288Lqe = new 2JV(r63, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false);
            } else if (c5167Mi8.A0B) {
                c3288Lqe = new C3288Lqe(Fv4.A0S(r4, 2J6.A0G()), 7HS.A1N, AbstractC5346Mmq.A0N(r2, MGY.A2p, null));
            } else {
                i2 = 16;
            }
            arrayListA0z3.add(c3288Lqe);
            i2 = 16;
            arrayListA0z3.add(new 2JV(Fv5.A0P(r4, AbstractC5346Mmq.A03(r2, MGX.A23)), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        } else {
            i2 = 16;
        }
        if (c5167Mi8.A0G) {
            host = c4825McH.A05;
            if (host == null) {
                String str4 = c4825McH.A07;
                host = Uri.parse(str4).getHost();
                if (host == null) {
                    host = str4;
                }
            }
        } else {
            String str5 = c4825McH.A07;
            host = Uri.parse(str5).getHost();
            if (host == null) {
                host = str5;
            }
        }
        MGV mgv2 = (!z3 && c5167Mi8.A03) ? MGV.A1U : MGV.A0w;
        MGY mgy2 = MGY.A2p;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r23, null, r25, mgy2, mgv2, gqK, host, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        if (c5167Mi8.A0A && (str = c4825McH.A02) != null) {
            String strA0b = 0SF.A0b(" · ", str);
            MGV mgv3 = (!z3 && c5167Mi8.A03) ? MGV.A1U : MGV.A0w;
            arrayListA0z3.add(new C3489Ltt(null, null, null, r23, null, r25, mgy2, mgv3, gqK, strA0b, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        arrayListA0z2.add(new 2JV(r4, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r16, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2IP(r74, r75, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (c5167Mi8.A05) {
            7HS r28 = 7HS.A0y;
            String strA0I = 2ZT.A0I(r2, 2132029780);
            Integer numA0N = AbstractC5346Mmq.A0N(r2, MGY.A2b, null);
            Float fValueOf = Float.valueOf(0.0f);
            arrayListA0z.add(new Gad(2Jv.A03(2QL.A0R(Fv8.A0S(2QL.A0Q(r4, (1S9) null, fValueOf, fValueOf, (Float) null), i2), r16)), r28, (Integer) null, numA0N, strA0I, (Function1) null, 12, 1, true));
        }
        return new 2JV(r60, r61, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
