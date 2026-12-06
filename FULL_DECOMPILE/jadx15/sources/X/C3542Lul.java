package X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lul, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3542Lul extends 1NX {
    public static final Integer A07 = 0Rv.A00;
    public InterfaceC6707NSb A00;
    public Hq8 A01;
    public C6403NEb A02;
    public C6174N5e A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;

    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    public static final EnumC4102MBw A03(2Vu r2, C5157Mhw c5157Mhw) {
        boolean z;
        String str = c5157Mhw.A05;
        if (!AbstractC1602L6v.A1Y(r2, str)) {
            z = AbstractC4578MVd.A00.contains(str);
        }
        EnumC4102MBw enumC4102MBw = c5157Mhw.A00;
        EnumC4102MBw enumC4102MBw2 = z ? EnumC4102MBw.LOADING : null;
        return (enumC4102MBw == EnumC4102MBw.CONFIRMED || enumC4102MBw == EnumC4102MBw.CANCELED || enumC4102MBw2 == null) ? enumC4102MBw : enumC4102MBw2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx render(2Gk r63) throws 0S4 {
        csz.A0q(r63, 0);
        float fA00 = Fv8.A00(r63);
        long jA09 = AbstractC5346Mmq.A09(r63, MGX.A19);
        long jA010 = 2J6.A09();
        long jA0M = 2J6.A0M();
        float fA01 = AbstractC5346Mmq.A00(r63, MGT.A0K) * fA00;
        MGY mgy = MGY.A1N;
        C6403NEb c6403NEb = this.A02;
        String str = c6403NEb.A0S;
        int iA06 = AbstractC5346Mmq.A06(r63, mgy, str);
        int i = (int) (1.0f * fA00);
        int iA0B = 0;
        r63.A09(-1882708798, 0);
        try {
            GradientDrawable gradientDrawableA09 = Fv6.A09(r63, new NME(fA01, i, iA06, 3), new Object[]{Float.valueOf(fA01), Integer.valueOf(iA06)});
            r63.A09(-1882708797, 0);
            2Vu r6 = C6564NMm.A01(r63, 80);
            r63.A09(-1882708796, 0);
            Function1 function1A0r = Fv4.A0r(r63, C6615NOm.A04(r6, this, 91));
            C6174N5e c6174N5e = this.A03;
            List list = c6174N5e.A04;
            Iterator it = list.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((C4388MNp) it.next()).A01.size();
            }
            boolean z = size == 1;
            if (c6403NEb.A0E == 0Rv.A01) {
                r63.A09(-1882708795, 0);
                List listA15 = Fv6.A15(r63, C6565NMn.A00(this, 40, z), new Object[]{list, c6403NEb, Boolean.valueOf(z), this.A06, this.A04});
                r63.A09(-1882708794, 0);
                List listA13 = Fv7.A13(r63, L7M.A00(r6, this, listA15, function1A0r, 48), new Object[]{c6174N5e, c6403NEb, listA15, r6.getValue(), this.A01, function1A0r});
                20X r5 = 1Rt.A02;
                1Rt r7 = 2QR.A04(2H1.A02(r5), C6612NOj.A03(this, 28));
                ArrayList arrayListA0z = 001.A0z();
                csz.A0o(listA13);
                C2816Lj2 c2816Lj2 = new C2816Lj2();
                c2816Lj2.A01 = str;
                c2816Lj2.A02 = listA13;
                c2816Lj2.A00 = r5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2816Lj2);
                return new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            20X r8 = 1Rt.A02;
            1Rt r52 = C6612NOj.A01(2H1.A02(r8), this, 29);
            ArrayList arrayListA0z2 = 001.A0z();
            String str2 = c6174N5e.A00;
            List list2 = c6174N5e.A02;
            java.util.Map map = c6403NEb.A0V;
            csz.A0q(str2, 0);
            csz.A0q(list2, 1);
            csz.A0q(map, 2);
            C2891LkF c2891LkF = new C2891LkF();
            c2891LkF.A01 = str2;
            c2891LkF.A02 = list2;
            c2891LkF.A03 = map;
            c2891LkF.A00 = r8;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2891LkF);
            1Rt r9 = 20Y.A02(gradientDrawableA09, r8);
            1S9 r4 = 1S9.A06(jA09);
            List list3 = c6174N5e.A01;
            1Rt r42 = Fv6.A0h(r9, r4, 1S9.A06(!list3.isEmpty() ? 2J6.A0d(4) : ANS.A07()), jA010);
            ArrayList arrayListA0z3 = 001.A0z();
            int iA0B2 = 0;
            for (Object obj : list) {
                int i2 = iA0B2 + 1;
                if (iA0B2 < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C4388MNp c4388MNp = (C4388MNp) obj;
                boolean zA1S = ANS.A1S(iA0B2, 18k.A0C(list));
                Function1 function1 = this.A06;
                Function1 function2 = this.A04;
                csz.A0q(c4388MNp, 0);
                C3093LnV c3093LnV = new C3093LnV();
                c3093LnV.A01 = c4388MNp;
                c3093LnV.A00 = c6403NEb;
                c3093LnV.A06 = zA1S;
                c3093LnV.A07 = z;
                c3093LnV.A04 = false;
                c3093LnV.A05 = false;
                c3093LnV.A03 = function1;
                c3093LnV.A02 = function2;
                iA0B2 = AbstractC1600L6t.A0B(c3093LnV, arrayListA0z3, i2);
            }
            if (!list3.isEmpty()) {
                1Rt r32 = Fv6.A0N(r8, jA010);
                ArrayList arrayListA0z4 = 001.A0z();
                for (Object obj2 : list3) {
                    int i3 = iA0B + 1;
                    if (iA0B < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C5157Mhw c5157Mhw = (C5157Mhw) obj2;
                    if (iA0B > 0) {
                        arrayListA0z4.add(new 2IP(2H1.A09(r8, jA0M), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    EnumC4102MBw enumC4102MBwA03 = A03(r6, c5157Mhw);
                    String str3 = c5157Mhw.A03;
                    C6570NMs c6570NMsA00 = C6570NMs.A00(c5157Mhw, function1A0r, 135);
                    C2890LkE c2890LkE = new C2890LkE();
                    c2890LkE.A02 = str3;
                    c2890LkE.A01 = enumC4102MBwA03;
                    c2890LkE.A00 = r8;
                    c2890LkE.A03 = c6570NMsA00;
                    iA0B = AbstractC1600L6t.A0B(c2890LkE, arrayListA0z4, i3);
                }
                arrayListA0z3.add(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            }
            arrayListA0z2.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        } catch (Throwable th) {
            r63.A07();
            throw th;
        }
    }
}
