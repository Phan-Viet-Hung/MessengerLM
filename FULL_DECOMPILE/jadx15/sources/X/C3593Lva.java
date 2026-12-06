package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lva, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3593Lva extends 1NX {
    public final InterfaceC6707NSb A00;
    public final 7HQ A01;
    public final Function1 A02;
    public final boolean A03;
    public final Integer A04;
    public final Fuk A05;
    public final boolean A06;

    public C3593Lva(InterfaceC6707NSb interfaceC6707NSb, 7HQ r2, Integer num, Function1 function1, Fuk fuk, boolean z, boolean z2) {
        csz.A0n(interfaceC6707NSb);
        csz.A0o(r2);
        this.A00 = interfaceC6707NSb;
        this.A01 = r2;
        this.A03 = z;
        this.A06 = z2;
        this.A04 = num;
        this.A05 = fuk;
        this.A02 = function1;
    }

    public static final 2IP A03(65P r35, 7HS r36, String str, String str2, String str3, String str4, String str5) {
        20X r7 = 1Rt.A02;
        1Rt r3 = 2QL.A01(r7);
        long jA0A = 2J6.A0A();
        1Rt r32 = 20Y.A0S(2H1.A0H(r3, 1S9.A06(jA0A)), str3);
        ArrayList arrayListA0z = 001.A0z();
        2JR r14 = 2JR.A03;
        1Rt r6 = 2QL.A06(r7);
        long jA07 = ANS.A07();
        1Rt r9 = 2QL.A0M(r6, 1S9.A06(jA07), 1S9.A06(jA07), 1S9.A06(jA07));
        ArrayList arrayListA0z2 = 001.A0z();
        MGY mgy = MGY.A2c;
        Fv4.A0v(AbstractC5346Mmq.A0D(r35, r36, mgy), 20Y.A0S(Fv7.A0V(r7), str4), arrayListA0z2);
        1S9 r8 = AbstractC1601L6u.A0i(new 2IP(r9, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r14, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z, jA0A);
        long jA09 = 2J6.A09();
        1Rt r4 = 20Y.A0S(2H1.A0q(r7, r8, 1S9.A06(jA09), 1S9.A06(jA09)), str5);
        ArrayList arrayListA0z3 = 001.A0z();
        MGY mgy2 = MGY.A2d;
        MGV mgv = MGV.A04;
        GqK gqK = GqK.A00;
        1QN r13 = 1QN.A07;
        1RT r15 = 1RT.A03;
        arrayListA0z3.add(new C3489Ltt(null, null, null, r13, null, r15, mgy2, mgv, gqK, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z3.add(new C3489Ltt(null, null, null, r13, null, r15, mgy, MGV.A0D, gqK, str2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z.add(new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        return new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2JV A04(65P r46, 7HS r47, String str) {
        2JS r43 = 2JS.A04;
        2JR r44 = 2JR.A07;
        20X r4 = 1Rt.A02;
        1Rt r38 = 2H1.A0H(r4, 1S9.A06(2J6.A0A()));
        ArrayList arrayListA0z = 001.A0z();
        Fv4.A0v(AbstractC5346Mmq.A0D(r46, r47, MGY.A2c), 2H1.A0M(Fv7.A0V(r4), Fv5.A0l()), arrayListA0z);
        2JS r32 = 2JS.A07;
        1Rt r5 = 2H1.A02(r4);
        long jA09 = 2J6.A09();
        1Rt r27 = Fv6.A0c(r5, 1S9.A06(jA09), jA09);
        ArrayList arrayListA0z2 = 001.A0z();
        arrayListA0z2.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, MGV.A04, C4035M9g.A00(2J6.A08()), str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        arrayListA0z.add(new 2JV(r27, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r32, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        return new 2JV(r38, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r43, r44, (5tT) null, (String) null, arrayListA0z, false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    public 1Jx render(2Gk r90) {
        boolean zA1b;
        boolean z;
        Drawable drawableA0B;
        20X r3;
        1Rt r2;
        int i;
        MGY mgy;
        MGY mgy2;
        csz.A0q(r90, 0);
        Fuk fuk = this.A05;
        if (fuk != null) {
            r90.A08(283048115);
            try {
                zA1b = AbstractC1603L6w.A1b(r90, fuk);
            } catch (Throwable th) {
                r90.A07();
                throw th;
            }
        } else {
            zA1b = false;
        }
        r90.A09(283048116, 0);
        Function1 function1A03 = C6613NOk.A03(r90, this, 120);
        r90.A09(283048117, 0);
        ex6 ex6VarA01 = AbstractC4917Mdm.A01(r90, "android.permission.CAMERA", function1A03);
        r90.A07();
        Integer num = this.A04;
        Integer num2 = 0Rv.A01;
        boolean zA1W = 001.A1W(num, num2);
        if (!this.A06) {
            z = zA1W;
        }
        if (zA1W) {
            drawableA0B = AbstractC5346Mmq.A0B(r90, C5176MiH.A01.A02(MCR.MemuLikenessConsent, null));
            r3 = 1Rt.A02;
            r2 = Fv4.A0Q(r3, 236);
            i = 174;
        } else {
            C3916M4g c3916M4g = C3916M4g.A00;
            drawableA0B = AbstractC5346Mmq.A0B(r90, C5176MiH.A01.A02(MCR.MemuConsent, null));
            r3 = 1Rt.A02;
            r2 = Fv4.A0Q(r3, 257);
            i = 163;
        }
        GVG gvg = new GVG(drawableA0B, ImageView.ScaleType.CENTER_CROP, Fv6.A0K(r2, i));
        2JS r52 = 2JS.A04;
        2JR r53 = 2JR.A07;
        1Rt r79 = 20Y.A0c(Fv5.A0Q(r3, 100.0f), true);
        ArrayList arrayListA0z = 001.A0z();
        NOO noo = new NOO(gvg, this, 2, z, zA1W);
        long jA07 = ANS.A07();
        arrayListA0z.add(AbstractC5327MmX.A04(r90, r3, noo, jA07, jA07));
        2JR r74 = 2JR.A05;
        1Rt r69 = 20Y.A0S(Fv6.A0M(2H1.A08(2QL.A0Q(r3, (1S9) null, 7Bs.A0d(), ANR.A0i(), (Float) null), 100.0f), 2J6.A0J()), "memu-consent-footer");
        ArrayList arrayListA0z2 = 001.A0z();
        if (zA1W) {
            long jA0M = 2J6.A0M();
            1Rt r23 = 20Y.A0f(2Jv.A02(Fv6.A0P(r3, jA0M)), true);
            CharSequence charSequenceA01 = AbstractC5254Mkg.A01(r90, 2ZT.A0I(r90, 2132028339), new NOU(r90.A0D.A0B, this, C6613NOk.A04(r90, 119), 2ZT.A0I(r90, 2132028317), this.A01.A01, 2));
            csz.A0a(charSequenceA01);
            arrayListA0z2.add(new C3489Ltt(null, null, r23, 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A0y, GqK.A00, charSequenceA01, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            1Rt r47 = 2H1.A08(Fv5.A0U(2H1.A0H(r3, Fv6.A0u(28)), 42), 100.0f);
            ArrayList arrayListA0z3 = 001.A0z();
            1Rt r21 = AbstractC5321MmQ.A01(1S9.A06(jA0M));
            String strA0I = 2ZT.A0I(r90, 2132028337);
            Integer num3 = 0Rv.A00;
            C6570NMs c6570NMsA00 = C6570NMs.A00(ex6VarA01, this, 84);
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z3.add(new C3485Ltp(r21, null, null, null, null, null, null, null, strA0I, num2, num3, num3, numA0w, numA0w, c6570NMsA00, true, false));
            arrayListA0z2.add(new 2JV(r47, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z3, false));
        } else {
            long jA0d = 2J6.A0d(28);
            1Rt r7 = Fv6.A0L(r3, jA0d);
            long jA0d2 = 2J6.A0d(42);
            1Rt r48 = AbstractC1601L6u.A0U(r7, jA0d2);
            1Rt r58 = AbstractC1601L6u.A0U(2H1.A0f(r3, 1S9.A06(jA0d), Fv5.A0m()), jA0d2);
            MGV mgv = null;
            if (z) {
                mgy = null;
                mgy2 = null;
            } else {
                mgy = MGY.A2V;
                mgy2 = MGY.A2Y;
                mgv = MGV.A0H;
            }
            ArrayList arrayListA0z4 = 001.A0z();
            long jA0M2 = 2J6.A0M();
            1Rt r22 = AbstractC5321MmQ.A01(1S9.A06(jA0M2));
            String strA0I2 = 2ZT.A0I(r90, 2132028327);
            Integer num4 = 0Rv.A00;
            C6570NMs c6570NMsA01 = C6570NMs.A00(ex6VarA01, this, 83);
            Integer numA0w2 = AbstractC1600L6t.A0w();
            arrayListA0z4.add(new C3485Ltp(r22, null, null, mgy, mgy2, null, null, mgv, strA0I2, num2, num4, num4, numA0w2, numA0w2, c6570NMsA01, true, false));
            ArrayList arrayListA10 = Fv5.A10(new 2JV(r48, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z4, false), arrayListA0z2);
            arrayListA10.add(new C3485Ltp(AbstractC5321MmQ.A01(1S9.A06(jA0M2)), null, null, MGY.A0g, MGY.A2d, MGY.A2V, null, MGV.A0H, 2ZT.A0I(r90, 2132028328), num2, num2, num4, numA0w2, numA0w2, C6558NMg.A02(this, 71), true, false));
            arrayListA0z2.add(new 2JV(r58, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA10, false));
        }
        arrayListA0z.add(new 2IP(r69, (1S9) null, (1S9) null, (2JS) null, r52, r74, (5tT) null, (String) null, arrayListA0z2, false));
        if (zA1b) {
            arrayListA0z.add(new C3291Lqh(20Y.A0T(Fv5.A0Q(2QL.A0E(2QL.A06(r3), 1S9.A06(jA07)), 100.0f), L82.A01(165)), C6214N6s.A00, false));
        }
        return new 2IP(r79, (1S9) null, (1S9) null, (2JS) null, r52, r53, (5tT) null, (String) null, arrayListA0z, false);
    }
}
