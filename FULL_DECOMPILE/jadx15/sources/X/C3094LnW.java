package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LnW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3094LnW extends 1NX {
    public InterfaceC6707NSb A00;
    public 69K A01;
    public C6403NEb A02;
    public N5W A03;
    public List A04;
    public Function1 A05;
    public C5309Mm7 A06;
    public boolean A07;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:17:0x007a  */
    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:33:0x015a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0166  */
    /* JADX WARN: Code duplicated, block: B:41:0x017a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0188  */
    /* JADX WARN: Code duplicated, block: B:45:0x018f  */
    /* JADX WARN: Code duplicated, block: B:48:0x019a  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:53:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:82:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0188, please report this as an issue */
    public 1Jx render(2Gk r49) throws 0S4 {
        C6403NEb c6403NEb;
        String str;
        int i;
        int i2;
        double dA03;
        MPU mpu;
        InterfaceC6707NSb interfaceC6707NSb;
        C5309Mm7 c5309Mm7;
        Integer num;
        ArrayList arrayListA0z;
        Integer num2;
        Integer num3;
        Integer numA01;
        Iterator it;
        C4853Mck c4853Mck;
        int iA03;
        boolean z;
        Number number;
        boolean z2;
        int iIntValue;
        20X r1 = Fv3.A0S(r49, 0);
        ArrayList arrayListA0z2 = 001.A0z();
        List list = this.A04;
        ArrayList arrayListA0z3 = 001.A0z();
        for (Object obj : list) {
            int iA00 = 001.A00(obj);
            if (iA00 >= 0 && iA00 < this.A03.A02.size()) {
                arrayListA0z3.add(obj);
            }
        }
        N5W n5w = this.A03;
        69K r0 = this.A01;
        csz.A0q(n5w, 0);
        csz.A0o(r0);
        int i3 = 0;
        if ((arrayListA0z3 instanceof Collection) && arrayListA0z3.isEmpty()) {
            int size = arrayListA0z3.size();
            c6403NEb = this.A02;
            str = c6403NEb.A0S;
            C2819Lj5 c2819Lj5 = new C2819Lj5();
            c2819Lj5.A00 = i3;
            c2819Lj5.A01 = size;
            c2819Lj5.A02 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2819Lj5);
            i = 0;
            for (Object obj2 : arrayListA0z3) {
                i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                } else {
                    int iA01 = 001.A00(obj2);
                    if (i > 0) {
                        arrayListA0z2.add(new Ga0(2H1.A0F(r1, AbstractC5346Mmq.A0K(r49, MGX.A1f)), AbstractC5346Mmq.A06(r49, MGY.A1N, str), 9221401712017801217L));
                        dA03 = 0.0d;
                    } else {
                        dA03 = AbstractC5346Mmq.A03(r49, MGX.A1e);
                    }
                    1Rt r35 = 2H1.A0N(r1, 4HX.A0R(dA03));
                    ArrayList arrayListA0z4 = 001.A0z();
                    String strA0o = Fv4.A0o(r49, i2, 2132038743);
                    MGY mgy = MGY.A2d;
                    arrayListA0z4.add(AbstractC4961MeV.A01(mgy, MGV.A1E, strA0o, str));
                    mpu = (MPU) n5w.A02.get(iA01);
                    MGX mgx = MGX.A1g;
                    1Rt r22 = 2H1.A0N(r1, AbstractC5346Mmq.A0K(r49, mgx));
                    ArrayList arrayListA0z5 = 001.A0z();
                    C4853Mck c4853Mck2 = mpu.A01;
                    interfaceC6707NSb = this.A00;
                    c5309Mm7 = this.A06;
                    MGV mgv = MGV.A13;
                    arrayListA0z5.add(new C3378Ls6(interfaceC6707NSb, c6403NEb, c4853Mck2, mgy, mgv, c5309Mm7));
                    arrayListA0z4.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                    num = (Integer) 001.A0W(r0.A04, iA01);
                    1S9 r26 = AbstractC5346Mmq.A0K(r49, mgx);
                    1Rt r25 = 2H1.A0N(r1, AbstractC5346Mmq.A0K(r49, MGX.A1d));
                    arrayListA0z = 001.A0z();
                    num2 = (Integer) QJb.A12(mpu.A02);
                    num3 = null;
                    if (num2 != null) {
                        num2 = null;
                    } else {
                        num2 = null;
                    }
                    numA01 = AbstractC5192Mic.A01(mpu, num);
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        if (numA01 != null) {
                            num3 = num2;
                        } else {
                            num3 = num2;
                        }
                    }
                    it = 18r.A0L(new Integer[]{numA01, num3}).iterator();
                    while (it.hasNext()) {
                        iA03 = 18m.A03(it);
                        C4853Mck c4853Mck3 = (C4853Mck) mpu.A04.get(iA03);
                        if (num != null) {
                            if (num.intValue() == iA03) {
                            }
                        }
                        number = (Number) QJb.A12(mpu.A02);
                        if (number != null) {
                            z2 = true;
                            if (number.intValue() != iA03) {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        C1655L8w c1655L8wA01 = C1655L8w.A01(8);
                        csz.A0q(c4853Mck3, 1);
                        C3111Lnn c3111Lnn = new C3111Lnn();
                        c3111Lnn.A00 = iA03;
                        c3111Lnn.A03 = c4853Mck3;
                        c3111Lnn.A02 = c6403NEb;
                        c3111Lnn.A01 = interfaceC6707NSb;
                        c3111Lnn.A05 = c5309Mm7;
                        c3111Lnn.A08 = z;
                        c3111Lnn.A07 = true;
                        c3111Lnn.A06 = z2;
                        c3111Lnn.A04 = c1655L8wA01;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c3111Lnn);
                    }
                    arrayListA0z4.add(new 2IP(r25, r26, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                    c4853Mck = mpu.A00;
                    if (c4853Mck == null) {
                    }
                    arrayListA0z4.add(new C3549Lus(2H1.A0N(2QL.A03(r1), AbstractC5346Mmq.A0K(r49, MGX.A1c)), 2ZT.A0I(r49, 2132038701), str, Fv4.A0o(r49, i2, 2132038702), L7X.A00(this, iA01, 45), false, this.A07, true));
                    arrayListA0z2.add(new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    i = i2;
                }
            }
            return Fv5.A0d(r1, arrayListA0z2, false);
        }
        Iterator it2 = arrayListA0z3.iterator();
        while (it2.hasNext()) {
            int iA04 = 18m.A03(it2);
            MPU mpu2 = (MPU) n5w.A02.get(iA04);
            Integer numA02 = AbstractC5192Mic.A01(mpu2, (Integer) 001.A0W(r0.A04, iA04));
            if (numA02 != null) {
                int iIntValue3 = numA02.intValue();
                Number number2 = (Number) QJb.A12(mpu2.A02);
                if (number2 != null && iIntValue3 == number2.intValue() && (i3 = i3 + 1) < 0) {
                    3Bc.A0K();
                }
            }
        }
        int size2 = arrayListA0z3.size();
        c6403NEb = this.A02;
        str = c6403NEb.A0S;
        C2819Lj5 c2819Lj6 = new C2819Lj5();
        c2819Lj6.A00 = i3;
        c2819Lj6.A01 = size2;
        c2819Lj6.A02 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(c2819Lj6);
        i = 0;
        while (r19.hasNext()) {
            i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
            } else {
                int iA02 = 001.A00(obj2);
                if (i > 0) {
                    arrayListA0z2.add(new Ga0(2H1.A0F(r1, AbstractC5346Mmq.A0K(r49, MGX.A1f)), AbstractC5346Mmq.A06(r49, MGY.A1N, str), 9221401712017801217L));
                    dA03 = 0.0d;
                } else {
                    dA03 = AbstractC5346Mmq.A03(r49, MGX.A1e);
                }
                1Rt r36 = 2H1.A0N(r1, 4HX.A0R(dA03));
                ArrayList arrayListA0z6 = 001.A0z();
                String strA0o2 = Fv4.A0o(r49, i2, 2132038743);
                MGY mgy2 = MGY.A2d;
                arrayListA0z6.add(AbstractC4961MeV.A01(mgy2, MGV.A1E, strA0o2, str));
                mpu = (MPU) n5w.A02.get(iA02);
                MGX mgx2 = MGX.A1g;
                1Rt r23 = 2H1.A0N(r1, AbstractC5346Mmq.A0K(r49, mgx2));
                ArrayList arrayListA0z7 = 001.A0z();
                C4853Mck c4853Mck4 = mpu.A01;
                interfaceC6707NSb = this.A00;
                c5309Mm7 = this.A06;
                MGV mgv2 = MGV.A13;
                arrayListA0z7.add(new C3378Ls6(interfaceC6707NSb, c6403NEb, c4853Mck4, mgy2, mgv2, c5309Mm7));
                arrayListA0z6.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                num = (Integer) 001.A0W(r0.A04, iA02);
                1S9 r27 = AbstractC5346Mmq.A0K(r49, mgx2);
                1Rt r28 = 2H1.A0N(r1, AbstractC5346Mmq.A0K(r49, MGX.A1d));
                arrayListA0z = 001.A0z();
                num2 = (Integer) QJb.A12(mpu.A02);
                num3 = null;
                if (num2 != null || (iIntValue = num2.intValue()) < 0 || iIntValue >= mpu.A04.size()) {
                    num2 = null;
                }
                numA01 = AbstractC5192Mic.A01(mpu, num);
                if (num2 != null) {
                    int iIntValue4 = num2.intValue();
                    if (numA01 != null || iIntValue4 != numA01.intValue()) {
                        num3 = num2;
                    }
                }
                it = 18r.A0L(new Integer[]{numA01, num3}).iterator();
                while (it.hasNext()) {
                    iA03 = 18m.A03(it);
                    C4853Mck c4853Mck5 = (C4853Mck) mpu.A04.get(iA03);
                    if (num != null) {
                        z = num.intValue() == iA03;
                    }
                    number = (Number) QJb.A12(mpu.A02);
                    if (number != null) {
                        z2 = true;
                        if (number.intValue() != iA03) {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    C1655L8w c1655L8wA02 = C1655L8w.A01(8);
                    csz.A0q(c4853Mck5, 1);
                    C3111Lnn c3111Lnn2 = new C3111Lnn();
                    c3111Lnn2.A00 = iA03;
                    c3111Lnn2.A03 = c4853Mck5;
                    c3111Lnn2.A02 = c6403NEb;
                    c3111Lnn2.A01 = interfaceC6707NSb;
                    c3111Lnn2.A05 = c5309Mm7;
                    c3111Lnn2.A08 = z;
                    c3111Lnn2.A07 = true;
                    c3111Lnn2.A06 = z2;
                    c3111Lnn2.A04 = c1655L8wA02;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3111Lnn2);
                }
                arrayListA0z6.add(new 2IP(r28, r27, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                c4853Mck = mpu.A00;
                if (c4853Mck == null && !QJX.A19(c4853Mck.A00)) {
                    1Rt r24 = 2H1.A0N(r1, AbstractC5346Mmq.A0K(r49, MGX.A1c));
                    ArrayList arrayListA0z8 = 001.A0z();
                    arrayListA0z8.add(new C3378Ls6(interfaceC6707NSb, c6403NEb, c4853Mck, MGY.A2p, mgv2, c5309Mm7));
                    arrayListA0z6.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                }
                arrayListA0z6.add(new C3549Lus(2H1.A0N(2QL.A03(r1), AbstractC5346Mmq.A0K(r49, MGX.A1c)), 2ZT.A0I(r49, 2132038701), str, Fv4.A0o(r49, i2, 2132038702), L7X.A00(this, iA02, 45), false, this.A07, true));
                arrayListA0z2.add(new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                i = i2;
            }
        }
        return Fv5.A0d(r1, arrayListA0z2, false);
        throw 0S4.createAndThrow();
    }
}
