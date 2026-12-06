package X;

import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LrX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3343LrX extends 1NX {
    public GradientDrawable A00;
    public 1Rt A01;
    public MigColorScheme A02;
    public Function0 A03;
    public boolean A04;

    private final 2IP A03(2QF r42, 20V r43, String str) {
        2JS r35 = 2JS.A04;
        20X r31 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        MigColorScheme migColorScheme = this.A02;
        arrayListA0z.add(new 2QO(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, 2H1.A02(r31), (2Qs) null, 2QN.A04, r42, (5Dq) null, r43, migColorScheme, (4Yd) null, (4Yc) null, str, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, true, false, true, false, false, false, false));
        return new 2IP(r31, (1S9) null, (1S9) null, (2JS) null, r35, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r51) {
        20X r7 = Fv3.A0S(r51, 0);
        1Rt r40 = Fv5.A0Q(r7, 100.0f);
        ArrayList arrayListA0z = 001.A0z();
        1Rt r0 = this.A01;
        2JS r4 = 2JS.A04;
        1Rt r12 = 2QL.A0R(r0, r4);
        2JR r18 = 2JR.A03;
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new 2IP(20Y.A02(this.A00, AbstractC1604L6x.A0F(r51, 20Y.A0d(2H1.A0G(Fv5.A0Q(r7, 100.0f), Fv5.A0t()), true), 2J6.A0G())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
        arrayListA0z.add(new 2JV(r12, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r4, r18, (5tT) null, (String) null, arrayListA0z2, false));
        1PS r9 = r51.A0D;
        1Rt r1 = 2QL.A0Q(4HX.A0L(r7, 7Bs.A0D(r9.A0B).heightPixels / 4), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
        2QH r13 = 2QH.A03;
        1Rt r30 = 2H1.A0N(r1, 1S9.A07(r13));
        ArrayList arrayListA0z3 = 001.A0z();
        arrayListA0z3.add(A03(2QF.A0B, 20V.A07, this.A04 ? 2ZT.A0I(r51, 2132039908) : 2ZT.A0I(r51, 2132039907)));
        arrayListA0z3.add(A03(2QF.A0D, 20V.A02, 2ZT.A0I(r51, 2132039906)));
        1Rt r20 = 2QL.A0R(2H1.A0L(2H1.A0N(r7, 1S9.A07(2QH.A04)), 1S9.A07(r13)), r4);
        ArrayList arrayListA0z4 = 001.A0z();
        String strA0I = 2ZT.A0I(r51, 2132039905);
        G0h g0hA04 = G0i.A04(r9);
        g0hA04.A28(strA0I);
        g0hA04.A27(strA0I);
        g0hA04.A1I(new 2LP((1PS) null, (Function0) null, C6610NOh.A03(this, 141)));
        g0hA04.A0R(0.0f);
        g0hA04.A26(this.A02);
        arrayListA0z4.add(g0hA04.A23());
        arrayListA0z3.add(new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, r4, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z.add(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r18, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
