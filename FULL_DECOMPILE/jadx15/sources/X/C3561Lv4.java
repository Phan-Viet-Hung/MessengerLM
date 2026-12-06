package X;

import android.text.Layout;
import android.text.TextUtils;
import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lv4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3561Lv4 extends 1NX {
    public static final 5lx A0A;
    public int A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    static {
        Interpolator interpolator = 1QY.A00;
        A0A = new 2mE(195.0d, 23.7d);
    }

    public static final 2mN A03(int i) {
        return 1QY.A05(2mH.A03, 0SF.A0V("growth_promotion_header_title_", i));
    }

    public 1Jx render(2Gk r91) {
        2Qs r22;
        int i;
        csz.A0q(r91, 0);
        r91.A09(-1655539856, 0);
        try {
            int i2 = this.A00;
            2mc.A01(r91, new Soa(this, 37), new Object[]{Integer.valueOf(i2)});
            20X r2 = Fv3.A0R(r91);
            1Rt r68 = 2QR.A07(2H1.A02(2H1.A0S(2H1.A0C(r2, 2ZT.A02(r91)), 1S9.A06(2ZT.A07(r91)))), C6614NOl.A03(this, 99), 0.0f, 0.0f);
            2JS r51 = 2JS.A04;
            ArrayList arrayListA0z = 001.A0z();
            Float fValueOf = Float.valueOf(1.0f);
            1Rt r80 = 2QL.A0Q(r2, (1S9) null, fValueOf, (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            1Rt r57 = 20Y.A0c(2H1.A0T(r2, Fv8.A0n()), true);
            ArrayList arrayListA0z3 = 001.A0z();
            1Rt r8 = 2QL.A0Q(r2, (1S9) null, (Float) null, fValueOf, (Float) null);
            1PS r15 = r91.A0D;
            1Rt r70 = 4bK.A01(r15, r8, 0SF.A0V("growth_promotion_header_title_", i2));
            ArrayList arrayListA0z4 = 001.A0z();
            1Rt r46 = 2QL.A0Q(r2, (1S9) null, (Float) null, fValueOf, (Float) null);
            ArrayList arrayListA0z5 = 001.A0z();
            MigColorScheme migColorScheme = this.A02;
            String str = this.A03;
            20V r26 = 20V.A03;
            2QF r24 = 2QF.A0D;
            if (this.A07) {
                r22 = 2Qs.A08;
                i = 2;
            } else {
                r22 = 2Qs.A02;
                i = 1;
            }
            1Rt r21 = 2QL.A0Q(r2, (1S9) null, (Float) null, fValueOf, (Float) null);
            arrayListA0z5.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, r21, r22, 2QN.A04, r24, (5Dq) null, r26, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, i, 0, -1, true, false, true, false, false, true, false));
            if (this.A08) {
                4eJ r9 = 4eI.A04(r15);
                r9.A0R(0.0f);
                r9.A26(this.A01);
                r9.A27(1iX.A1X);
                r9.A25();
                r9.A2D(migColorScheme);
                r9.A2E(2ZT.A0I(r91, 2132027005));
                r9.A2C(4eH.A04);
                r9.A29(new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 97)));
                r9.A1q("growth_promotion_header_info_icon");
                arrayListA0z5.add(r9.A23());
            }
            arrayListA0z4.add(new 2JV(r46, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z3.add(new 2IP(r70, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z2.add(new 2JV(r57, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2IP(r80, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (this.A09) {
                1Rt r13 = 2H1.A0O(2QL.A0Q(r2, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), Fv8.A0l());
                ArrayList arrayListA0z6 = 001.A0z();
                4eJ r5 = 4eI.A04(r15);
                r5.A26(this.A01);
                r5.A27(1iX.A10);
                r5.A25();
                r5.A2D(migColorScheme);
                r5.A2E(2ZT.A0I(r91, 2132026518));
                r5.A2C(4eH.A04);
                r5.A29(new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 98)));
                r5.A1q("growth_promotion_three_dot_menu_icon");
                arrayListA0z6.add(r5.A23());
                arrayListA0z.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            }
            return new 2JV(r68, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r51, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r91.A07();
            throw th;
        }
    }
}
