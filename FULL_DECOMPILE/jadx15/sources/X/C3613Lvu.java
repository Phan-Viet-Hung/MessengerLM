package X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.Lvu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3613Lvu extends 1NX {
    public final C4713MaP A00;
    public final C5167Mi6 A01;
    public final Integer A02;
    public final List A03;
    public final java.util.Map A04;
    public final Function1 A05;
    public final fum A06;
    public final 1Rt A07;
    public final Hq8 A08;

    public C3613Lvu(1Rt r2, C4713MaP c4713MaP, Hq8 hq8, C5167Mi6 c5167Mi6, List list, java.util.Map map, Function1 function1, fum fumVar) {
        Integer num;
        18m.A1B(list, function1, c5167Mi6);
        csz.A0k(map);
        this.A03 = list;
        this.A05 = function1;
        this.A07 = r2;
        this.A01 = c5167Mi6;
        this.A00 = c4713MaP;
        this.A08 = hq8;
        this.A04 = map;
        this.A06 = fumVar;
        this.A02 = (c4713MaP == null || (num = c4713MaP.A00) == null) ? 0Rv.A07 : num;
    }

    private final 1Jx A03(65P r22, CharSequence charSequence, String str, Function0 function0, Function0 function1, Function0 function2, fum fumVar, boolean z, boolean z2) {
        MGY mgy;
        C5167Mi6 c5167Mi6 = this.A01;
        if (c5167Mi6.A0I) {
            mgy = MGY.A3c;
        } else {
            mgy = c5167Mi6.A0E ? MGY.A0N : MGY.A3C;
        }
        int iA06 = AbstractC5346Mmq.A06(r22, mgy, null);
        long jA07 = AbstractC5346Mmq.A07(r22, MGT.A0g);
        long jA08 = ANS.A07();
        boolean z3 = !z;
        boolean z4 = !z2;
        C6609NOg c6609NOgA01 = C6609NOg.A01(function2, 0);
        20X r5 = 1Rt.A02;
        8ep r4 = 8eo.A00(r22, r5, (1S9) null, c6609NOgA01, iA06, Integer.MIN_VALUE, 922746880, 50331648, jA07, jA08, z3, z3, z4, z4, true);
        1Rt r8 = function1 != null ? 2QR.A04(2Jv.A07(r5, charSequence), C6609NOg.A01(function1, 1)) : 2Jv.A07(r5, charSequence);
        if (function0 != null) {
            return AbstractC1600L6t.A0c(r4, Fv3.A0U(r8), new Y8I(0Rv.A0C, 0.8f, 0.98f), C6612NOj.A03(function0, 169), fumVar != null ? new NOZ(str, fumVar, 30) : null);
        }
        return new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r4), false);
    }

    public static final 2JV A04(65P r11) {
        return new 2JV(AbstractC5346Mmq.A0H(r11, 2H1.A0H(Fv5.A0U(1Rt.A02, 1), Fv5.A0l()), MGY.A3D, null), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
    }

    private final 8ep A05(65P r20, CharSequence charSequence, boolean z) {
        MGY mgy;
        C5167Mi6 c5167Mi6 = this.A01;
        if (c5167Mi6.A0I) {
            mgy = MGY.A3c;
        } else {
            mgy = c5167Mi6.A0E ? MGY.A0N : MGY.A3C;
        }
        boolean z2 = !z;
        return 8eo.A00(r20, 1Rt.A02, (1S9) null, C6609NOg.A01(charSequence, 2), AbstractC5346Mmq.A06(r20, mgy, null), Integer.MIN_VALUE, 922746880, 50331648, AbstractC5346Mmq.A07(r20, MGT.A0g), ANS.A07(), z2, z2, true, true, true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:28:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:33:0x0104  */
    public 1Jx render(2Gk r40) throws 0S4 {
        boolean z;
        boolean z2;
        csz.A0q(r40, 0);
        r40.A09(-1961873285, 0);
        try {
            List listA15 = Fv6.A15(r40, C6562NMk.A04(this, 71), new Object[]{this.A03});
            r40.A09(-1961873284, 0);
            List listA13 = Fv7.A13(r40, C6562NMk.A04(listA15, 70), new Object[]{listA15});
            r40.A09(-1961873283, 0);
            List listA16 = Fv6.A15(r40, C6562NMk.A04(listA15, 72), new Object[]{listA15});
            1Rt r3 = this.A07;
            20X r8 = 1Rt.A02;
            1Rt r28 = r3.A00(2QR.A07(r8, C6615NOm.A04(r40, this, 149), 0.0f, 0.0f));
            1Rz r9 = Fv3.A0a();
            C5167Mi6 c5167Mi6 = this.A01;
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(c5167Mi6.A02 ? 0.0d : AbstractC5346Mmq.A03(r40, MGX.A24));
            MGX mgx = MGX.A24;
            1Rt r6 = 2QL.A0Q(2H1.A0n(r8, AbstractC5346Mmq.A0K(r40, mgx), 1S9.A06(jDoubleToRawLongBits), 1S9.A06(AbstractC5346Mmq.A09(r40, mgx))), (1S9) null, Float.valueOf(0.0f), Float.valueOf(1.0f), (Float) null);
            9BM r11 = 1Oi.A01(r40.A0D);
            2J8 r5 = 2J8.A02;
            r11.A06(r5, 1.0f);
            r11.A02(16.0f);
            1Rt r18 = r6.A00(Fv7.A0S(r11, r8, r5, AbstractC5346Mmq.A06(r40, c5167Mi6.A0D ? MGY.A3c : MGY.A0D, null)));
            1Rz r0 = Fv3.A0a();
            if (!listA13.isEmpty() && !listA16.isEmpty()) {
                r0.A00(A05(r40, 2ZT.A0I(r40, 2132029788), true));
            }
            int i = 0;
            for (Object obj : listA16) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                1xS r10 = (1xS) obj;
                C4825McH c4825McH = (C4825McH) r10.A01;
                int i3 = r10.A00;
                if (listA13.isEmpty()) {
                    z = i == 0;
                }
                if (listA13.isEmpty()) {
                    z2 = i == 18k.A0C(listA16);
                }
                Function0 nmo = new NMO(i3, 14, this, r40, c4825McH);
                Function0 nmo2 = new NMO(i3, 15, this, r40, c4825McH);
                CharSequence charSequence = c4825McH.A06;
                fum fumVar = this.A06;
                if (fumVar == null || c4825McH.A07.length() <= 0) {
                    fumVar = null;
                }
                r0.A00(A03(r40, charSequence, c4825McH.A07, nmo, nmo2, new NLT(r40, this, c4825McH, i3, 1, z2, z), fumVar, z, z2));
                if (c5167Mi6.A07 && i != 18k.A0C(listA16)) {
                    r0.A00(A04(r40));
                }
                i = i2;
            }
            if (!listA13.isEmpty()) {
                r0.A00(A05(r40, 2ZT.A0I(r40, 2132029786), listA16.isEmpty()));
                int i4 = 0;
                for (Object obj2 : listA13) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C4825McH c4825McH2 = (C4825McH) ((1xS) obj2).A01;
                    boolean zA0q = 002.A0q(i4, 18k.A0C(listA13));
                    String strA0n = AbstractC1603L6w.A0n(r40, c4825McH2.A04, c4825McH2.A06);
                    r0.A00(A03(r40, strA0n, "", null, null, new C1607L7a(r40, this, c4825McH2, strA0n, zA0q), null, false, zA0q));
                    if (c5167Mi6.A07 && i4 != 18k.A0C(listA13)) {
                        r0.A00(A04(r40));
                    }
                    i4 = i5;
                }
            }
            return new 1Ro(new 2IP(r28, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(new 2IP(r18, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r0.A00, false), r9), false), (1Rt) null, (9B0) null, (fum) null, (Function3) null, 65530, false, true, false, false, false);
        } catch (Throwable th) {
            r40.A07();
            throw th;
        }
    }
}
