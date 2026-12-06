package X;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import app.hushmessenger.extension.MaterialYouTheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LvD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3570LvD extends 1NX {
    public CharSequence A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public boolean A0B;
    public static final int A0E = MaterialYouTheme.parseColor("#3399E5");
    public static final int A0C = MaterialYouTheme.parseColor("#1A4D99");
    public static final int A0F = MaterialYouTheme.parseColor("#7AA8C7");
    public static final int A0D = MaterialYouTheme.parseColor("#FF4D4D");

    public static final 2JV A03(65P r10, String str, Function0 function0, float f, boolean z) {
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        gradientDrawableA09.setColor(z ? A0E : A0F);
        gradientDrawableA09.setStroke((int) (3.0f * f), A0C);
        gradientDrawableA09.setCornerRadius(f * 12.0f);
        2JS r8 = 2JS.A04;
        2JR r9 = 2JR.A03;
        1Rt r3 = 20Y.A0T(20Y.A02(gradientDrawableA09, 2H1.A0N(Fv5.A0R(2QL.A01(1Rt.A02), 60.0f), 1S9.A05(12.0f))), new C6604NOb(5, function0, z));
        ArrayList arrayListA0z = 001.A0z();
        2RU r1 = 1Rq.A04(r10.BMg(), 0);
        r1.A2K(str);
        r1.A2A(22.0f);
        r1.A2C(-1);
        r1.A2H(Typeface.DEFAULT_BOLD);
        Fv3.A1S(r1, arrayListA0z);
        return new 2JV(r3, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r8, r9, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r36) {
        1PS r9 = Fv3.A0N(r36);
        float f = Fv5.A0A(r9).density;
        2JS r19 = 2JS.A04;
        2JR r20 = 2JR.A03;
        20X r13 = 1Rt.A02;
        1Rt r25 = 2H1.A0U(2QL.A01(r13), 1S9.A05(24.0f));
        1Rz r3 = Fv3.A0a();
        2RU r1 = 1Rq.A04(r9, 0);
        r1.A2K(this.A02);
        r1.A2A(48.0f);
        r1.A2C(-1);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        r1.A2H(typeface);
        r1.A26();
        r3.A00(r1.A24());
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        gradientDrawableA09.setColor(-218103809);
        gradientDrawableA09.setStroke((int) (3.0f * f), A0C);
        gradientDrawableA09.setCornerRadius(f * 16.0f);
        1Rt r15 = 20Y.A02(gradientDrawableA09, ANS.A0P(Fv5.A0R(2QL.A01(r13), 160.0f), 2J6.A0c(16.0f)));
        1Rz r7 = Fv3.A0a();
        2RU r0 = 1Rq.A04(r9, 0);
        r0.A2K(this.A05);
        r0.A2A(24.0f);
        r0.A2C(-16777216);
        r0.A2H(typeface);
        r0.A26();
        r7.A00(r0.A24());
        2RU r2 = 1Rq.A04(r9, 0);
        r2.A2K(this.A03);
        r2.A2A(18.0f);
        r2.A2C(-16777216);
        r2.A26();
        r2.A0i(6.0f);
        r7.A00(r2.A24());
        String str = this.A01;
        if (str.length() > 0) {
            2RU r4 = 1Rq.A04(r9, 0);
            r4.A2K(str);
            r4.A2A(15.0f);
            r4.A2C(-12303292);
            r4.A26();
            r4.A0i(6.0f);
            r7.A00(r4.A24());
        }
        CharSequence charSequence = this.A00;
        if (charSequence.length() > 0) {
            2RU r5 = 1Rq.A04(r9, 0);
            r5.A2K(charSequence);
            r5.A2A(15.0f);
            r5.A2C(A0D);
            r5.A26();
            r5.A0i(4.0f);
            r7.A00(r5.A24());
        }
        r3.A00(new 2IP(r15, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, r7.A00, false));
        1Rt r10 = ANS.A0P(2QL.A01(r13), 2J6.A0U());
        1Rz r8 = Fv3.A0a();
        r8.A00(A03(r36, this.A04, this.A08, f, true));
        Function0 function0 = this.A0A;
        if (function0 != null) {
            r8.A00(A03(r36, this.A07, function0, f, this.A0B));
        }
        Function0 function1 = this.A09;
        if (function1 != null) {
            r8.A00(A03(r36, this.A06, function1, f, true));
        }
        return new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, r19, r20, (5tT) null, (String) null, Fv3.A10(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, r19, (2JR) null, (5tT) null, (String) null, r8.A00, false), r3), false);
    }
}
