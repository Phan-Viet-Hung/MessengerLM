package X;

import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDU extends ViewModel {
    public fko A00;
    public C5280Ml7 A01;
    public InterfaceC6672NQs A02;
    public C2391LbE A03;
    public LcV A04;
    public 9RY A05;
    public C6403NEb A06;
    public N5W A07;
    public String A08;
    public String A09;
    public List A0A;
    public Yoq A0B;
    public Yoq A0C;
    public Yoq A0D;
    public Fuk A0E;
    public Fuk A0F;
    public Fuk A0G;
    public boolean A0H;

    public static final MC2 A00(LDU ldu) {
        C2392LbF c2392LbF = (C2392LbF) ((5Bo) ldu.A0G.getValue()).A04.get(ldu.A09);
        if (c2392LbF != null) {
            return c2392LbF.A01;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    public static final 69K A01(69K r12, List list) {
        int iIntValue;
        java.util.Map map = r12.A04;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator itA17 = 001.A17(map);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            int iA00 = 001.A00(entryA1A.getKey());
            int iA01 = 001.A00(entryA1A.getValue());
            if (iA00 >= 0 && iA00 < list.size() && iA01 >= 0 && iA01 < 7Bt.A0A(list, iA00)) {
                002.A0j(linkedHashMapA13, entryA1A);
            }
        }
        Integer num = r12.A00;
        if (num == null || (iIntValue = num.intValue()) < 0 || iIntValue >= list.size()) {
            num = null;
        }
        Integer num2 = r12.A02;
        Integer num3 = r12.A01;
        boolean z = r12.A05;
        boolean z2 = r12.A06;
        String str = r12.A03;
        csz.A0n(linkedHashMapA13);
        69K r4 = new 69K(num, num2, num3, str, linkedHashMapA13, z, z2);
        int iA02 = AbstractC4500MSb.A00(r12);
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            if (z2 || iA02 < 0 || iA02 >= list.size() || iA02 != AbstractC4500MSb.A00(r4) || iIntValue2 < 0 || iIntValue2 >= 7Bt.A0A(list, iA02)) {
                num2 = null;
            }
        } else {
            num2 = null;
        }
        java.util.Map map2 = r4.A04;
        Integer num4 = r4.A00;
        Integer num5 = r4.A01;
        boolean z3 = r4.A05;
        boolean z4 = r4.A06;
        String str2 = r4.A03;
        csz.A0n(map2);
        return new 69K(num4, num2, num5, str2, map2, z3, z4);
    }

    public static final void A02(C2391LbE c2391LbE, LDU ldu) {
        Dhi.A1G(false, ldu.A0B);
        ldu.A03 = c2391LbE;
        A04(ldu);
    }

    public static final void A03(LDU ldu) {
        ArrayList arrayListA02;
        List list;
        69K r3 = (69K) ((5Bo) ldu.A0G.getValue()).A05.get(ldu.A09);
        if (r3 != null) {
            N5W n5w = ldu.A07;
            if (n5w == null || (list = n5w.A02) == null) {
                arrayListA02 = QJa.A00;
            } else {
                arrayListA02 = 39B.A02(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    001.A1M(arrayListA02, ((MPU) it.next()).A04.size());
                }
            }
            69K r2 = A01(r3, arrayListA02);
            List list2 = ldu.A0A;
            Number number = (Number) QJb.A13(list2, AbstractC5192Mic.A00(r2, list2));
            if (number != null) {
                int iIntValue = number.intValue();
                Integer num = r2.A02;
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    if (iIntValue == AbstractC4500MSb.A00(r2)) {
                        C5280Ml7 c5280Ml7 = ldu.A01;
                        LcV lcV = ldu.A04;
                        String str = ldu.A08;
                        csz.A0q(lcV, 0);
                        if (iIntValue < 0 || iIntValue2 < 0) {
                            return;
                        }
                        C5280Ml7.A01(c5280Ml7, lcV, new NMz(iIntValue, iIntValue2, str), false);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x035a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0396  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fb  */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03e9, code lost:
    
        if (r0 < r4) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (X.18n.A1W(r4.A01.A01, r1) == true) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x016e, code lost:
    
        if (X.18m.A1V(r14, true) != false) goto L40;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x00dd, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void A04(X.LDU r30) {
        /*
            Method dump skipped, instruction units count: 1168
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.LDU.A04(X.LDU):void");
    }

    public static void A05(LDU ldu, Integer num, Integer num2) {
        C2391LbE c2391LbE = new C2391LbE();
        c2391LbE.A00 = num;
        c2391LbE.A01 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02(c2391LbE, ldu);
    }

    public final 69K A06() {
        ArrayList arrayListA02;
        List list;
        69K r3 = (69K) ((5Bo) this.A0G.getValue()).A05.get(this.A09);
        if (r3 == null) {
            r3 = new 69K((Integer) null, (Integer) null, (Integer) null, (String) null, 4NS.A0N(), false, false);
        }
        N5W n5w = this.A07;
        if (n5w == null || (list = n5w.A02) == null) {
            arrayListA02 = QJa.A00;
        } else {
            arrayListA02 = 39B.A02(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                001.A1M(arrayListA02, ((MPU) it.next()).A04.size());
            }
        }
        69K r4 = A01(r3, arrayListA02);
        List list2 = this.A0A;
        Number number = (Number) QJb.A13(list2, AbstractC5192Mic.A00(r4, list2));
        Integer num = r4.A02;
        if (number == null) {
            return r4;
        }
        if (number.intValue() != AbstractC4500MSb.A00(r4) || num == null) {
            return r4;
        }
        java.util.Map mapA0o = Dhh.A0o(number, num, r4.A04);
        Integer num2 = r4.A00;
        Integer num3 = r4.A01;
        boolean z = r4.A05;
        boolean z2 = r4.A06;
        String str = r4.A03;
        csz.A0n(mapA0o);
        return new 69K(num2, num, num3, str, mapA0o, z, z2);
    }

    public final boolean A07() {
        String str;
        69K r0 = (69K) ((5Bo) this.A0G.getValue()).A05.get(this.A09);
        return (r0 == null || (str = r0.A03) == null || !(str.equals(this.A08) ^ true)) ? false : true;
    }

    public final boolean A08() {
        String str;
        return (this.A07 == null || this.A0A.isEmpty() || (str = this.A04.A01) == null || str.length() == 0) ? false : true;
    }

    public final boolean A09() {
        return A08() && ((5Bo) this.A0G.getValue()).A02 == 0Rv.A0C;
    }

    public void onCleared() {
        this.A05.FVH(this.A00);
    }
}
