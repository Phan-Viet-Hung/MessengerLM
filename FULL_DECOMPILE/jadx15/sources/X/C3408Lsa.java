package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lsa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3408Lsa extends 1NX {
    public static final Integer A07 = 0Rv.A00;
    public InterfaceC6707NSb A00;
    public Hq8 A01;
    public C6403NEb A02;
    public C6174N5e A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:34:0x016c  */
    public 1Jx render(2Gk r51) throws 0S4 {
        boolean z;
        csz.A0q(r51, 0);
        float fA00 = Fv8.A00(r51);
        long jA09 = AbstractC5346Mmq.A09(r51, MGX.A19);
        long jA010 = 2J6.A09();
        long jA0M = 2J6.A0M();
        float fA01 = AbstractC5346Mmq.A00(r51, MGT.A0K) * fA00;
        MGY mgy = MGY.A1N;
        C6403NEb c6403NEb = this.A02;
        int iA06 = AbstractC5346Mmq.A06(r51, mgy, c6403NEb.A0S);
        int i = (int) (1.0f * fA00);
        r51.A09(445747708, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r51, new NME(fA01, i, iA06, 4), new Object[]{Float.valueOf(fA01), Integer.valueOf(iA06)});
            r51.A09(445747709, 0);
            2Vu r15 = AbstractC1602L6v.A0X(r51, C6564NMm.A05(110));
            20X r4 = 1Rt.A02;
            1Rt r40 = C6612NOj.A01(2H1.A02(r4), this, 111);
            ArrayList arrayListA0z = 001.A0z();
            C6174N5e c6174N5e = this.A03;
            String str = c6174N5e.A00;
            List list = c6174N5e.A02;
            java.util.Map map = c6403NEb.A0V;
            csz.A0q(str, 0);
            csz.A0q(list, 1);
            csz.A0q(map, 2);
            C2895LkJ c2895LkJ = new C2895LkJ();
            c2895LkJ.A01 = str;
            c2895LkJ.A02 = list;
            c2895LkJ.A03 = map;
            c2895LkJ.A00 = r4;
            int size = 0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c2895LkJ);
            List list2 = c6174N5e.A04;
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                size += ((C4388MNp) it.next()).A01.size();
            }
            boolean zA0q = 002.A0q(size, 1);
            1Rt r7 = 20Y.A02(gradientDrawableA09, r4);
            1S9 r3 = 1S9.A06(jA09);
            List list3 = c6174N5e.A01;
            1Rt r30 = Fv6.A0h(r7, r3, 1S9.A06(!list3.isEmpty() ? 2J6.A07() : ANS.A07()), jA010);
            ArrayList arrayListA0z2 = 001.A0z();
            int iA0B = 0;
            for (Object obj : list2) {
                int i2 = iA0B + 1;
                if (iA0B < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C4388MNp c4388MNp = (C4388MNp) obj;
                boolean zA1S = ANS.A1S(iA0B, 18k.A0C(list2));
                Function1 function1 = this.A06;
                Function1 function2 = this.A04;
                csz.A0q(c4388MNp, 0);
                C3027LmR c3027LmR = new C3027LmR();
                c3027LmR.A01 = c4388MNp;
                c3027LmR.A00 = c6403NEb;
                c3027LmR.A04 = zA1S;
                c3027LmR.A05 = zA0q;
                c3027LmR.A03 = function1;
                c3027LmR.A02 = function2;
                iA0B = AbstractC1600L6t.A0B(c3027LmR, arrayListA0z2, i2);
            }
            if (!list3.isEmpty()) {
                1Rt r16 = Fv6.A0N(r4, jA010);
                ArrayList arrayListA0z3 = 001.A0z();
                int iA0B2 = 0;
                for (Object obj2 : list3) {
                    int i3 = iA0B2 + 1;
                    if (iA0B2 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C5157Mhw c5157Mhw = (C5157Mhw) obj2;
                    if (iA0B2 > 0) {
                        arrayListA0z3.add(new 2IP(2H1.A09(r4, jA0M), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    String str2 = c5157Mhw.A05;
                    if (!AbstractC1602L6v.A1Y(r15, str2)) {
                        z = AbstractC4578MVd.A00.contains(str2);
                    }
                    EnumC4102MBw enumC4102MBw = c5157Mhw.A00;
                    EnumC4102MBw enumC4102MBw2 = z ? EnumC4102MBw.LOADING : null;
                    if (enumC4102MBw == EnumC4102MBw.CONFIRMED || enumC4102MBw == EnumC4102MBw.CANCELED || enumC4102MBw2 == null) {
                        enumC4102MBw2 = enumC4102MBw;
                    }
                    String str3 = c5157Mhw.A03;
                    Fdt fdt = new Fdt(c5157Mhw, r15, this, enumC4102MBw2, str2, str2, 5);
                    C2894LkI c2894LkI = new C2894LkI();
                    c2894LkI.A02 = str3;
                    c2894LkI.A01 = enumC4102MBw2;
                    c2894LkI.A00 = r4;
                    c2894LkI.A03 = fdt;
                    iA0B2 = AbstractC1600L6t.A0B(c2894LkI, arrayListA0z3, i3);
                }
                arrayListA0z2.add(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            }
            arrayListA0z.add(new 2IP(r30, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            return new 2IP(r40, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r51.A07();
            throw th;
        }
    }
}
