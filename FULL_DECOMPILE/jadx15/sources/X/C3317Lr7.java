package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lr7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3317Lr7 extends 1NX {
    public final CharSequence A00;
    public final Integer A01;
    public final Function0 A02;
    public final List A03;

    public C3317Lr7(CharSequence charSequence, Integer num, List list, Function0 function0) {
        csz.A0g(list);
        this.A01 = num;
        this.A02 = function0;
        this.A00 = charSequence;
        this.A03 = list;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public 1Jx render(2Gk r38) throws 0Up {
        C3430Lsw c3430Lsw;
        int i;
        boolean z;
        C3429Lsv c3429Lsv;
        csz.A0q(r38, 0);
        AbstractC5253Mkf.A00(r38);
        CharSequence charSequence = this.A00;
        if (charSequence != null) {
            Integer num = 0Rv.A0Y;
            3IL r26 = 3IL.A0W;
            long jA09 = 2J6.A09();
            c3430Lsw = new C3430Lsw(r26, null, 1QN.A07, charSequence, num, 2, jA09, jA09, false);
        } else {
            c3430Lsw = null;
        }
        List listA1S = this.A03;
        int size = listA1S.size();
        if (charSequence != null) {
            i = charSequence.length() == 0 ? 3 : 2;
        }
        if (charSequence == null || charSequence.length() == 0) {
            z = size <= i;
        }
        boolean z2 = (charSequence == null || charSequence.length() == 0 || size > i) ? false : true;
        if (!z && !z2) {
            listA1S = QJb.A1S(listA1S, i);
        }
        Integer num2 = this.A01;
        Integer num3 = 0Rv.A00;
        int i2 = 0;
        boolean zA1O = 18m.A1O(num2, num3);
        int size2 = listA1S.size();
        if (zA1O) {
            if (size2 > 1) {
                i2 = size2 * 40;
            } else {
                i2 = 40;
            }
        } else if (size2 != 0) {
            if (size2 == 1) {
                i2 = 40;
            } else {
                i2 = size2 * 40;
            }
        }
        20X r2 = 1Rt.A02;
        1Rt r11 = Fv5.A0P(r2, i2);
        EnumC4249MHy enumC4249MHy = EnumC4249MHy.FILLED;
        long jA0G = 2J6.A0G();
        1Rt r18 = AbstractC5321MmQ.A06(null, null, null, 1S9.A06(jA0G), null, null, null);
        int iIntValue = num2.intValue();
        if (iIntValue == 0) {
            c3429Lsv = null;
        } else if (iIntValue == 1) {
            c3429Lsv = new C3429Lsv(adx.A02, adx.A03, EnumC4247MHw.SIZE_24, enumC4249MHy, r18, num3, 2ZT.A0I(r38, 2132033012), this.A02, true);
        } else {
            if (iIntValue != 2) {
                throw 18k.A1A();
            }
            c3429Lsv = new C3429Lsv(adx.A0a, null, EnumC4247MHw.SIZE_24, enumC4249MHy, r18, num3, 2ZT.A0I(r38, 2132033013), this.A02, true);
        }
        2JV r10 = new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, ANS.A0v(c3429Lsv), false);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = listA1S.iterator();
        while (it.hasNext()) {
            arrayListA0z.add(((NSV) it.next()).BJg(jA0G));
        }
        2JV r3 = new 2JV(r11, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        1Rt r4 = Fv5.A0U(r2, 52);
        Float fA0d = 7Bs.A0d();
        1Rt r22 = 2QL.A0Q(r4, (1S9) null, fA0d, (Float) null, (Float) null);
        2JS r15 = 2JS.A04;
        ArrayList arrayListA0w = 18l.A0w(r10);
        arrayListA0w.add(new 2JV(2Jv.A0A(20Y.A0f(2H1.A0U(2QL.A0Q(r2, (1S9) null, fA0d, (Float) null, (Float) null), Fv5.A0t()), true), true), (1S9) null, (1S9) null, (1S9) null, r15, (2JS) null, 2JR.A03, (5tT) null, (String) null, ANS.A0v(c3430Lsw), false));
        arrayListA0w.add(r3);
        return new 2JV(r22, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r15, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
    }
}
