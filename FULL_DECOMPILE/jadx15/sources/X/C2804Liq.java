package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Liq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2804Liq extends 1NX {
    public 1Rt A00;
    public Integer A01;
    public Function0 A02;

    /* JADX WARN: Code duplicated, block: B:12:0x00ba  */
    public 1Jx render(2Gk r76) {
        int i;
        csz.A0q(r76, 0);
        MCR mcr = MCR.MemuCardMid;
        MCR mcr2 = MCR.MemuCardLeft;
        MCR mcr3 = MCR.MemuCardRight;
        r76.A09(-1014673710, 0);
        try {
            Drawable drawableA00 = AbstractC5189MiZ.A00(r76, C6570NMs.A00(mcr, r76, 92), new Object[]{mcr});
            r76.A09(-1014673709, 0);
            Drawable drawableA01 = AbstractC5189MiZ.A00(r76, C6570NMs.A00(mcr2, r76, 91), new Object[]{mcr2});
            r76.A09(-1014673708, 0);
            Drawable drawableA02 = AbstractC5189MiZ.A00(r76, C6570NMs.A00(mcr3, r76, 93), new Object[]{mcr3});
            2JS r52 = 2JS.A04;
            2JR r53 = 2JR.A03;
            1Rt r65 = Fv5.A0Q(this.A00, 100.0f);
            ArrayList arrayListA0z = 001.A0z();
            20X r1 = 1Rt.A02;
            1Rt r5 = 2H1.A03(2H1.A08(r1, 100.0f), 46.0f);
            1S9 r4 = Fv6.A0u(55);
            long jA0M = 2J6.A0M();
            1Rt r6 = 2H1.A0a(r5, r4, 1S9.A06(jA0M));
            C3662Lwi c3662Lwi = new C3662Lwi();
            c3662Lwi.A05 = r6;
            c3662Lwi.A03 = drawableA00;
            c3662Lwi.A02 = drawableA01;
            c3662Lwi.A04 = drawableA02;
            c3662Lwi.A01 = 125;
            c3662Lwi.A00 = 238;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3662Lwi);
            1Rt r55 = 2QL.A0Q(2H1.A08(r1, 100.0f), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            ArrayList arrayListA0z2 = 001.A0z();
            long jA0J = 2J6.A0J();
            1Rt r25 = ANS.A0P(r1, jA0J);
            Integer num = this.A01;
            Integer num2 = 0Rv.A01;
            if (num != num2) {
                i = num == 0Rv.A0C ? 2132028412 : 2132028425;
            }
            String strA0I = 2ZT.A0I(r76, i);
            1QN r26 = 1QN.A01;
            MGY mgy = MGY.A2d;
            MGV mgv = MGV.A0a;
            long jA08 = 2J6.A08();
            C4035M9g c4035M9gA00 = C4035M9g.A00(jA08);
            1RT r28 = 1RT.A03;
            arrayListA0z2.add(new C3489Ltt(null, null, r25, r26, null, r28, mgy, mgv, c4035M9gA00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            long jA07 = 2J6.A07();
            long jA0E = 2J6.A0E();
            1Rt r27 = Fv6.A0Y(r1, 1S9.A06(jA0E), jA07);
            Integer num3 = 0Rv.A0C;
            String strA0I2 = 2ZT.A0I(r76, num == num3 ? 2132028359 : 2132028352);
            MGV mgv2 = MGV.A02;
            arrayListA0z2.add(new C3489Ltt(null, null, r27, r26, null, r28, mgy, mgv2, C4035M9g.A00(jA08), strA0I2, null, null, null, null, null, 4, 0, 0, false, false, false, false));
            arrayListA0z2.add(new C3489Ltt(null, null, 2H1.A0n(r1, 1S9.A06(jA0E), 1S9.A06(2J6.A09()), 1S9.A06(jA0J)), r26, null, r28, mgy, mgv2, C4035M9g.A00(jA08), 2ZT.A0I(r76, 2132028409), null, null, null, null, null, 2, 0, 0, false, false, false, false));
            arrayListA0z.add(new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            if (num == num2 || num == num3) {
                1Rt r47 = 2H1.A08(2H1.A0e(r1, Fv6.A0u(28), Fv5.A0n()), 100.0f);
                ArrayList arrayListA0z3 = 001.A0z();
                1Rt r30 = AbstractC5321MmQ.A06(1S9.A06(jA0M), null, null, null, null, null, null);
                String strA0I3 = 2ZT.A0I(r76, 2132028410);
                Integer num4 = 0Rv.A00;
                MGY mgy2 = MGY.A2V;
                MGY mgy3 = MGY.A2Y;
                MGV mgv3 = MGV.A0H;
                C6558NMg c6558NMgA02 = C6558NMg.A02(this, 77);
                Integer numA0w = AbstractC1600L6t.A0w();
                arrayListA0z3.add(new C3485Ltp(r30, null, null, mgy2, mgy3, null, null, mgv3, strA0I3, num4, num4, num4, numA0w, numA0w, c6558NMgA02, true, false));
                arrayListA0z.add(new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z3, false));
            }
            return new 2IP(r65, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r76.A07();
            throw th;
        }
    }
}
