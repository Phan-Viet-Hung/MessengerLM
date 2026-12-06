package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lqv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3305Lqv extends 1NX {
    public C6403NEb A00;
    public C6179N5j A01;
    public Function1 A02;
    public static final MGV A05 = MGV.A0e;
    public static final Integer A04 = 0Rv.A0U;
    public static final Y8J A03 = AbstractC1601L6u.A0m();

    public 1Jx render(2Gk r73) {
        csz.A0q(r73, 0);
        float fA00 = AbstractC5346Mmq.A00(r73, MGT.A0Z) * Fv8.A00(r73);
        MGY mgy = MGY.A3K;
        String str = this.A00.A0S;
        int iA06 = AbstractC5346Mmq.A06(r73, mgy, str);
        int iA07 = AbstractC5346Mmq.A06(r73, MGY.A0N, str);
        MGY mgy2 = MGY.A2d;
        int iA08 = AbstractC5346Mmq.A06(r73, mgy2, str);
        r73.A09(1009905925, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r73, new HiP(fA00, iA06, 8), new Object[]{Integer.valueOf(iA06), Float.valueOf(fA00)});
            r73.A09(1009905926, 0);
            GradientDrawable gradientDrawableA010 = Fv6.A09(r73, new Fzc(iA07, 6), new Object[]{Integer.valueOf(iA07)});
            C6179N5j c6179N5j = this.A01;
            String str2 = c6179N5j.A06;
            String str3 = str2;
            String str4 = null;
            if (str2 == null || QJX.A19(str2)) {
                str3 = null;
            }
            String str5 = c6179N5j.A04;
            if (str5 != null && !QJX.A19(str5)) {
                str4 = str5;
            }
            2JS r54 = 2JS.A04;
            20X r0 = 1Rt.A02;
            1Rt r8 = Fv5.A0K(gradientDrawableA09, r0);
            1S9 r7 = Fv5.A0m();
            long jA0M = 2J6.A0M();
            1Rt r60 = 2QR.A04(2H1.A0m(r8, r7, 1S9.A06(jA0M)), new Fvj(102));
            ArrayList arrayListA0z = 001.A0z();
            2JR r55 = 2JR.A03;
            1Rt r49 = 20Y.A02(gradientDrawableA010, Fv7.A0U(r0));
            ArrayList arrayListA0z2 = 001.A0z();
            AbstractC1601L6u.A1R(Fv4.A0S(r0, 2J6.A0K()), 7HS.A1v, Integer.valueOf(iA08), arrayListA0z2);
            1Rt r62 = Fv6.A0T(2QL.A0Q(r0, (1S9) null, AbstractC1604L6x.A0a(new 2JV(r49, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, r55, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z), (Float) null, (Float) null), jA0M);
            ArrayList arrayListA0z3 = 001.A0z();
            if (str3 != null) {
                arrayListA0z3.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, mgy2, A05, GqK.A00, str3, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                if (str4 != null) {
                    arrayListA0z3.add(new 2IP(Fv5.A0U(r0, 2), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    arrayListA0z3.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, mgy2, MGV.A05, GqK.A00, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                }
            } else if (str4 != null) {
                arrayListA0z3.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, mgy2, MGV.A05, GqK.A00, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
            }
            arrayListA0z.add(new 2IP(r62, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            2JV r9 = new 2JV(r60, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r54, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            Function1 function1 = this.A02;
            if (function1 == null) {
                return r9;
            }
            return AbstractC1600L6t.A0c(r9, (str2 == null || QJX.A19(str2)) ? 2Jv.A09(r0, "android.widget.Button") : 2Jv.A09(2Jv.A07(r0, str2), "android.widget.Button"), A03, new FzT(function1, 34), null);
        } catch (Throwable th) {
            r73.A07();
            throw th;
        }
    }
}
