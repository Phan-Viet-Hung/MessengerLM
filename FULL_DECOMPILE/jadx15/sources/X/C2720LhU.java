package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LhU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2720LhU extends 1NX {
    public CharSequence A00;
    public Function0 A01;

    /* JADX WARN: Multi-variable type inference failed */
    public 1Jx render(2Gk r67) {
        boolean z = false;
        csz.A0q(r67, 0);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r67);
        boolean zDwR = ns1A00.DwR();
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1A00);
        r67.A09(-2137821756, 0);
        try {
            float fA01 = Fv8.A01(r67, C6563NMl.A03(r67, 141), new Object[0]);
            r67.A09(-2137821755, 0);
            Drawable drawableA07 = Fv6.A07(r67, new NMN(this, interfaceC7005NbaA00, fA01, 2, zDwR), new Object[0]);
            r67.A09(-2137821754, 0);
            float fA02 = Fv8.A01(r67, C6563NMl.A03(r67, 140), new Object[0]);
            r67.A09(-2137821753, 0);
            2Gp.A00(r67, new NMN(this, interfaceC7005NbaA00, fA02, 1, zDwR), new Object[0]);
            r67.A07();
            2JR r54 = 2JR.A03;
            20X r6 = 1Rt.A02;
            ArrayList arrayListA0z = 001.A0z();
            1Rt r2 = 2H1.A0N(2H1.A02(2H1.A0C(20Y.A02(drawableA07, r6), 2J6.A0c(92.0f))), Fv6.A0t());
            long jA0V = 2J6.A0V();
            1Rt r14 = Fv6.A0L(r2, jA0V);
            long jA0O = 2J6.A0O();
            1Rt r43 = 20Y.A08(new C1719LBl(fA01, 5), r14, jA0O);
            ArrayList arrayListA0z2 = 001.A0z();
            2JS r25 = 2JS.A04;
            2JR r38 = 2JR.A08;
            1Rt r32 = 2H1.A0t(2H1.A02(2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null)), 1S9.A06(jA0V), 1S9.A06(2J6.A0c(14.0f)), 1S9.A06(jA0V));
            ArrayList arrayListA0z3 = 001.A0z();
            1Rt r21 = Fv6.A0d(2H1.A0C(2H1.A02(r6), 2J6.A0c(60.0f)), 1S9.A06(2J6.A0a()), jA0O);
            ArrayList arrayListA0z4 = 001.A0z();
            CharSequence charSequence = this.A00;
            long jA0b = 2J6.A0b(14.0f);
            arrayListA0z4.add(8hY.A0b(r67, 1S9.A06(2J6.A01()), charSequence, interfaceC7005NbaA00.AYS(MGY.A2d, zDwR), jA0b));
            1Rt r49 = Fv6.A0V(r6, jA0O);
            ArrayList arrayListA0z5 = 001.A0z();
            Function0 function0 = this.A01;
            int iAYS = interfaceC7005NbaA00.AYS(MGY.A2j, zDwR);
            long jA0d = 2J6.A0d(50);
            GradientDrawable gradientDrawableA08 = Fv4.A08(0);
            gradientDrawableA08.setColor(iAYS);
            Fv4.A0w(gradientDrawableA08, r67, jA0d);
            String strA0I = 2ZT.A0I(r67, 2132029188);
            7HS r58 = 7HS.A11;
            arrayListA0z5.add(new C3572LvF(Fv5.A0W(r6, 2J6.A0E()), Fv5.A0W(20Y.A02(gradientDrawableA08, r6), 2J6.A0K()), r58, null, 0 == true ? 1 : 0, strA0I, 0 == true ? 1 : 0, C6612NOj.A03(function0, 97), 3768, z));
            arrayListA0z4.add(new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r54, (5tT) null, (String) null, arrayListA0z5, false));
            arrayListA0z3.add(new 2JV(r21, (1S9) null, (1S9) null, (1S9) null, r25, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z2.add(new 2JV(r32, (1S9) null, (1S9) null, (1S9) null, r25, r25, r38, (5tT) null, (String) null, arrayListA0z3, false));
            arrayListA0z.add(new 2JV(r43, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2JV(r6, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r54, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r67.A07();
            throw th;
        }
    }
}
