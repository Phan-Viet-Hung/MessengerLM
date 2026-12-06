package X;

import android.view.ViewOutlineProvider;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: renamed from: X.LrN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3333LrN extends 1NX {
    public static final Integer A04 = 0Rv.A0N;
    public Hq8 A00;
    public N5F A01;
    public C6403NEb A02;
    public boolean A03;

    /* JADX WARN: Code duplicated, block: B:10:0x0028 A[PHI: r12
      0x0028: PHI (r12v4 boolean) = (r12v0 boolean), (r12v5 boolean) binds: [B:9:0x0026, B:7:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x001f, please report this as an issue */
    public 1Jx render(2Gk r84) {
        boolean z;
        boolean z2;
        2IP r1;
        csz.A0q(r84, 0);
        r84.A09(-565543301, 0);
        try {
            2Vu r13 = C6564NMm.A01(r84, 112);
            C6403NEb c6403NEb = this.A02;
            if (c6403NEb != null) {
                z = true;
                if (!c6403NEb.A1R) {
                    z = false;
                    z2 = 4HX.A1X(r13);
                }
            } else {
                z = false;
                if (4HX.A1X(r13)) {
                }
            }
            float fA02 = AbstractC5346Mmq.A02(r84, MGW.A11);
            r84.A09(-565543300, 0);
            ViewOutlineProvider viewOutlineProvider = (ViewOutlineProvider) 2Gp.A00(r84, new C6552NMa(r84, fA02, 19), new Object[0]);
            r84.A07();
            long jA0E = this.A03 ? 2J6.A0E() : 2J6.A09();
            20X r4 = 1Rt.A02;
            1Rt r7 = 2H1.A02(r4);
            long jA09 = 2J6.A09();
            1Rt r72 = 2QR.A07(2H1.A0j(r7, 1S9.A06(jA09), 1S9.A06(jA0E)), C6615NOm.A04(r84, this, 117), 0.0f, 0.0f);
            1Rt r9 = AbstractC1601L6u.A0R(viewOutlineProvider, 2QL.A01(r4));
            9BM r8 = 1Oi.A01(r84.A0D);
            2J8 r10 = 2J8.A02;
            r8.A07(r10, AbstractC5346Mmq.A06(r84, MGY.A1n, c6403NEb != null ? c6403NEb.A0S : null));
            r8.A06(r10, AbstractC5346Mmq.A02(r84, MGW.A0y));
            1Rt r5 = AbstractC1602L6v.A0a(r8, r9, fA02);
            MGY mgy = MGY.A0V;
            1Rt r62 = AbstractC5346Mmq.A0H(r84, r5, mgy, c6403NEb != null ? c6403NEb.A0S : null);
            ArrayList arrayListA0z = 001.A0z();
            ArrayList arrayListA0z2 = 001.A0z();
            C6565NMn c6565NMnA00 = C6565NMn.A00(r13, 46, z);
            1Rt r11 = 2QL.A0Q(r4, (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
            long jA0G = 2J6.A0G();
            long jA0E2 = 2J6.A0E();
            1Rt r51 = 2H1.A0w(r11, 1S9.A06(jA0E2), 1S9.A06(jA0G), 1S9.A06(jA0E2), 1S9.A06(jA0E2));
            2JR r57 = 2JR.A08;
            2JS r14 = 2JS.A04;
            ArrayList arrayListA0z3 = 001.A0z();
            String strA0J = 2ZT.A0J(r84, this.A01.A01, 2132029359);
            MGV mgv = MGV.A0j;
            MGY mgy2 = MGY.A1q;
            1Rt r31 = 2QL.A0Q(r4, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
            5dD r30 = 1VA.A03;
            1QN r32 = 1QN.A07;
            1RT r34 = 1RT.A03;
            GqK gqK = GqK.A00;
            1S9 r40 = AbstractC1601L6u.A0i(new C3489Ltt(null, r30, r31, r32, null, r34, mgy2, mgv, gqK, strA0J, null, null, null, null, null, 0, 0, 0, false, false, false, false), arrayListA0z3, jA09);
            ArrayList arrayListA0z4 = 001.A0z();
            7HS r75 = z2 ? 7HS.A0I : 7HS.A0J;
            String strA0I = 2ZT.A0I(r84, z2 ? 2132029189 : 2132029192);
            MGY mgy3 = MGY.A1p;
            C6403NEb c6403NEb2 = this.A02;
            int iA06 = AbstractC5346Mmq.A06(r84, mgy3, c6403NEb2 != null ? c6403NEb2.A0S : null);
            MGY mgy4 = MGY.A3c;
            int iA07 = AbstractC5346Mmq.A06(r84, mgy4, c6403NEb2 != null ? c6403NEb2.A0S : null);
            1Rt r2 = 2QL.A0R(r4, r14);
            MGW mgw = MGW.A10;
            1Rt r3 = AbstractC5346Mmq.A0J(r84, AbstractC5346Mmq.A0I(r84, r2, mgw), mgw);
            long jA0F = 2J6.A0F();
            arrayListA0z4.add(new Gad(AbstractC1602L6v.A0c(r3, jA0F), r75, Integer.valueOf(iA07), Integer.valueOf(iA06), strA0I, C6615NOm.A04(c6565NMnA00, r84, 118), 12, 1, true));
            7HS r76 = 7HS.A13;
            String strA0I2 = 2ZT.A0I(r84, 2132029190);
            C6403NEb c6403NEb3 = this.A02;
            arrayListA0z4.add(new Gad(AbstractC1602L6v.A0c(AbstractC5346Mmq.A0J(r84, AbstractC5346Mmq.A0I(r84, 2QL.A0R(r4, r14), mgw), mgw), jA0F), r76, Integer.valueOf(AbstractC5346Mmq.A06(r84, mgy4, c6403NEb3 != null ? c6403NEb3.A0S : null)), Integer.valueOf(AbstractC5346Mmq.A06(r84, mgy3, c6403NEb3 != null ? c6403NEb3.A0S : null)), strA0I2, C6615NOm.A04(r84, this, 116), 12, 1, true));
            arrayListA0z3.add(new 2JV(r4, r40, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            arrayListA0z2.add(new 2JV(r51, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, r57, (5tT) null, (String) null, arrayListA0z3, false));
            if (z2) {
                1Rt r6 = Fv6.A0h(r4, 1S9.A06(jA0E2), 1S9.A06(jA0E2), jA0G);
                C6403NEb c6403NEb4 = this.A02;
                1Rt r26 = AbstractC5346Mmq.A0H(r84, r6, mgy, c6403NEb4 != null ? c6403NEb4.A0S : null);
                ArrayList arrayListA0z5 = 001.A0z();
                Set set = C3554Lux.A09;
                arrayListA0z5.add(new C3554Lux(null, this.A01, C6564NMm.A05(111), false, false, false, c6403NEb4 != null ? c6403NEb4.A1W : false, false));
                r1 = new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
            } else {
                String str = this.A01.A00;
                int i = 0;
                for (int i2 = 0; i2 < str.length(); i2++) {
                    if (str.charAt(i2) == '\n') {
                        i++;
                    }
                }
                1Rt r27 = Fv6.A0h(r4, Fv6.A0u(12), 1S9.A06(jA09), jA0G);
                ArrayList arrayListA0z6 = 001.A0z();
                arrayListA0z6.add(new C3489Ltt(null, null, null, r32, null, r34, mgy2, MGV.A0M, gqK, Fv8.A11(r84, i + 1, 2131886336), null, null, null, null, null, 0, 0, 0, false, false, false, false));
                r1 = new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false);
            }
            arrayListA0z2.add(r1);
            arrayListA0z.add(new 2IP(r62, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r72, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r84.A07();
            throw th;
        }
    }
}
