package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3468LtY extends 1NX {
    public Context A00;
    public 7HZ A01;
    public FbUserSession A02;
    public MQP A03;
    public C5334Mme A04;
    public NTE A05;
    public MigColorScheme A06;
    public List A07;
    public List A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    private final 2JV A03(65P r14, 2QF r15, 20V r16, String str) {
        2JR r8 = 2JR.A08;
        1Rt r2 = 2H1.A0U(Fv3.A0T(), Fv8.A0n());
        ArrayList arrayListA0z = 001.A0z();
        2Qm r1 = 2Qk.A04(r14.BMg(), 0);
        r1.A2S(this.A06);
        r1.A2T(str);
        r1.A2R(r16);
        r1.A2Q(r15);
        Fv5.A1N(r1, 2QH.A09);
        7Bt.A1M(r1, arrayListA0z);
        return new 2JV(r2, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r8, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r106) {
        String str;
        String str2;
        20X r6 = Fv3.A0S(r106, 0);
        MigColorScheme migColorScheme = this.A06;
        1Rt r95 = Fv5.A0Q(Fv5.A0X(r6, migColorScheme), 100.0f);
        ArrayList arrayListA0z = 001.A0z();
        1PS r5 = r106.A0D;
        1Rt r1 = Fv5.A0X(Fv5.A0R(2H1.A08(r6, 100.0f), 56.0f), migColorScheme);
        2JS r26 = 2JS.A04;
        1Rt r14 = 2QL.A0R(r1, r26);
        ArrayList arrayListA0z2 = 001.A0z();
        1zx r9 = 4HX.A0I();
        FbUserSession fbUserSession = this.A02;
        boolean z = this.A0A;
        arrayListA0z2.add(new C3472Ltc(2ZT.A0F(r106, r9.A00()), fbUserSession, 2H1.A08(r6, 100.0f), 20V.A0C, this.A05, migColorScheme, null, 2ZT.A0I(r106, z ? 2132018424 : 2132018423), "", Integer.valueOf(migColorScheme.ChD()), 7Bq.A00(565), migColorScheme.Ccl()));
        2JV r10 = new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        csz.A0q(r5, 0);
        2pS r3 = new 2pS(r5, (String) null, 0);
        r3.A27(r10);
        4I5.A01(r3, 6);
        r3.A25("shadow_container");
        arrayListA0z.add(r3.A22());
        boolean z2 = this.A0B;
        if (z2 && z) {
            List<C2399LbM> list = this.A08;
            ArrayList arrayListA0z3 = 001.A0z();
            for (C2399LbM c2399LbM : list) {
                String str3 = c2399LbM.A00;
                if (str3 != null && (str = c2399LbM.A01) != null && (str2 = c2399LbM.A02) != null) {
                    MQP mqp = this.A03;
                    csz.A0g(mqp);
                    arrayListA0z3.add(new C2485Lct(null, null, null, str3, str, "", "", "", new NND(str2, str, 2, mqp), C6608NOf.A01(36), 0));
                }
            }
            if (!arrayListA0z3.isEmpty()) {
                2D0 r23 = new 2D0();
                float fA03 = C3618Lvz.A03(false);
                2QH r15 = 2QH.A05;
                float fA01 = fA03 + ANR.A01(r15);
                List list2 = this.A07;
                float size = fA01 * list2.size();
                1Rt r11 = 2H1.A03(r6, 100.0f);
                2QH r4 = 2QH.A03;
                1Rt r65 = 2H1.A0w(r11, 1S9.A06(Fv6.A05(r15)), 1S9.A06(Fv6.A05(2QH.A06)), 1S9.A06(Fv6.A05(r4)), 1S9.A06(Fv6.A05(r4)));
                long jA07 = ANS.A07();
                04s r7 = r5.A03.A01;
                XTE xte = r7.A06;
                boolean z3 = r7.A0O;
                boolean z4 = r7.A0g;
                Integer num = 0Rv.A00;
                8ek r8 = Fv3.A0b(r5);
                String strA0I = 2ZT.A0I(r8, 2132019908);
                2QF r12 = 2QF.A0D;
                20V r13 = 20V.A03;
                8ek.A00(A03(r8, r12, r13, strA0I), r8);
                2JR r36 = 2JR.A08;
                1Rt r30 = 2QR.A01(Fv9.A0Q(2H1.A08(r6, 100.0f), r15), L89.A00(arrayListA0z3, this, fbUserSession, 26));
                ArrayList arrayListA0z4 = 001.A0z();
                91c r2 = new 91c();
                r2.A00 = arrayListA0z3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C3641LwN c3641LwN = new C3641LwN();
                c3641LwN.A00 = fbUserSession;
                c3641LwN.A01 = r2;
                c3641LwN.A02 = migColorScheme;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z4.add(c3641LwN);
                8ek.A00(new 2JV(r30, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r36, (5tT) null, (String) null, arrayListA0z4, false), r8);
                8ek.A00(A03(r8, r12, r13, 2ZT.A0I(r8, 2132038851)), r8);
                1Rt r35 = 2QL.A0Q(Fv6.A0J(r6, size), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                8ej r31 = 8ei.A00(r8, (1S9) null, 1S9.A07(r15), (1S9) null, 1S9.A07(r15));
                6C6 r32 = 8et.A0U;
                1PS r16 = r8.A00;
                04s r0 = r16.A03.A01;
                XTE xte2 = r0.A06;
                boolean z5 = r0.A0O;
                boolean z6 = r0.A0g;
                8ek r17 = Fv3.A0b(r16);
                8ek.A05(r17, list2, C6608NOf.A01(27), new L95(fbUserSession, this, r23, 4));
                8ek.A00(new 8er(r32, r31, (5yA) null, (9S6) null, (2Cj) null, r35, (2rI) null, (5pK) null, 9Pv.A0A(r16, xte2, AbstractC1601L6u.A03(r16, 1, jA07), z5, z6), r17.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false), r8);
                arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r65, (2rI) null, (5pK) null, 9Pv.A0A(r5, xte, AbstractC1601L6u.A03(r5, 1, jA07), z3, z4), r8.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
            }
        }
        if (!z2) {
            long jA05 = Fv6.A05(2QH.A05);
            2D0 r18 = new 2D0();
            1Rt r37 = 2H1.A03(r6, 100.0f);
            8ej r33 = 8ei.A00(r106, (1S9) null, 1S9.A06(jA05), (1S9) null, 1S9.A06(jA05));
            long jA08 = ANS.A07();
            6C6 r34 = 8et.A0U;
            04s r19 = r5.A03.A01;
            XTE xte3 = r19.A06;
            boolean z7 = r19.A0O;
            boolean z8 = r19.A0g;
            Integer num2 = 0Rv.A00;
            8ek r20 = Fv3.A0b(r5);
            8ek.A05(r20, this.A07, C6608NOf.A01(26), new L95(fbUserSession, this, r18, 3));
            arrayListA0z.add(new 8er(r34, r33, (5yA) null, (9S6) null, (2Cj) null, r37, (2rI) null, (5pK) null, 9Pv.A0A(r5, xte3, AbstractC1601L6u.A03(r5, 1, jA08), z7, z8), r20.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
        }
        if (this.A09) {
            Fzx fzxA04 = Fzw.A04(r5);
            fzxA04.A1X(r26);
            fzxA04.A0L();
            fzxA04.A1b(2J8.A09, 50.0f);
            fzxA04.A25(migColorScheme);
            arrayListA0z.add(fzxA04.A23());
        }
        if (this.A0C) {
            1Rt r21 = 2QL.A0V(2QL.A06(Fv5.A0X(2QL.A0R(2QL.A0Q(r6, (1S9) null, (Float) null, ANR.A0i(), (Float) null), r26), migColorScheme)), (Float) null, Float.valueOf(50.0f));
            long jA0Q = 2J6.A0Q();
            1Rt r22 = Fv6.A0g(r21, 1S9.A06(jA0Q), jA0Q);
            ArrayList arrayListA0z5 = 001.A0z();
            2Qm r24 = Fv3.A0h(r5, migColorScheme, 0);
            Fv4.A1T(r24, r106, 2132039915);
            r24.A2A();
            r24.A27();
            r24.A25();
            2ZX r25 = 2ZX.A04;
            r24.A1k(r25);
            7Bt.A1M(r24, arrayListA0z5);
            2Qm r27 = Fv3.A0h(r5, migColorScheme, 0);
            Fv4.A1T(r27, r106, 2132039914);
            r27.A2D();
            r27.A26();
            r27.A25();
            Fv5.A1M(r27, 2QH.A07);
            r27.A1k(r25);
            7Bt.A1M(r27, arrayListA0z5);
            arrayListA0z.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        }
        return new 2IP(r95, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }
}
