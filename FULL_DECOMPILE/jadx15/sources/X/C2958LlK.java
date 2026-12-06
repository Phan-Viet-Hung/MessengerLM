package X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2958LlK extends 1NX {
    public 1Rt A00;
    public C4414MOp A01;
    public List A02;
    public Function1 A03;
    public boolean A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:101:? A[LOOP:1: B:25:0x0084->B:101:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x017b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:78:0x0201  */
    /* JADX WARN: Code duplicated, block: B:80:0x0205  */
    /* JADX WARN: Code duplicated, block: B:82:0x023c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0247  */
    /* JADX WARN: Code duplicated, block: B:85:0x024b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x009a A[EDGE_INSN: B:97:0x009a->B:29:0x009a BREAK  A[LOOP:0: B:16:0x0060->B:98:0x0060, LOOP_LABEL: LOOP:0: B:16:0x0060->B:98:0x0060], SYNTHETIC] */
    public 1Jx render(2Gk r34) throws 0S4 {
        String str;
        Number numberA0m;
        Iterator it;
        Object next;
        MPK mpk;
        String str2;
        Number numberA0m2;
        int iFzs;
        int iFzs2;
        int iIntValue;
        1Rt r14;
        ArrayList arrayListA0z;
        int i;
        int i2;
        boolean zA0q;
        C4414MOp c4414MOp;
        Function1 function1;
        1Rt r6;
        MPK mpk2;
        Iterable iterable;
        Iterator it2;
        csz.A0q(r34, 0);
        r34.A09(1599600370, 0);
        try {
            C1618L7l c1618L7lA04 = C1618L7l.A04(this, 15);
            Object[] objArr = 1OA.A00;
            2Vu r3 = Fv5.A0I(r34, c1618L7lA04, objArr);
            r34.A09(1599600371, 0);
            2Vu r5 = C6567NMp.A04(r34, objArr, 47);
            r34.A09(1599600372, 0);
            2np r24 = C6567NMp.A02(r34, 46);
            r34.A09(1599600373, 0);
            2Vu r15 = C6567NMp.A05(r34, objArr, 49);
            List list = (List) r3.getValue();
            List list2 = this.A02;
            MPK mpkA01 = AbstractC5272Mky.A01(list, list2);
            if (mpkA01 != null) {
                str = mpkA01.A01;
                numberA0m = str != null ? 18k.A0m(str, (java.util.Map) r15.getValue()) : null;
                it = list2.iterator();
                loop0: while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    mpk2 = (MPK) next;
                    iterable = (Iterable) r3.getValue();
                    if ((iterable instanceof Collection) || !18k.A1X(iterable)) {
                        it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            if (csz.areEqual(((MPK) it2.next()).A01, mpk2.A01)) {
                                break loop0;
                            }
                        }
                    }
                }
                mpk = (MPK) next;
                if (mpk != null) {
                    str2 = mpk.A01;
                    numberA0m2 = str2 != null ? 18k.A0m(str2, (java.util.Map) r15.getValue()) : null;
                    if (str != null && str.equals(r5.getValue())) {
                        numberA0m = 0;
                    }
                    if (numberA0m != null || (str2 != null && numberA0m2 == null)) {
                        numberA0m = null;
                        str2 = null;
                    }
                    long jA0H = 2J6.A0H();
                    iFzs = r34.Fzs(jA0H);
                    iFzs2 = r34.Fzs(jA0H);
                    if (numberA0m2 != null || (iIntValue = numberA0m2.intValue()) <= 0) {
                        iIntValue = iFzs2;
                    }
                    r34.A09(1599600374, 0);
                    Handler handler = (Handler) C6567NMp.A06(r34, new Object[0], 48);
                    r34.A07();
                    r34.A09(1599600375, 0);
                    List listA15 = Fv6.A15(r34, C1618L7l.A04(this, 16), new Object[]{list2});
                    r34.A09(1599600376, 0);
                    2Vw.A00(r34, new C6516NKq(str2, r5, 12), new Object[]{str2});
                    r34.A07();
                    r34.A09(1599600377, 0);
                    C1664L9f.A04(r34, r3, this, new Object[]{list2}, 145);
                    r34.A07();
                    r34.A09(1599600378, 0);
                    2Vw.A00(r34, new Fe2(listA15, r15, str, 41), new Object[]{listA15, str});
                    r34.A07();
                    r34.A09(1599600379, 0);
                    2Vw.A00(r34, new NMQ(handler, r3, r15, numberA0m, str, 3), new Object[]{str, Boolean.valueOf(001.A1U(numberA0m))});
                    r34.A07();
                    if (list2.isEmpty()) {
                        return AbstractC1600L6t.A0P();
                    }
                    r14 = 1Rt.A02;
                    1Rt r21 = 20Y.A0c(2H1.A02(r14), false).A00(3FT.A01(r14, new C5919Mxg(r24), new Object[]{"host_owned_caption_deck_root"})).A00(this.A00);
                    arrayListA0z = 001.A0z();
                    i = 0;
                    for (Object obj : list2) {
                        i2 = i + 1;
                        if (i < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        MPK mpk3 = (MPK) obj;
                        zA0q = 002.A0q(i, 18k.A0C(list2));
                        String str3 = mpk3.A01;
                        boolean zAreEqual = csz.areEqual(str3, str2);
                        1Rt r18 = 3FT.A01(r14, new C5934Mxv(r24, r15, mpk3, zAreEqual), new Object[]{str3, Boolean.valueOf(zAreEqual)});
                        String strA0b = 0SF.A0b("caption_deck_item_", str3);
                        c4414MOp = this.A01;
                        MQA mqaA00 = AbstractC5272Mky.A00(c4414MOp, mpk3.A00);
                        float f = c4414MOp.A00;
                        boolean z = this.A04;
                        if (zA0q) {
                            function1 = this.A03;
                        } else {
                            function1 = null;
                        }
                        if (i == 0) {
                            r6 = r14;
                        } else {
                            r6 = 2H1.A0N(r14, Fv7.A0x(c4414MOp.A01));
                        }
                        1Rt r0 = r6.A00(r18);
                        csz.A0g(mqaA00);
                        C3125Lo1 c3125Lo1 = new C3125Lo1();
                        c3125Lo1.A05 = mpk3;
                        c3125Lo1.A08 = true;
                        c3125Lo1.A07 = zA0q;
                        c3125Lo1.A04 = mqaA00;
                        c3125Lo1.A00 = f;
                        c3125Lo1.A09 = z;
                        c3125Lo1.A06 = function1;
                        c3125Lo1.A01 = iFzs;
                        c3125Lo1.A02 = 0;
                        c3125Lo1.A03 = r0;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AjZ.A00(c3125Lo1, strA0b);
                        arrayListA0z.add(c3125Lo1);
                        i = i2;
                    }
                    if (mpkA01 != null && numberA0m != null) {
                        String strA0b2 = 0SF.A0b("caption_deck_item_", mpkA01.A01);
                        C4414MOp c4414MOp2 = this.A01;
                        MQA mqaA01 = AbstractC5272Mky.A00(c4414MOp2, mpkA01.A00);
                        float f2 = c4414MOp2.A00;
                        boolean z2 = this.A04;
                        1Rt r10 = 2QL.A06(r14);
                        long jA06 = Fv5.A06(numberA0m.intValue());
                        long jA07 = ANS.A07();
                        1Rt r2 = 2QL.A0N(r10, 1S9.A06(jA07), 1S9.A06(jA06), 1S9.A06(jA07));
                        csz.A0g(mqaA01);
                        C3125Lo1 c3125Lo2 = new C3125Lo1();
                        c3125Lo2.A05 = mpkA01;
                        c3125Lo2.A08 = false;
                        c3125Lo2.A07 = false;
                        c3125Lo2.A04 = mqaA01;
                        c3125Lo2.A00 = f2;
                        c3125Lo2.A09 = z2;
                        c3125Lo2.A06 = null;
                        c3125Lo2.A01 = iFzs;
                        c3125Lo2.A02 = iIntValue;
                        c3125Lo2.A03 = r2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AjZ.A00(c3125Lo2, strA0b2);
                        arrayListA0z.add(c3125Lo2);
                    }
                    return Fv5.A0d(r21, arrayListA0z, false);
                }
                str2 = null;
                if (str != null) {
                    numberA0m = 0;
                }
                if (numberA0m != null) {
                    numberA0m = null;
                    str2 = null;
                } else {
                    numberA0m = null;
                    str2 = null;
                }
                long jA0H2 = 2J6.A0H();
                iFzs = r34.Fzs(jA0H2);
                iFzs2 = r34.Fzs(jA0H2);
                if (numberA0m2 != null) {
                    iIntValue = iFzs2;
                } else {
                    iIntValue = iFzs2;
                }
                r34.A09(1599600374, 0);
                Handler handler2 = (Handler) C6567NMp.A06(r34, new Object[0], 48);
                r34.A07();
                r34.A09(1599600375, 0);
                List listA16 = Fv6.A15(r34, C1618L7l.A04(this, 16), new Object[]{list2});
                r34.A09(1599600376, 0);
                2Vw.A00(r34, new C6516NKq(str2, r5, 12), new Object[]{str2});
                r34.A07();
                r34.A09(1599600377, 0);
                C1664L9f.A04(r34, r3, this, new Object[]{list2}, 145);
                r34.A07();
                r34.A09(1599600378, 0);
                2Vw.A00(r34, new Fe2(listA16, r15, str, 41), new Object[]{listA16, str});
                r34.A07();
                r34.A09(1599600379, 0);
                2Vw.A00(r34, new NMQ(handler2, r3, r15, numberA0m, str, 3), new Object[]{str, Boolean.valueOf(001.A1U(numberA0m))});
                r34.A07();
                if (list2.isEmpty()) {
                    return AbstractC1600L6t.A0P();
                }
                r14 = 1Rt.A02;
                1Rt r22 = 20Y.A0c(2H1.A02(r14), false).A00(3FT.A01(r14, new C5919Mxg(r24), new Object[]{"host_owned_caption_deck_root"})).A00(this.A00);
                arrayListA0z = 001.A0z();
                i = 0;
                while (r20.hasNext()) {
                    i2 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    MPK mpk4 = (MPK) obj;
                    zA0q = 002.A0q(i, 18k.A0C(list2));
                    String str4 = mpk4.A01;
                    boolean zAreEqual2 = csz.areEqual(str4, str2);
                    1Rt r19 = 3FT.A01(r14, new C5934Mxv(r24, r15, mpk4, zAreEqual2), new Object[]{str4, Boolean.valueOf(zAreEqual2)});
                    String strA0b3 = 0SF.A0b("caption_deck_item_", str4);
                    c4414MOp = this.A01;
                    MQA mqaA02 = AbstractC5272Mky.A00(c4414MOp, mpk4.A00);
                    float f3 = c4414MOp.A00;
                    boolean z3 = this.A04;
                    if (zA0q) {
                        function1 = this.A03;
                    } else {
                        function1 = null;
                    }
                    if (i == 0) {
                        r6 = r14;
                    } else {
                        r6 = 2H1.A0N(r14, Fv7.A0x(c4414MOp.A01));
                    }
                    1Rt r1 = r6.A00(r19);
                    csz.A0g(mqaA02);
                    C3125Lo1 c3125Lo3 = new C3125Lo1();
                    c3125Lo3.A05 = mpk4;
                    c3125Lo3.A08 = true;
                    c3125Lo3.A07 = zA0q;
                    c3125Lo3.A04 = mqaA02;
                    c3125Lo3.A00 = f3;
                    c3125Lo3.A09 = z3;
                    c3125Lo3.A06 = function1;
                    c3125Lo3.A01 = iFzs;
                    c3125Lo3.A02 = 0;
                    c3125Lo3.A03 = r1;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AjZ.A00(c3125Lo3, strA0b3);
                    arrayListA0z.add(c3125Lo3);
                    i = i2;
                }
                if (mpkA01 != null) {
                    String strA0b4 = 0SF.A0b("caption_deck_item_", mpkA01.A01);
                    C4414MOp c4414MOp3 = this.A01;
                    MQA mqaA03 = AbstractC5272Mky.A00(c4414MOp3, mpkA01.A00);
                    float f4 = c4414MOp3.A00;
                    boolean z4 = this.A04;
                    1Rt r11 = 2QL.A06(r14);
                    long jA08 = Fv5.A06(numberA0m.intValue());
                    long jA09 = ANS.A07();
                    1Rt r4 = 2QL.A0N(r11, 1S9.A06(jA09), 1S9.A06(jA08), 1S9.A06(jA09));
                    csz.A0g(mqaA03);
                    C3125Lo1 c3125Lo4 = new C3125Lo1();
                    c3125Lo4.A05 = mpkA01;
                    c3125Lo4.A08 = false;
                    c3125Lo4.A07 = false;
                    c3125Lo4.A04 = mqaA03;
                    c3125Lo4.A00 = f4;
                    c3125Lo4.A09 = z4;
                    c3125Lo4.A06 = null;
                    c3125Lo4.A01 = iFzs;
                    c3125Lo4.A02 = iIntValue;
                    c3125Lo4.A03 = r4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AjZ.A00(c3125Lo4, strA0b4);
                    arrayListA0z.add(c3125Lo4);
                }
                return Fv5.A0d(r22, arrayListA0z, false);
            }
            str = null;
            it = list2.iterator();
            loop0: while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                mpk2 = (MPK) next;
                iterable = (Iterable) r3.getValue();
                if (iterable instanceof Collection) {
                }
                it2 = iterable.iterator();
                while (it2.hasNext()) {
                    if (csz.areEqual(((MPK) it2.next()).A01, mpk2.A01)) {
                        break loop0;
                        break loop0;
                    }
                }
            }
            mpk = (MPK) next;
            if (mpk != null) {
                str2 = mpk.A01;
                if (str2 != null) {
                }
                if (str != null) {
                    numberA0m = 0;
                }
                if (numberA0m != null) {
                    numberA0m = null;
                    str2 = null;
                } else {
                    numberA0m = null;
                    str2 = null;
                }
                long jA0H3 = 2J6.A0H();
                iFzs = r34.Fzs(jA0H3);
                iFzs2 = r34.Fzs(jA0H3);
                if (numberA0m2 != null) {
                    iIntValue = iFzs2;
                } else {
                    iIntValue = iFzs2;
                }
                r34.A09(1599600374, 0);
                Handler handler3 = (Handler) C6567NMp.A06(r34, new Object[0], 48);
                r34.A07();
                r34.A09(1599600375, 0);
                List listA17 = Fv6.A15(r34, C1618L7l.A04(this, 16), new Object[]{list2});
                r34.A09(1599600376, 0);
                2Vw.A00(r34, new C6516NKq(str2, r5, 12), new Object[]{str2});
                r34.A07();
                r34.A09(1599600377, 0);
                C1664L9f.A04(r34, r3, this, new Object[]{list2}, 145);
                r34.A07();
                r34.A09(1599600378, 0);
                2Vw.A00(r34, new Fe2(listA17, r15, str, 41), new Object[]{listA17, str});
                r34.A07();
                r34.A09(1599600379, 0);
                2Vw.A00(r34, new NMQ(handler3, r3, r15, numberA0m, str, 3), new Object[]{str, Boolean.valueOf(001.A1U(numberA0m))});
                r34.A07();
                if (list2.isEmpty()) {
                    return AbstractC1600L6t.A0P();
                }
                r14 = 1Rt.A02;
                1Rt r23 = 20Y.A0c(2H1.A02(r14), false).A00(3FT.A01(r14, new C5919Mxg(r24), new Object[]{"host_owned_caption_deck_root"})).A00(this.A00);
                arrayListA0z = 001.A0z();
                i = 0;
                while (r20.hasNext()) {
                    i2 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    MPK mpk5 = (MPK) obj;
                    zA0q = 002.A0q(i, 18k.A0C(list2));
                    String str5 = mpk5.A01;
                    boolean zAreEqual3 = csz.areEqual(str5, str2);
                    1Rt r110 = 3FT.A01(r14, new C5934Mxv(r24, r15, mpk5, zAreEqual3), new Object[]{str5, Boolean.valueOf(zAreEqual3)});
                    String strA0b5 = 0SF.A0b("caption_deck_item_", str5);
                    c4414MOp = this.A01;
                    MQA mqaA04 = AbstractC5272Mky.A00(c4414MOp, mpk5.A00);
                    float f5 = c4414MOp.A00;
                    boolean z5 = this.A04;
                    if (zA0q) {
                        function1 = this.A03;
                    } else {
                        function1 = null;
                    }
                    if (i == 0) {
                        r6 = r14;
                    } else {
                        r6 = 2H1.A0N(r14, Fv7.A0x(c4414MOp.A01));
                    }
                    1Rt r7 = r6.A00(r110);
                    csz.A0g(mqaA04);
                    C3125Lo1 c3125Lo5 = new C3125Lo1();
                    c3125Lo5.A05 = mpk5;
                    c3125Lo5.A08 = true;
                    c3125Lo5.A07 = zA0q;
                    c3125Lo5.A04 = mqaA04;
                    c3125Lo5.A00 = f5;
                    c3125Lo5.A09 = z5;
                    c3125Lo5.A06 = function1;
                    c3125Lo5.A01 = iFzs;
                    c3125Lo5.A02 = 0;
                    c3125Lo5.A03 = r7;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AjZ.A00(c3125Lo5, strA0b5);
                    arrayListA0z.add(c3125Lo5);
                    i = i2;
                }
                if (mpkA01 != null) {
                    String strA0b6 = 0SF.A0b("caption_deck_item_", mpkA01.A01);
                    C4414MOp c4414MOp4 = this.A01;
                    MQA mqaA05 = AbstractC5272Mky.A00(c4414MOp4, mpkA01.A00);
                    float f6 = c4414MOp4.A00;
                    boolean z6 = this.A04;
                    1Rt r12 = 2QL.A06(r14);
                    long jA010 = Fv5.A06(numberA0m.intValue());
                    long jA011 = ANS.A07();
                    1Rt r8 = 2QL.A0N(r12, 1S9.A06(jA011), 1S9.A06(jA010), 1S9.A06(jA011));
                    csz.A0g(mqaA05);
                    C3125Lo1 c3125Lo6 = new C3125Lo1();
                    c3125Lo6.A05 = mpkA01;
                    c3125Lo6.A08 = false;
                    c3125Lo6.A07 = false;
                    c3125Lo6.A04 = mqaA05;
                    c3125Lo6.A00 = f6;
                    c3125Lo6.A09 = z6;
                    c3125Lo6.A06 = null;
                    c3125Lo6.A01 = iFzs;
                    c3125Lo6.A02 = iIntValue;
                    c3125Lo6.A03 = r8;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AjZ.A00(c3125Lo6, strA0b6);
                    arrayListA0z.add(c3125Lo6);
                }
                return Fv5.A0d(r23, arrayListA0z, false);
            }
            str2 = null;
            if (str != null) {
                numberA0m = 0;
            }
            if (numberA0m != null) {
                numberA0m = null;
                str2 = null;
            } else {
                numberA0m = null;
                str2 = null;
            }
            long jA0H4 = 2J6.A0H();
            iFzs = r34.Fzs(jA0H4);
            iFzs2 = r34.Fzs(jA0H4);
            if (numberA0m2 != null) {
                iIntValue = iFzs2;
            } else {
                iIntValue = iFzs2;
            }
            r34.A09(1599600374, 0);
            Handler handler4 = (Handler) C6567NMp.A06(r34, new Object[0], 48);
            r34.A07();
            r34.A09(1599600375, 0);
            List listA18 = Fv6.A15(r34, C1618L7l.A04(this, 16), new Object[]{list2});
            r34.A09(1599600376, 0);
            2Vw.A00(r34, new C6516NKq(str2, r5, 12), new Object[]{str2});
            r34.A07();
            r34.A09(1599600377, 0);
            C1664L9f.A04(r34, r3, this, new Object[]{list2}, 145);
            r34.A07();
            r34.A09(1599600378, 0);
            2Vw.A00(r34, new Fe2(listA18, r15, str, 41), new Object[]{listA18, str});
            r34.A07();
            r34.A09(1599600379, 0);
            2Vw.A00(r34, new NMQ(handler4, r3, r15, numberA0m, str, 3), new Object[]{str, Boolean.valueOf(001.A1U(numberA0m))});
            r34.A07();
            if (list2.isEmpty()) {
                return AbstractC1600L6t.A0P();
            }
            r14 = 1Rt.A02;
            1Rt r25 = 20Y.A0c(2H1.A02(r14), false).A00(3FT.A01(r14, new C5919Mxg(r24), new Object[]{"host_owned_caption_deck_root"})).A00(this.A00);
            arrayListA0z = 001.A0z();
            i = 0;
            while (r20.hasNext()) {
                i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                MPK mpk6 = (MPK) obj;
                zA0q = 002.A0q(i, 18k.A0C(list2));
                String str6 = mpk6.A01;
                boolean zAreEqual4 = csz.areEqual(str6, str2);
                1Rt r111 = 3FT.A01(r14, new C5934Mxv(r24, r15, mpk6, zAreEqual4), new Object[]{str6, Boolean.valueOf(zAreEqual4)});
                String strA0b7 = 0SF.A0b("caption_deck_item_", str6);
                c4414MOp = this.A01;
                MQA mqaA06 = AbstractC5272Mky.A00(c4414MOp, mpk6.A00);
                float f7 = c4414MOp.A00;
                boolean z7 = this.A04;
                if (zA0q) {
                    function1 = this.A03;
                } else {
                    function1 = null;
                }
                if (i == 0) {
                    r6 = r14;
                } else {
                    r6 = 2H1.A0N(r14, Fv7.A0x(c4414MOp.A01));
                }
                1Rt r9 = r6.A00(r111);
                csz.A0g(mqaA06);
                C3125Lo1 c3125Lo7 = new C3125Lo1();
                c3125Lo7.A05 = mpk6;
                c3125Lo7.A08 = true;
                c3125Lo7.A07 = zA0q;
                c3125Lo7.A04 = mqaA06;
                c3125Lo7.A00 = f7;
                c3125Lo7.A09 = z7;
                c3125Lo7.A06 = function1;
                c3125Lo7.A01 = iFzs;
                c3125Lo7.A02 = 0;
                c3125Lo7.A03 = r9;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                AjZ.A00(c3125Lo7, strA0b7);
                arrayListA0z.add(c3125Lo7);
                i = i2;
            }
            if (mpkA01 != null) {
                String strA0b8 = 0SF.A0b("caption_deck_item_", mpkA01.A01);
                C4414MOp c4414MOp5 = this.A01;
                MQA mqaA07 = AbstractC5272Mky.A00(c4414MOp5, mpkA01.A00);
                float f8 = c4414MOp5.A00;
                boolean z8 = this.A04;
                1Rt r13 = 2QL.A06(r14);
                long jA012 = Fv5.A06(numberA0m.intValue());
                long jA013 = ANS.A07();
                1Rt r16 = 2QL.A0N(r13, 1S9.A06(jA013), 1S9.A06(jA012), 1S9.A06(jA013));
                csz.A0g(mqaA07);
                C3125Lo1 c3125Lo8 = new C3125Lo1();
                c3125Lo8.A05 = mpkA01;
                c3125Lo8.A08 = false;
                c3125Lo8.A07 = false;
                c3125Lo8.A04 = mqaA07;
                c3125Lo8.A00 = f8;
                c3125Lo8.A09 = z8;
                c3125Lo8.A06 = null;
                c3125Lo8.A01 = iFzs;
                c3125Lo8.A02 = iIntValue;
                c3125Lo8.A03 = r16;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                AjZ.A00(c3125Lo8, strA0b8);
                arrayListA0z.add(c3125Lo8);
            }
            return Fv5.A0d(r25, arrayListA0z, false);
        } catch (Throwable th) {
            r34.A07();
            throw th;
        }
    }
}
