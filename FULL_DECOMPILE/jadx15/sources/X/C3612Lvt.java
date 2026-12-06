package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lvt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3612Lvt extends 1NX {
    public final InterfaceC6707NSb A00;
    public final Hq8 A01;
    public final N5F A02;
    public final C6403NEb A03;
    public final C5309Mm7 A04;
    public final boolean A05;
    public final boolean A06;
    public final 1Rt A07;
    public static final Integer A09 = 0Rv.A0N;
    public static final long A08 = 2J6.A0d(600);

    public C3612Lvt(1Rt r1, InterfaceC6707NSb interfaceC6707NSb, Hq8 hq8, N5F n5f, C6403NEb c6403NEb, C5309Mm7 c5309Mm7, boolean z, boolean z2) {
        csz.A0n(interfaceC6707NSb);
        csz.A0o(n5f);
        csz.A0l(c5309Mm7);
        this.A00 = interfaceC6707NSb;
        this.A02 = n5f;
        this.A03 = c6403NEb;
        this.A01 = hq8;
        this.A06 = z;
        this.A05 = z2;
        this.A04 = c5309Mm7;
        this.A07 = r1;
    }

    public static final 2IP A03(65P r18, C3612Lvt c3612Lvt, Function0 function0, long j, boolean z) {
        20X r8 = 1Rt.A02;
        long jA0E = 2J6.A0E();
        1S9 r5 = 1S9.A06(jA0E);
        1S9 r4 = 1S9.A06(jA0E);
        if (z) {
            jA0E = ANS.A07();
        }
        1Rt r3 = 2H1.A0s(r8, r5, r4, 1S9.A06(jA0E));
        MGY mgy = MGY.A0V;
        C6403NEb c6403NEb = c3612Lvt.A03;
        1Rt r10 = AbstractC5346Mmq.A0H(r18, r3, mgy, c6403NEb != null ? c6403NEb.A0S : null);
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(new C3554Lux(2H1.A0A(r8, j), c3612Lvt.A02, function0, false, false, c3612Lvt.A06, c6403NEb != null ? c6403NEb.A1W : false, false));
        return new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2JV A04(65P r58, 1Rt r59, C3612Lvt c3612Lvt) {
        20X r3 = 1Rt.A02;
        MGY mgy = MGY.A1o;
        C6403NEb c6403NEb = c3612Lvt.A03;
        1Rt r7 = AbstractC5346Mmq.A0H(r58, r3, mgy, c6403NEb != null ? c6403NEb.A0S : null);
        MGU mgu = MGU.A0g;
        1Rt r10 = 2QL.A0Q(Fv6.A0K(r7, AbstractC5346Mmq.A0P(r58, mgu) ? 56 : 40), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
        1S9 r8 = Fv5.A0t();
        long jA0d = 2J6.A0d(12);
        1Rt r11 = 20Y.A0b(2H1.A0t(r10, r8, 1S9.A06(jA0d), 1S9.A06(jA0d)), true);
        9BM r12 = 1Oi.A01(r58.BMg());
        2J8 r9 = 2J8.A03;
        r12.A06(r9, AbstractC5346Mmq.A02(r58, MGW.A0y));
        1Rt r14 = Fv3.A0U(Fv7.A0S(r12, r11, r9, AbstractC5346Mmq.A06(r58, MGY.A1n, c6403NEb != null ? c6403NEb.A0S : null)).A00(r59));
        if (c6403NEb != null && c6403NEb.A1W) {
            r14 = Fv4.A0V(20Y.A0f(r14, true), r58, 2132029195);
        }
        2JR r50 = 2JR.A08;
        2JS r15 = 2JS.A04;
        ArrayList arrayListA0z = 001.A0z();
        if (AbstractC5346Mmq.A0P(r58, MGU.A0h)) {
            1Rt r52 = 2H1.A0O(Fv7.A0U(2QL.A0R(r3, r15)), 1S9.A06(jA0d));
            if (c6403NEb != null && c6403NEb.A1W) {
                r52 = 2Jv.A03(r52);
            }
            arrayListA0z.add(new Gad(r52, 7HS.A12, AbstractC5346Mmq.A0N(r58, MGY.A3c, c6403NEb != null ? c6403NEb.A0S : null), Integer.valueOf(AbstractC5346Mmq.A06(r58, MGY.A1p, c6403NEb != null ? c6403NEb.A0S : null)), 2ZT.A0I(r58, 2132029191), (Function1) null, 12, 1, true));
        }
        1Rt r39 = 2QL.A0Q(r3, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        ArrayList arrayListA0z2 = 001.A0z();
        ArrayList arrayListA0z3 = 001.A0z();
        String strA0j = c3612Lvt.A02.A01;
        if (strA0j.length() > 0) {
            StringBuilder sbA0q = 001.A0q();
            sbA0q.append((Object) Dhg.A0i(String.valueOf(strA0j.charAt(0))));
            strA0j = 001.A0j(strA0j.substring(1), sbA0q);
        }
        String strA0J = 2ZT.A0J(r58, strA0j, 2132029359);
        MGV mgv = MGV.A0i;
        MGY mgy2 = MGY.A1q;
        1Rt r19 = 2QL.A03(r3);
        1QN r20 = 1QN.A07;
        1RT r22 = 1RT.A03;
        GqK gqK = GqK.A00;
        arrayListA0z3.add(new C3489Ltt(null, null, r19, r20, null, r22, mgy2, mgv, gqK, strA0J, null, null, null, null, null, 0, 0, 0, false, false, false, false));
        if (AbstractC5346Mmq.A0P(r58, mgu)) {
            arrayListA0z3.add(new C3489Ltt(null, null, 2QL.A03(r3), r20, null, r22, MGY.A1m, MGV.A0B, gqK, 2ZT.A0I(r58, 2132029195), null, null, null, null, null, 0, 0, 0, false, false, false, false));
        }
        arrayListA0z2.add(new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        arrayListA0z.add(new 2JV(r39, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        if (AbstractC5346Mmq.A0P(r58, MGU.A0i)) {
            7HS r53 = 7HS.A13;
            String strA0I = 2ZT.A0I(r58, 2132029190);
            int iA06 = AbstractC5346Mmq.A06(r58, MGY.A1p, c6403NEb != null ? c6403NEb.A0S : null);
            int iA07 = AbstractC5346Mmq.A06(r58, MGY.A3c, c6403NEb != null ? c6403NEb.A0S : null);
            1Rt r0 = 2QL.A04(r3);
            MGW mgw = MGW.A10;
            arrayListA0z.add(new Gad(AbstractC1602L6v.A0c(AbstractC5346Mmq.A0J(r58, AbstractC5346Mmq.A0I(r58, r0, mgw), mgw), 2J6.A0F()), r53, Integer.valueOf(iA07), Integer.valueOf(iA06), strA0I, C6615NOm.A04(r58, c3612Lvt, 114), 12, 1, true));
        }
        return new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, r50, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r13) {
        1Rt r2 = this.A07;
        ArrayList arrayListA0z = 001.A0z();
        arrayListA0z.add(AbstractC1600L6t.A0T(new NPS(this, 5)));
        return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
