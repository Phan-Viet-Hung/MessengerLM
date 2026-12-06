package X;

import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lg4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2633Lg4 extends 1NX {
    public Function0 A00;

    public 1Jx render(2Gk r63) {
        20X r2 = Fv3.A0S(r63, 0);
        1Rt r52 = 2H1.A0N(r2, Fv6.A0u(30));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r1 = Fv5.A0U(2H1.A08(r2, 100.0f), 100);
        long jA0H = 2J6.A0H();
        1S9 r0 = 1S9.A06(jA0H);
        long jA09 = 2J6.A09();
        1Rt r35 = Fv6.A0M(Fv6.A0Z(r1, r0, jA09), jA09);
        2JS r40 = 2JS.A04;
        ArrayList arrayListA0z2 = 001.A0z();
        1Rt r42 = 2H1.A0b(2H1.A03(2H1.A08(r2, 73.0f), 100.0f), 1S9.A06(jA0H), Fv5.A0l());
        ArrayList arrayListA0z3 = 001.A0z();
        1Rt r15 = Fv6.A0M(r2, 2J6.A07());
        String strA0I = 2ZT.A0I(r63, 2132018536);
        MGV mgv = MGV.A05;
        MGY mgy = MGY.A2d;
        1QN r16 = 1QN.A07;
        1RT r18 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, r15, r16, null, r18, mgy, mgv, gqK, strA0I, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        arrayListA0z3.add(new C3489Ltt(null, null, null, r16, null, r18, mgy, MGV.A02, gqK, 2ZT.A0I(r63, 2132018535), null, null, null, null, null, 2, 0, 0, false, false, false, false));
        arrayListA0z2.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        1Rt r12 = 2H1.A03(2H1.A08(r2, 27.0f), 100.0f);
        ArrayList arrayListA0z4 = 001.A0z();
        AbstractC1600L6t.A1L(2ZT.A0F(r63, 2131230740), ImageView.ScaleType.CENTER_CROP, r2, arrayListA0z4);
        arrayListA0z2.add(new 2IP(r12, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
        arrayListA0z.add(new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r40, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        String strA0I2 = 2ZT.A0I(r63, 2132018492);
        Integer num = 0Rv.A00;
        MGY mgy2 = MGY.A1V;
        Integer num2 = 0Rv.A01;
        MGV mgv2 = MGV.A0H;
        MGT mgt = MGT.A05;
        1Rt r13 = AbstractC5321MmQ.A05(Fv5.A0m(), 1S9.A06(jA09), null);
        Function0 function0 = this.A00;
        Integer numA0w = AbstractC1600L6t.A0w();
        arrayListA0z.add(new C3485Ltp(r13, null, null, mgy2, null, null, mgt, mgv2, strA0I2, num, num, num2, numA0w, numA0w, function0, true, false));
        return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
