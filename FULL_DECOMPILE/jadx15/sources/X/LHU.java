package X;

import android.graphics.Color;
import android.graphics.drawable.shapes.RectShape;
import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHU extends AbstractC3495Ltz {
    public 1js A00;
    public MAY A01;
    public EnumC4113MCi A02;
    public C2458LcP A03;
    public MAZ A04;
    public 2As A05;
    public Integer A06;
    public List A07;
    public static final AtomicInteger A09 = new AtomicInteger(0);
    public static final 1Rt A08 = 1Rt.A02.A01(new 38p(2Jx.A0D, C6608NOf.A01(12)));

    private final C1694LAk A03(Integer num, float f, int i, boolean z) {
        C1694LAk c1694LAk = new C1694LAk(new RectShape());
        c1694LAk.A02 = num;
        c1694LAk.A00 = f;
        c1694LAk.A01 = i;
        c1694LAk.A03 = z;
        List list = C1694LAk.A04;
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            float fA02 = 18k.A02(it.next());
            int i2 = c1694LAk.A01;
            001.A1M(arrayListA02, 1xk.A06(i2, Dhg.A02(fA02, Color.alpha(i2))));
        }
        c1694LAk.setShaderFactory(new C1687LAd(QJb.A1i(arrayListA02), 001.A1W(c1694LAk.A02, 0Rv.A00) != c1694LAk.A03));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1694LAk;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x0171  */
    /* JADX WARN: Code duplicated, block: B:39:0x0177  */
    /* JADX WARN: Code duplicated, block: B:42:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0197  */
    /* JADX WARN: Code duplicated, block: B:49:0x023f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0241  */
    /* JADX WARN: Code duplicated, block: B:52:0x025c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0262  */
    /* JADX WARN: Code duplicated, block: B:54:0x026d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x026e  */
    /* JADX WARN: Code duplicated, block: B:57:0x027a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x028c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:73:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:75:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:78:0x0350  */
    /* JADX WARN: Code duplicated, block: B:79:0x0353  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0171, please report this as an issue */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r63, MM5 mm5) throws 0Up {
        int iA08;
        Integer num;
        Integer num2;
        boolean z;
        boolean zA1W;
        LEI lei;
        20X r13;
        C2458LcP c2458LcP;
        62i r19;
        Function0 function0;
        long jA07;
        Integer num3;
        8er r21;
        Integer num4;
        C1694LAk c1694LAkA03;
        C1694LAk c1694LAkA04;
        1Rt r2;
        ArrayList arrayListA0w;
        int i;
        boolean zA1Q = 18m.A1Q(r63, mm5);
        r63.A09(-222727453, 0);
        try {
            C6557NMf c6557NMfA02 = C6557NMf.A02(this, 88);
            Object[] objArr = 1OA.A00;
            2Vu r59 = Fv5.A0I(r63, c6557NMfA02, objArr);
            r63.A09(-222727452, 0);
            2Vu r57 = C6566NMo.A04(r63, objArr, 66);
            r63.A09(-222727451, 0);
            2Vu r58 = C6566NMo.A04(r63, objArr, 67);
            r63.A09(-222727450, 0);
            float fA01 = Fv8.A01(r63, C6557NMf.A02(r63, 87), new Object[0]);
            r63.A09(-222727449, 0);
            r63.A07();
            r63.A09(-222727448, 0);
            float fA02 = Fv8.A01(r63, new SXb(r63, fA01, 0), new Object[]{Float.valueOf(fA01)});
            float fA04 = mm5.A00().A04(69D.A0h);
            r63.A09(-222727447, 0);
            EnumC4113MCi enumC4113MCi = this.A02;
            long jA08 = AbstractC5343Mmn.A08(mm5, enumC4113MCi.columnSpacing, r63);
            r63.A07();
            float fA05 = mm5.A00().A04(enumC4113MCi.columnSpacing);
            r63.A09(-222727446, 0);
            float fA03 = Fv8.A01(r63, new C6552NMa(r63, fA02, 2), new Object[]{Float.valueOf(fA02)});
            r63.A09(-222727445, 0);
            Float fValueOf = Float.valueOf(fA03);
            Float fValueOf2 = Float.valueOf(fA04);
            float fA06 = Fv8.A01(r63, new C6512NKm(fA03, fA04, 0), new Object[]{fValueOf, fValueOf2});
            r63.A09(-222727444, 0);
            long jA09 = AbstractC5343Mmn.A08(mm5, 69D.A0e, r63);
            r63.A07();
            1PS r6 = r63.A0D;
            1PW r0 = r6.A0E;
            float fA08 = AbstractC1600L6t.A08(r0, zA1Q ? 1 : 0, jA09) / fA01;
            r63.A09(1685383628, 0);
            Float fValueOf3 = Float.valueOf(fA06);
            float fA07 = Fv8.A01(r63, new C6512NKm(fA06, fA08, zA1Q ? 1 : 0), new Object[]{fValueOf3, Float.valueOf(fA08)});
            MAY may = this.A01;
            int iOrdinal = may.ordinal();
            Integer numValueOf = Integer.valueOf(zA1Q ? 1 : 0);
            switch (iOrdinal) {
                case 0:
                case TonePalette.NEUTRAL /* 1 */:
                    r63.A09(1685383629, 0);
                    Float f = (Float) 2Gp.A00(r63, new NLS(numValueOf, this, fA05, fA06, fA04, fA03, 0), new Object[]{fValueOf3, may, fValueOf, fValueOf2, Float.valueOf(fA05)});
                    r63.A07();
                    iA08 = mm5.A00().A08(4MH.A0I);
                    boolean zA01 = 1tf.A01(r6.A0B);
                    r63.A09(1685383630, 0);
                    Vxs vxs = (Vxs) 2Gp.A00(r63, new VvV(this, 76), new Object[]{this.A04});
                    r63.A07();
                    num = this.A06;
                    num2 = 0Rv.A0C;
                    if (num != num2) {
                        z = num == 0Rv.A01;
                    }
                    Integer num5 = 0Rv.A01;
                    zA1W = 001.A1W(num, num5);
                    if (!z || zA1W) {
                        lei = new LEI(this, r57, r58, r59, z, zA1W);
                    } else {
                        lei = null;
                    }
                    r13 = 1Rt.A02;
                    1Rt r27 = 2QL.A0Q(r13, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                    2As r1 = this.A05;
                    c2458LcP = this.A03;
                    if (c2458LcP != null) {
                        r19 = c2458LcP.A00;
                        function0 = c2458LcP.A01;
                    } else {
                        r19 = null;
                        function0 = null;
                    }
                    8ej r23 = 8ei.A00(r63, (1S9) null, 1S9.A06(jA08), (1S9) null, (1S9) null);
                    1S9 r34 = 1S9.A06(jA09);
                    1S9 r35 = 1S9.A06(jA09);
                    jA07 = ANS.A07();
                    04s r3 = r6.A03.A01;
                    XTE xte = r3.A06;
                    boolean z2 = r3.A0O;
                    boolean z3 = r3.A0g;
                    num3 = 0Rv.A00;
                    8ek r9 = Fv3.A0b(r6);
                    8ek.A05(r9, this.A07, C6610NOh.A03(this, 97), L81.A0K(f, this, 0));
                    r21 = new 8er((6C6) null, r23, (5yA) null, lei, (2Cj) null, r27, (2rI) null, (5pK) null, 9Pv.A03(vxs, r6, xte, (5AT) null, r1, (Float) null, 0, Integer.MIN_VALUE, AbstractC1600L6t.A08(r0, zA1Q ? 1 : 0, jA07), false, z2, false, false, z3), r9.A01, r19, (9Ua) null, r34, r35, (1S9) null, (1S9) null, (1S9) null, false, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, function0, (1X4) null, (1X4) null, zA1Q, zA1Q, zA1Q, zA1Q, false);
                    num4 = this.A06;
                    if (num4 == num3) {
                        if (iA08 <= 0) {
                            return r21;
                        }
                        AU4 au4 = AU3.A00;
                        return new 2IP(Fv6.A0U(r13, Fv3.A04(iA08)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r21), false);
                    }
                    int iA01 = Fv5.A01(this.A00, r6);
                    if (4HX.A1X(r59) == zA1Q || num4 != num5 || 4HX.A1X(r58) == zA1Q) {
                        c1694LAkA03 = null;
                    } else {
                        c1694LAkA03 = A03(num3, fA07, iA01, zA01);
                    }
                    if (4HX.A1X(r59) == zA1Q || (!(num4 == num5 || num4 == num2) || 4HX.A1X(r57) == zA1Q)) {
                        c1694LAkA04 = null;
                    } else {
                        c1694LAkA04 = A03(num5, fA07, iA01, zA01);
                    }
                    r2 = 2QL.A0U(r13, 2ZX.A03);
                    if (iA08 > 0) {
                        AU4 au5 = AU3.A00;
                        r2 = Fv6.A0U(r2, Fv3.A04(iA08));
                    }
                    arrayListA0w = 18l.A0w(r21);
                    if (c1694LAkA03 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA03, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0D(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    if (c1694LAkA04 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA04, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0B(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    i = 2;
                    numValueOf = Integer.valueOf(i);
                    r63.A09(1685383629, 0);
                    Float f2 = (Float) 2Gp.A00(r63, new NLS(numValueOf, this, fA05, fA06, fA04, fA03, 0), new Object[]{fValueOf3, may, fValueOf, fValueOf2, Float.valueOf(fA05)});
                    r63.A07();
                    iA08 = mm5.A00().A08(4MH.A0I);
                    boolean zA02 = 1tf.A01(r6.A0B);
                    r63.A09(1685383630, 0);
                    Vxs vxs2 = (Vxs) 2Gp.A00(r63, new VvV(this, 76), new Object[]{this.A04});
                    r63.A07();
                    num = this.A06;
                    num2 = 0Rv.A0C;
                    if (num != num2) {
                        if (num == 0Rv.A01) {
                        }
                    }
                    Integer num6 = 0Rv.A01;
                    zA1W = 001.A1W(num, num6);
                    if (z) {
                        lei = new LEI(this, r57, r58, r59, z, zA1W);
                    } else {
                        lei = new LEI(this, r57, r58, r59, z, zA1W);
                    }
                    r13 = 1Rt.A02;
                    1Rt r28 = 2QL.A0Q(r13, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                    2As r4 = this.A05;
                    c2458LcP = this.A03;
                    if (c2458LcP != null) {
                        r19 = c2458LcP.A00;
                        function0 = c2458LcP.A01;
                    } else {
                        r19 = null;
                        function0 = null;
                    }
                    8ej r24 = 8ei.A00(r63, (1S9) null, 1S9.A06(jA08), (1S9) null, (1S9) null);
                    1S9 r36 = 1S9.A06(jA09);
                    1S9 r37 = 1S9.A06(jA09);
                    jA07 = ANS.A07();
                    04s r5 = r6.A03.A01;
                    XTE xte2 = r5.A06;
                    boolean z4 = r5.A0O;
                    boolean z5 = r5.A0g;
                    num3 = 0Rv.A00;
                    8ek r10 = Fv3.A0b(r6);
                    8ek.A05(r10, this.A07, C6610NOh.A03(this, 97), L81.A0K(f2, this, 0));
                    r21 = new 8er((6C6) null, r24, (5yA) null, lei, (2Cj) null, r28, (2rI) null, (5pK) null, 9Pv.A03(vxs2, r6, xte2, (5AT) null, r4, (Float) null, 0, Integer.MIN_VALUE, AbstractC1600L6t.A08(r0, zA1Q ? 1 : 0, jA07), false, z4, false, false, z5), r10.A01, r19, (9Ua) null, r36, r37, (1S9) null, (1S9) null, (1S9) null, false, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, function0, (1X4) null, (1X4) null, zA1Q, zA1Q, zA1Q, zA1Q, false);
                    num4 = this.A06;
                    if (num4 == num3) {
                        if (iA08 <= 0) {
                            return r21;
                        }
                        AU4 au6 = AU3.A00;
                        return new 2IP(Fv6.A0U(r13, Fv3.A04(iA08)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r21), false);
                    }
                    int iA02 = Fv5.A01(this.A00, r6);
                    if (4HX.A1X(r59) == zA1Q) {
                        c1694LAkA03 = null;
                    } else {
                        c1694LAkA03 = null;
                    }
                    if (4HX.A1X(r59) == zA1Q) {
                        c1694LAkA04 = null;
                    } else {
                        c1694LAkA04 = null;
                    }
                    r2 = 2QL.A0U(r13, 2ZX.A03);
                    if (iA08 > 0) {
                        AU4 au7 = AU3.A00;
                        r2 = Fv6.A0U(r2, Fv3.A04(iA08));
                    }
                    arrayListA0w = 18l.A0w(r21);
                    if (c1694LAkA03 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA03, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0D(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    if (c1694LAkA04 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA04, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0B(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
                case 3:
                    i = 3;
                    numValueOf = Integer.valueOf(i);
                    r63.A09(1685383629, 0);
                    Float f3 = (Float) 2Gp.A00(r63, new NLS(numValueOf, this, fA05, fA06, fA04, fA03, 0), new Object[]{fValueOf3, may, fValueOf, fValueOf2, Float.valueOf(fA05)});
                    r63.A07();
                    iA08 = mm5.A00().A08(4MH.A0I);
                    boolean zA03 = 1tf.A01(r6.A0B);
                    r63.A09(1685383630, 0);
                    Vxs vxs3 = (Vxs) 2Gp.A00(r63, new VvV(this, 76), new Object[]{this.A04});
                    r63.A07();
                    num = this.A06;
                    num2 = 0Rv.A0C;
                    if (num != num2) {
                        if (num == 0Rv.A01) {
                        }
                    }
                    Integer num7 = 0Rv.A01;
                    zA1W = 001.A1W(num, num7);
                    if (z) {
                        lei = new LEI(this, r57, r58, r59, z, zA1W);
                    } else {
                        lei = new LEI(this, r57, r58, r59, z, zA1W);
                    }
                    r13 = 1Rt.A02;
                    1Rt r29 = 2QL.A0Q(r13, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                    2As r7 = this.A05;
                    c2458LcP = this.A03;
                    if (c2458LcP != null) {
                        r19 = c2458LcP.A00;
                        function0 = c2458LcP.A01;
                    } else {
                        r19 = null;
                        function0 = null;
                    }
                    8ej r25 = 8ei.A00(r63, (1S9) null, 1S9.A06(jA08), (1S9) null, (1S9) null);
                    1S9 r38 = 1S9.A06(jA09);
                    1S9 r39 = 1S9.A06(jA09);
                    jA07 = ANS.A07();
                    04s r8 = r6.A03.A01;
                    XTE xte3 = r8.A06;
                    boolean z6 = r8.A0O;
                    boolean z7 = r8.A0g;
                    num3 = 0Rv.A00;
                    8ek r11 = Fv3.A0b(r6);
                    8ek.A05(r11, this.A07, C6610NOh.A03(this, 97), L81.A0K(f3, this, 0));
                    r21 = new 8er((6C6) null, r25, (5yA) null, lei, (2Cj) null, r29, (2rI) null, (5pK) null, 9Pv.A03(vxs3, r6, xte3, (5AT) null, r7, (Float) null, 0, Integer.MIN_VALUE, AbstractC1600L6t.A08(r0, zA1Q ? 1 : 0, jA07), false, z6, false, false, z7), r11.A01, r19, (9Ua) null, r38, r39, (1S9) null, (1S9) null, (1S9) null, false, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, function0, (1X4) null, (1X4) null, zA1Q, zA1Q, zA1Q, zA1Q, false);
                    num4 = this.A06;
                    if (num4 == num3) {
                        if (iA08 <= 0) {
                            return r21;
                        }
                        AU4 au8 = AU3.A00;
                        return new 2IP(Fv6.A0U(r13, Fv3.A04(iA08)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r21), false);
                    }
                    int iA03 = Fv5.A01(this.A00, r6);
                    if (4HX.A1X(r59) == zA1Q) {
                        c1694LAkA03 = null;
                    } else {
                        c1694LAkA03 = null;
                    }
                    if (4HX.A1X(r59) == zA1Q) {
                        c1694LAkA04 = null;
                    } else {
                        c1694LAkA04 = null;
                    }
                    r2 = 2QL.A0U(r13, 2ZX.A03);
                    if (iA08 > 0) {
                        AU4 au9 = AU3.A00;
                        r2 = Fv6.A0U(r2, Fv3.A04(iA08));
                    }
                    arrayListA0w = 18l.A0w(r21);
                    if (c1694LAkA03 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA03, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0D(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    if (c1694LAkA04 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA04, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0B(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
                case 4:
                    i = 4;
                    numValueOf = Integer.valueOf(i);
                    r63.A09(1685383629, 0);
                    Float f4 = (Float) 2Gp.A00(r63, new NLS(numValueOf, this, fA05, fA06, fA04, fA03, 0), new Object[]{fValueOf3, may, fValueOf, fValueOf2, Float.valueOf(fA05)});
                    r63.A07();
                    iA08 = mm5.A00().A08(4MH.A0I);
                    boolean zA04 = 1tf.A01(r6.A0B);
                    r63.A09(1685383630, 0);
                    Vxs vxs4 = (Vxs) 2Gp.A00(r63, new VvV(this, 76), new Object[]{this.A04});
                    r63.A07();
                    num = this.A06;
                    num2 = 0Rv.A0C;
                    if (num != num2) {
                        if (num == 0Rv.A01) {
                        }
                    }
                    Integer num8 = 0Rv.A01;
                    zA1W = 001.A1W(num, num8);
                    if (z) {
                        lei = new LEI(this, r57, r58, r59, z, zA1W);
                    } else {
                        lei = new LEI(this, r57, r58, r59, z, zA1W);
                    }
                    r13 = 1Rt.A02;
                    1Rt r210 = 2QL.A0Q(r13, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                    2As r12 = this.A05;
                    c2458LcP = this.A03;
                    if (c2458LcP != null) {
                        r19 = c2458LcP.A00;
                        function0 = c2458LcP.A01;
                    } else {
                        r19 = null;
                        function0 = null;
                    }
                    8ej r26 = 8ei.A00(r63, (1S9) null, 1S9.A06(jA08), (1S9) null, (1S9) null);
                    1S9 r310 = 1S9.A06(jA09);
                    1S9 r311 = 1S9.A06(jA09);
                    jA07 = ANS.A07();
                    04s r14 = r6.A03.A01;
                    XTE xte4 = r14.A06;
                    boolean z8 = r14.A0O;
                    boolean z9 = r14.A0g;
                    num3 = 0Rv.A00;
                    8ek r15 = Fv3.A0b(r6);
                    8ek.A05(r15, this.A07, C6610NOh.A03(this, 97), L81.A0K(f4, this, 0));
                    r21 = new 8er((6C6) null, r26, (5yA) null, lei, (2Cj) null, r210, (2rI) null, (5pK) null, 9Pv.A03(vxs4, r6, xte4, (5AT) null, r12, (Float) null, 0, Integer.MIN_VALUE, AbstractC1600L6t.A08(r0, zA1Q ? 1 : 0, jA07), false, z8, false, false, z9), r15.A01, r19, (9Ua) null, r310, r311, (1S9) null, (1S9) null, (1S9) null, false, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, function0, (1X4) null, (1X4) null, zA1Q, zA1Q, zA1Q, zA1Q, false);
                    num4 = this.A06;
                    if (num4 == num3) {
                        if (iA08 <= 0) {
                            return r21;
                        }
                        AU4 au10 = AU3.A00;
                        return new 2IP(Fv6.A0U(r13, Fv3.A04(iA08)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r21), false);
                    }
                    int iA04 = Fv5.A01(this.A00, r6);
                    if (4HX.A1X(r59) == zA1Q) {
                        c1694LAkA03 = null;
                    } else {
                        c1694LAkA03 = null;
                    }
                    if (4HX.A1X(r59) == zA1Q) {
                        c1694LAkA04 = null;
                    } else {
                        c1694LAkA04 = null;
                    }
                    r2 = 2QL.A0U(r13, 2ZX.A03);
                    if (iA08 > 0) {
                        AU4 au11 = AU3.A00;
                        r2 = Fv6.A0U(r2, Fv3.A04(iA08));
                    }
                    arrayListA0w = 18l.A0w(r21);
                    if (c1694LAkA03 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA03, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0D(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    if (c1694LAkA04 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA04, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0B(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
                case 5:
                    numValueOf = null;
                    r63.A09(1685383629, 0);
                    Float f5 = (Float) 2Gp.A00(r63, new NLS(numValueOf, this, fA05, fA06, fA04, fA03, 0), new Object[]{fValueOf3, may, fValueOf, fValueOf2, Float.valueOf(fA05)});
                    r63.A07();
                    iA08 = mm5.A00().A08(4MH.A0I);
                    boolean zA05 = 1tf.A01(r6.A0B);
                    r63.A09(1685383630, 0);
                    Vxs vxs5 = (Vxs) 2Gp.A00(r63, new VvV(this, 76), new Object[]{this.A04});
                    r63.A07();
                    num = this.A06;
                    num2 = 0Rv.A0C;
                    if (num != num2) {
                        if (num == 0Rv.A01) {
                        }
                    }
                    Integer num9 = 0Rv.A01;
                    zA1W = 001.A1W(num, num9);
                    if (z) {
                        lei = new LEI(this, r57, r58, r59, z, zA1W);
                    } else {
                        lei = new LEI(this, r57, r58, r59, z, zA1W);
                    }
                    r13 = 1Rt.A02;
                    1Rt r211 = 2QL.A0Q(r13, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
                    2As r16 = this.A05;
                    c2458LcP = this.A03;
                    if (c2458LcP != null) {
                        r19 = c2458LcP.A00;
                        function0 = c2458LcP.A01;
                    } else {
                        r19 = null;
                        function0 = null;
                    }
                    8ej r212 = 8ei.A00(r63, (1S9) null, 1S9.A06(jA08), (1S9) null, (1S9) null);
                    1S9 r312 = 1S9.A06(jA09);
                    1S9 r313 = 1S9.A06(jA09);
                    jA07 = ANS.A07();
                    04s r17 = r6.A03.A01;
                    XTE xte5 = r17.A06;
                    boolean z10 = r17.A0O;
                    boolean z11 = r17.A0g;
                    num3 = 0Rv.A00;
                    8ek r18 = Fv3.A0b(r6);
                    8ek.A05(r18, this.A07, C6610NOh.A03(this, 97), L81.A0K(f5, this, 0));
                    r21 = new 8er((6C6) null, r212, (5yA) null, lei, (2Cj) null, r211, (2rI) null, (5pK) null, 9Pv.A03(vxs5, r6, xte5, (5AT) null, r16, (Float) null, 0, Integer.MIN_VALUE, AbstractC1600L6t.A08(r0, zA1Q ? 1 : 0, jA07), false, z10, false, false, z11), r18.A01, r19, (9Ua) null, r312, r313, (1S9) null, (1S9) null, (1S9) null, false, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, function0, (1X4) null, (1X4) null, zA1Q, zA1Q, zA1Q, zA1Q, false);
                    num4 = this.A06;
                    if (num4 == num3) {
                        if (iA08 <= 0) {
                            return r21;
                        }
                        AU4 au12 = AU3.A00;
                        return new 2IP(Fv6.A0U(r13, Fv3.A04(iA08)), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r21), false);
                    }
                    int iA05 = Fv5.A01(this.A00, r6);
                    if (4HX.A1X(r59) == zA1Q) {
                        c1694LAkA03 = null;
                    } else {
                        c1694LAkA03 = null;
                    }
                    if (4HX.A1X(r59) == zA1Q) {
                        c1694LAkA04 = null;
                    } else {
                        c1694LAkA04 = null;
                    }
                    r2 = 2QL.A0U(r13, 2ZX.A03);
                    if (iA08 > 0) {
                        AU4 au13 = AU3.A00;
                        r2 = Fv6.A0U(r2, Fv3.A04(iA08));
                    }
                    arrayListA0w = 18l.A0w(r21);
                    if (c1694LAkA03 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA03, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0D(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    if (c1694LAkA04 != null) {
                        arrayListA0w.add(new 2IP(4bK.A01(r6, 20Y.A02(c1694LAkA04, 2H1.A00(Fv5.A0P(2QL.A0C(2QL.A0B(2QL.A06(r13), 1S9.A06(jA07)), 1S9.A06(jA07)), fA07))), 0SF.A0V("clipping_mask_transition_key-", A09.getAndIncrement())), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false));
                    }
                    return new 2IP(r2, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
                default:
                    throw 18k.A1A();
            }
        } catch (Throwable th) {
            r63.A07();
            throw th;
        }
    }
}
