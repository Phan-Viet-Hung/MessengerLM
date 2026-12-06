package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: X.Lj4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2818Lj4 extends 1NX {
    public int A00;
    public C6403NEb A01;
    public String A02;

    public 1Jx render(2Gk r77) {
        InterfaceC7005Nba interfaceC7005NbaA01;
        Context context = Fv3.A0N(r77).A0B;
        DisplayMetrics displayMetricsA0D = 7Bs.A0D(context);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r77);
        String str = this.A01.A0S;
        if (str == null || (interfaceC7005NbaA01 = BCh.A00(str)) == null) {
            interfaceC7005NbaA01 = AbstractC5253Mkf.A01(r77);
        }
        float fA02 = AbstractC5346Mmq.A02(r77, MGW.A1M);
        float fA03 = AbstractC5346Mmq.A03(r77, MGX.A1g);
        float f = (2.0f * fA02) + fA03;
        float fA04 = AbstractC5346Mmq.A03(r77, MGX.A1Z);
        MGX mgx = MGX.A1c;
        float fA05 = AbstractC5346Mmq.A03(r77, mgx);
        float fA06 = AbstractC5346Mmq.A03(r77, mgx);
        int i = this.A00;
        int iA02 = i - Fv5.A02(r77, ((fA04 + fA05) + fA06) + f);
        if (iA02 < 1) {
            iA02 = 1;
        }
        r77.A09(-1801177917, 0);
        try {
            TextPaint textPaint = (TextPaint) 2Gp.A00(r77, L7M.A00(ns1A00, this, r77, interfaceC7005NbaA01, 57), new Object[]{interfaceC7005NbaA01, ns1A00, str});
            r77.A07();
            Locale locale = 18l.A09(context).getLocales().get(0);
            r77.A09(-1801177916, 0);
            List listA13 = Fv7.A13(r77, C6562NMk.A04(interfaceC7005NbaA01, 26), new Object[]{interfaceC7005NbaA01});
            r77.A09(-1801177915, 0);
            String str2 = this.A02;
            MGV mgv = (MGV) AbstractC4599MVy.A00.get(Fv8.A03(r77, new NMS(textPaint, displayMetricsA0D, this, listA13, locale, iA02, 4), new Object[]{str2, Integer.valueOf(iA02), Float.valueOf(displayMetricsA0D.density), textPaint, locale, listA13}));
            r77.A09(-1801177914, 0);
            C5583MsF c5583MsF = (C5583MsF) 2Gp.A00(r77, L7M.A00(ns1A00, mgv, interfaceC7005NbaA01, displayMetricsA0D, 56), new Object[]{interfaceC7005NbaA01, mgv, Float.valueOf(displayMetricsA0D.scaledDensity), Float.valueOf(displayMetricsA0D.density), ns1A00});
            r77.A07();
            int iA06 = AbstractC5346Mmq.A06(r77, MGY.A0N, str);
            int iA07 = AbstractC5346Mmq.A06(r77, MGY.A1y, str);
            float fA01 = AbstractC5346Mmq.A01(r77, MCQ.QuizCoverGradientStart);
            float fA07 = AbstractC5346Mmq.A01(r77, MCQ.QuizCoverGradientEnd);
            boolean zA1Z = AbstractC1603L6w.A1Z(context, 1);
            r77.A09(-1801177913, 0);
            GradientDrawable gradientDrawableA09 = Fv6.A09(r77, new NL2(fA01, fA07, iA06, iA07, zA1Z), new Object[]{Integer.valueOf(iA06), Integer.valueOf(iA07), Boolean.valueOf(zA1Z), Float.valueOf(fA01), Float.valueOf(fA07)});
            float fA00 = AbstractC5346Mmq.A00(r77, MGT.A0U);
            r77.A09(-1801177912, 0);
            AU3 au3A00 = NMA.A00(r77, new Object[]{Float.valueOf(fA00)}, fA00, 16);
            02y[] r18 = 02y.A01(NS1.class, c5583MsF);
            2JS r64 = 2JS.A04;
            20X r5 = 1Rt.A02;
            1Rt r59 = 20Y.A02(gradientDrawableA09, 20Y.A0L(2H1.A0h(AbstractC5346Mmq.A0J(r77, Fv3.A0W(r5, i), MGW.A1L), Fv7.A0w(fA04), Fv7.A0w(fA05)), au3A00));
            ArrayList arrayListA0z = 001.A0z();
            1Rt r1 = Fv3.A0W(r5, iA02);
            Float fA0i = ANR.A0i();
            1Rt r66 = 2H1.A0M(2QL.A0Q(r1, (1S9) null, (Float) null, fA0i, (Float) null), Fv7.A0w(fA06));
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r77, 2132038711);
            MGV mgv2 = MGV.A0u;
            MGY mgy = MGY.A1x;
            1QN r30 = 1QN.A07;
            1RT r32 = 1RT.A03;
            GqK gqK = GqK.A00;
            arrayListA0z2.add(new C3489Ltt(null, null, null, r30, null, r32, mgy, mgv2, gqK, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            arrayListA0z2.add(new C3489Ltt(TextUtils.TruncateAt.END, null, 2H1.A0N(r5, AbstractC5346Mmq.A0K(r77, MGX.A1a)), r30, null, r32, mgy, MGV.A1l, gqK, str2, null, 1, null, null, null, 3, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r66, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            long jA03 = Fv3.A03(fA03);
            1S9 r24 = 1S9.A06(jA03);
            1Rt r23 = 2QL.A0S(2QL.A0Q(Fv5.A0P(r5, f), (1S9) null, (Float) null, fA0i, (Float) null), 2Zs.A03);
            ArrayList arrayListA0z3 = 001.A0z();
            int i2 = 0;
            do {
                1S9 r49 = 1S9.A06(jA03);
                ArrayList arrayListA0z4 = 001.A0z();
                int i3 = 0;
                do {
                    2JR r71 = 2JR.A03;
                    1Rt r67 = 2QL.A0F(20Y.A0G(20Y.A0L(Fv7.A0X(r5, fA02), au3A00), iA06), Fv7.A0w(fA00), 1xk.A03(fA07, iA06, iA07), 9221401712017801217L);
                    ArrayList arrayListA0z5 = 001.A0z();
                    arrayListA0z5.add(new C3489Ltt(null, null, null, r30, null, r32, mgy, MGV.A03, gqK, AbstractC5201Mjd.A00((i2 * 2) + i3), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    arrayListA0z4.add(new 2IP(r67, (1S9) null, (1S9) null, (2JS) null, r64, r71, (5tT) null, (String) null, arrayListA0z5, false));
                    i3++;
                } while (i3 < 2);
                arrayListA0z3.add(new 2JV(r5, r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                i2++;
            } while (i2 < 2);
            arrayListA0z.add(new 2IP(r23, r24, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return Fv3.A0Y(new 2JV(r59, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r64, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), r18, (02y[]) null);
        } catch (Throwable th) {
            r77.A07();
            throw th;
        }
    }
}
