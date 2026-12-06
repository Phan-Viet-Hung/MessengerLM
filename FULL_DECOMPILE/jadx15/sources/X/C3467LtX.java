package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.MaterialYouTheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LtX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3467LtX extends 1NX {
    public static final int A0C = MaterialYouTheme.parseColor("#1C4FD9");
    public static final int A0D = MaterialYouTheme.parseColor("#FACC14");
    public static final int A0E = MaterialYouTheme.parseColor("#FDE047");
    public static final int A0F = MaterialYouTheme.parseColor("#7F7023");
    public float A00;
    public float A01;
    public int A02;
    public iIV A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Function0 A08;
    public Function0 A09;
    public boolean A0A;
    public boolean A0B;

    public 1Jx render(2Gk r60) {
        98C r7;
        1PS r4 = Fv3.A0N(r60);
        float f = Fv5.A0A(r4).density;
        2JS r33 = 2JS.A04;
        2JR r54 = 2JR.A06;
        20X r19 = 1Rt.A02;
        1Rt r0 = 2QL.A01(r19);
        Float fA0d = 7Bs.A0d();
        1Rt r49 = 20Y.A02(Fv3.A08(-872415232), 2QL.A0Q(r0, (1S9) null, fA0d, (Float) null, (Float) null));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r10 = 2QL.A0Q(2QL.A01(r19), (1S9) null, fA0d, (Float) null, (Float) null);
        long jA0c = 2J6.A0c(16.0f);
        1Rt r6 = AbstractC1603L6w.A0J(2H1.A0v(r10, 1S9.A06(jA0c), 1S9.A06(Fv3.A03(this.A01)), 1S9.A06(jA0c), 1S9.A06(Fv3.A03(this.A00))), 2J6.A0c(30.0f));
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        int i = A0C;
        gradientDrawableA09.setColor(i);
        gradientDrawableA09.setStroke((int) (4.0f * f), A0D);
        gradientDrawableA09.setCornerRadius(f * 20.0f);
        1Rt r39 = 20Y.A02(gradientDrawableA09, r6);
        ArrayList arrayListA0z2 = 001.A0z();
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        iIV iiv = this.A03;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iiv.gradientColors);
        AbstractC1601L6u.A1F(gradientDrawable, 4MF.A01(r4), 4MH.A09, r4);
        2JR r34 = 2JR.A03;
        1Rt r9 = Fv5.A0R(2QL.A01(r19), 100.0f);
        long jA0c2 = 2J6.A0c(20.0f);
        1Rt r29 = 20Y.A02(gradientDrawable, Fv6.A0d(r9, 1S9.A06(jA0c2), jA0c2));
        ArrayList arrayListA0z3 = 001.A0z();
        2RU r1 = 1Rq.A04(r4, 0);
        r1.A2K(AbstractC1600L6t.A11(iiv.title, iiv.emoji));
        r1.A2A(28.0f);
        r1.A2C(-1);
        r1.A2H(Typeface.create("sans-serif-black", 1));
        r1.A26();
        Fv3.A1S(r1, arrayListA0z3);
        2RU r2 = 1Rq.A04(r4, 0);
        r2.A2K(iiv.explanation);
        r2.A2A(16.0f);
        r2.A2C(-855638017);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        r2.A2H(typeface);
        r2.A26();
        r2.A0i(4.0f);
        Fv3.A1S(r2, arrayListA0z3);
        arrayListA0z2.add(new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, r33, r34, (5tT) null, (String) null, arrayListA0z3, false));
        2RU r8 = 1Rq.A04(r4, 0);
        r8.A2K("🏀");
        r8.A2A(60.0f);
        r8.A26();
        r8.A0S(85.0f);
        r8.A0i(20.0f);
        Fv3.A1S(r8, arrayListA0z2);
        2RU r11 = 1Rq.A04(r4, 0);
        r11.A2K(this.A04);
        r11.A2A(18.0f);
        int i2 = A0E;
        r11.A2C(i2);
        r11.A2H(typeface);
        r11.A26();
        r11.A0i(10.0f);
        Fv3.A1S(r11, arrayListA0z2);
        2RU r12 = 1Rq.A04(r4, 0);
        r12.A2K(String.valueOf(this.A02));
        r12.A2A(80.0f);
        r12.A2C(-1);
        r12.A2H(Typeface.create("sans-serif-black", 1));
        r12.A26();
        r12.A0i(0.0f);
        Fv3.A1S(r12, arrayListA0z2);
        2RU r13 = 1Rq.A04(r4, 0);
        r13.A2K(this.A05);
        r13.A2A(16.0f);
        r13.A2C(-855638017);
        r13.A2H(typeface);
        r13.A26();
        r13.A0i(0.0f);
        Fv3.A1S(r13, arrayListA0z2);
        arrayListA0z2.add(new 2JV(2QL.A0Q(r19, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        1Rt r14 = 2QL.A01(r19);
        long jA0N = 2J6.A0N();
        1Rt r21 = Fv6.A0g(r14, 1S9.A06(jA0N), jA0N);
        ArrayList arrayListA0z4 = 001.A0z();
        Function0 function0 = this.A09;
        if (function0 != null) {
            String str = this.A07;
            boolean z = this.A0A;
            boolean z2 = this.A0B;
            GradientDrawable gradientDrawableA010 = Fv3.A09();
            if (!z) {
                i2 = A0F;
            }
            gradientDrawableA010.setColor(i2);
            AbstractC1601L6u.A1F(gradientDrawableA010, 4MF.A01(r4), 4MH.A0j, r4);
            1Rt r28 = 20Y.A0T(20Y.A02(gradientDrawableA010, ANS.A0P(Fv5.A0R(2QL.A01(20Y.A0R(r19, "emoji_basketball_send_score_button")), 50.0f), 2J6.A0U())), new NOL(function0, 0, z2, z));
            ArrayList arrayListA0z5 = 001.A0z();
            if (z2) {
                r7 = new 98C((Drawable) null, Fv4.A0S(r19, 2J6.A0Z()), i, 0);
            } else {
                2RU r15 = 1Rq.A04(r4, 0);
                r15.A2K(str);
                r15.A2A(18.0f);
                r15.A2C(i);
                r15.A2H(typeface);
                r7 = r15.A24();
            }
            arrayListA0z5.add(r7);
            arrayListA0z4.add(new 2JV(r28, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r33, r34, (5tT) null, (String) null, arrayListA0z5, false));
        }
        Function0 function1 = this.A08;
        if (function1 != null) {
            String str2 = this.A06;
            GradientDrawable gradientDrawableA07 = Fv4.A07(0);
            gradientDrawableA07.setStroke((int) (2.0f * f), -1);
            AbstractC1601L6u.A1F(gradientDrawableA07, 4MF.A01(r4), 4MH.A0j, r4);
            1Rt r210 = 20Y.A0T(20Y.A02(gradientDrawableA07, ANS.A0P(Fv5.A0R(2QL.A01(20Y.A0R(r19, "emoji_basketball_see_all_games_button")), 50.0f), 2J6.A0U())), new NOL(function1));
            ArrayList arrayListA0z6 = 001.A0z();
            2RU r5 = 1Rq.A04(r4, 0);
            r5.A2K(str2);
            r5.A2A(18.0f);
            r5.A2C(-1);
            r5.A2H(typeface);
            Fv3.A1S(r5, arrayListA0z6);
            arrayListA0z4.add(new 2JV(r210, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r33, r34, (5tT) null, (String) null, arrayListA0z6, false));
        }
        arrayListA0z2.add(new 2IP(r21, (1S9) null, (1S9) null, (2JS) null, r33, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z.add(new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, r33, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, r33, r54, (5tT) null, (String) null, arrayListA0z, false);
    }
}
