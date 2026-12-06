package X;

import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lsc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3410Lsc extends 1NX {
    public static final long A07;
    public static final long A08;
    public static final long A09;
    public static final long A0A;
    public static final long A0B;
    public static final long A0C;
    public static final long A0D;
    public int A00;
    public DeterministicThreadAIViewModel A01;
    public M7C A02;
    public Function0 A03;
    public Function1 A04;
    public boolean A05;
    public boolean A06;

    static {
        long jA0G = 2J6.A0G();
        A09 = jA0G;
        A07 = 2J6.A08();
        A0A = 2J6.A07();
        long jA09 = 2J6.A09();
        A08 = jA09;
        A0C = 2J6.A0d(56);
        A0B = jA0G;
        A0D = jA09;
    }

    public 1Jx render(2Gk r47) {
        Function1 function1;
        2JV r4;
        csz.A0q(r47, 0);
        r47.A09(-852836373, 0);
        try {
            2Vu r5 = C6564NMm.A01(r47, 90);
            r47.A09(-852836372, 0);
            2np r3 = C6564NMm.A00(r47, 91);
            r47.A09(-852836371, 0);
            2Vw.A00(r47, C6571NMt.A02(r3, r5, this, 129), new Object[]{r5.getValue(), Boolean.valueOf(this.A06)});
            r47.A07();
            boolean z = this.A05;
            20X r6 = 1Rt.A02;
            if (z) {
                1Rt r31 = 2QR.A01(2H1.A0m(2H1.A0C(r6, A0C), 1S9.A06(A0B), 1S9.A06(A0D)), C6612NOj.A03(this, 55));
                2JS r36 = 2JS.A04;
                ArrayList arrayListA0z = 001.A0z();
                String str = this.A02.A04;
                function1 = null;
                arrayListA0z.add(new C3489Ltt(null, null, 2QR.A01(2Jv.A02(2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), C6615NOm.A04(r5, this, 99)), 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A0l, GqK.A00, str, null, null, null, null, null, this.A00, 0, 0, false, false, false, false));
                r4 = new 2JV(r31, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r36, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } else {
                function1 = null;
                1Rt r35 = 2QR.A01(2H1.A0W(r6, 1S9.A06(A09)), C6612NOj.A03(this, 54));
                2JS r11 = 2JS.A04;
                2JR r41 = 2JR.A06;
                2JS r40 = 2JS.A07;
                ArrayList arrayListA0z2 = 001.A0z();
                1Rt r8 = 2QL.A0Q(Fv4.A0S(r6, 2J6.A0D()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                MGY mgy = MGY.A1A;
                GradientDrawable gradientDrawableA08 = Fv4.A08(0);
                AbstractC5346Mmq.A0O(gradientDrawableA08, r47, mgy);
                Fv4.A0w(gradientDrawableA08, r47, A08);
                1Rt r15 = 20Y.A02(gradientDrawableA08, r8);
                2JR r20 = 2JR.A03;
                ArrayList arrayListA0z3 = 001.A0z();
                M7C m7c = this.A02;
                AbstractC1601L6u.A1R(2QL.A0R(Fv5.A0W(r6, 2J6.A0d(30)), r11), m7c.A00, AbstractC5346Mmq.A0N(r47, m7c.A01, null), arrayListA0z3);
                arrayListA0z2.add(new 2IP(r15, (1S9) null, (1S9) null, r11, r11, r20, (5tT) null, (String) null, arrayListA0z3, false));
                String str2 = m7c.A04;
                arrayListA0z2.add(new C3489Ltt(null, null, 2QR.A01(2Jv.A02(2QL.A0R(Fv6.A0f(r6, Fv5.A0m(), A0A), r11)), C6615NOm.A04(r5, this, 98)), 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A03, C4035M9g.A00(A07), str2, null, null, null, null, null, this.A00, 0, 0, false, false, false, false));
                r4 = new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, r11, r40, r41, (5tT) null, (String) null, arrayListA0z2, false);
            }
            return AbstractC1600L6t.A0c(r4, r6, new Y8J(0Rv.A01, 0Rv.A00, 0Rv.A0C), C6612NOj.A03(this, 56), function1);
        } catch (Throwable th) {
            r47.A07();
            throw th;
        }
    }
}
