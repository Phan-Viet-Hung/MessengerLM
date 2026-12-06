package X;

import android.text.TextUtils;
import android.view.ViewOutlineProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LwG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3634LwG extends 1NX {
    public static final 5lx A05 = new 2mZ(1QY.A00, 300);
    public InterfaceC6707NSb A00;
    public Hq8 A01;
    public C6403NEb A02;
    public N5W A03;
    public C5309Mm7 A04;

    public static final int A03(69K r5, List list) {
        1L5 r1 = 3Bc.A0J(list);
        int i = 0;
        if (!(r1 instanceof Collection) || !18k.A1X(r1)) {
            Iterator it = r1.iterator();
            while (it.hasNext()) {
                int iA06 = 18k.A06(it);
                Object objA0W = 001.A0W(r5.A04, iA06);
                if (objA0W != null) {
                    MPU mpu = (MPU) list.get(iA06);
                    csz.A0n(mpu);
                    if (mpu.A02.contains(objA0W) && (i = i + 1) < 0) {
                        3Bc.A0K();
                        throw 0S4.createAndThrow();
                    }
                }
            }
        }
        return i;
    }

    private final 1Rt A04(ViewOutlineProvider viewOutlineProvider, 65P r5, Function0 function0) {
        return C6612NOj.A01(AbstractC5346Mmq.A0H(r5, Fv6.A0X(20Y.A0d(20Y.A05(viewOutlineProvider, 2QL.A01(Fv3.A0T())), true), 2J6.A0U()), MGY.A0N, this.A02.A0S), function0, 145);
    }

    public static final 2mN A05(String... strArr) {
        2mN r3 = 1QY.A08((String[]) Arrays.copyOf(strArr, strArr.length));
        float fA01 = Fv6.A01(r3, 2ae.A01);
        r3.A02(fA01);
        5lx r1 = A05;
        r3.A03(r1);
        AbstractC1604L6x.A0v(r1, r3, 2ae.A00, fA01);
        return r3;
    }

    public static final 2JV A06(65P r50, MDO mdo, Function0 function0, Function0 function1, boolean z) {
        boolean z2;
        Integer num = z ? 0Rv.A00 : 0Rv.A0N;
        20X r2 = 1Rt.A02;
        1Rt r44 = 4bK.A01(r50.BMg(), 2H1.A0N(2H1.A02(r2), 1S9.A06(2J6.A0Y())), "study_quiz_footer");
        ArrayList arrayListA0z = 001.A0z();
        if (function1 != null) {
            String strA0b = 0SF.A0b("study_quiz_back_", MUU.A00(num));
            1Rt r27 = Fv6.A0Q(2QL.A0Q(r2, Fv8.A0o(), Float.valueOf(1.0f), (Float) null, (Float) null), 2J6.A0T());
            ArrayList arrayListA0z2 = 001.A0z();
            String strA0I = 2ZT.A0I(r50, 2132038703);
            Integer num2 = 0Rv.A00;
            Integer num3 = 0Rv.A0N;
            Integer numA0w = AbstractC1600L6t.A0w();
            arrayListA0z2.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I, num2, num3, num2, numA0w, numA0w, function1, true, false));
            2IP r1 = new 2IP(r27, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            AjZ.A00(r1, strA0b);
            arrayListA0z.add(r1);
            z2 = true;
        } else {
            z2 = false;
        }
        String strA1N = 0SF.A1N("study_quiz_forward_", MUU.A00(num), "_", z2);
        1Rt r6 = 2QL.A0Q(r2, Fv8.A0o(), Float.valueOf(1.0f), (Float) null, (Float) null);
        ArrayList arrayListA0z3 = 001.A0z();
        String strA0I2 = 2ZT.A0I(r50, mdo.labelRes);
        Integer num4 = 0Rv.A00;
        Integer numA0w2 = AbstractC1600L6t.A0w();
        arrayListA0z3.add(new C3485Ltp(null, null, null, null, null, null, null, null, strA0I2, num4, num, num4, numA0w2, numA0w2, function0, z, false));
        2IP r0 = new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
        AjZ.A00(r0, strA1N);
        arrayListA0z.add(r0);
        return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    private final C3614Lvv A07(C4853Mck c4853Mck, MGY mgy) {
        String str = c4853Mck.A00;
        List list = c4853Mck.A01;
        C6403NEb c6403NEb = this.A02;
        InterfaceC6707NSb interfaceC6707NSb = this.A00;
        C5309Mm7 c5309Mm7 = this.A04;
        MGV mgv = MGV.A02;
        Hq8 hq8 = this.A01;
        csz.A0n(interfaceC6707NSb);
        return new C3614Lvv(interfaceC6707NSb, hq8, c6403NEb, mgy, mgv, null, str, list, c5309Mm7, true, false, false);
    }

    private final C3489Ltt A08(String str) {
        MGV mgv = MGV.A1a;
        return new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2p, mgv, GqK.A00, str, null, null, null, null, this.A02.A0S, 0, 0, 0, false, false, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A09(65P r6, C4853Mck c4853Mck, Integer num, int i) throws 0Up {
        int i2;
        String strA00 = AbstractC5201Mjd.A00(i);
        String strA01 = AbstractC5201Mjd.A01(c4853Mck);
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            i2 = 2132038727;
        } else if (iIntValue == 2) {
            i2 = 2132038728;
        } else {
            if (iIntValue != 0) {
                throw 18k.A1A();
            }
            i2 = 2132038726;
        }
        return Fv5.A0y(r6, strA00, strA01, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:113:0x0528  */
    /* JADX WARN: Code duplicated, block: B:164:0x074c A[PHI: r5
      0x074c: PHI (r5v18 X.MGY) = (r5v16 X.MGY), (r5v25 X.MGY), (r5v26 X.MGY) binds: [B:184:0x0859, B:163:0x074a, B:161:0x0744] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x075e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0790  */
    /* JADX WARN: Code duplicated, block: B:173:0x079e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0818  */
    /* JADX WARN: Code duplicated, block: B:178:0x083f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0849  */
    /* JADX WARN: Code duplicated, block: B:189:0x086b  */
    /* JADX WARN: Code duplicated, block: B:191:0x086f  */
    /* JADX WARN: Code duplicated, block: B:193:0x0873  */
    /* JADX WARN: Code duplicated, block: B:234:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:254:0x082d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x02d7  */
    public 1Jx render(2Gk r105) throws 0S4 {
        Object value;
        int i;
        Integer numA0x;
        Object[] objArrA1Z;
        boolean z;
        Integer num;
        boolean z2;
        boolean z3;
        MGY mgy;
        boolean z4;
        long jA0U;
        String str;
        1Rt r0;
        1Rt r64;
        ArrayList arrayListA0z;
        boolean z5;
        boolean z6;
        MGY mgy2;
        int iIntValue;
        int iIntValue2;
        List list;
        int iIntValue3;
        csz.A0q(r105, 0);
        N5W n5w = this.A03;
        List list2 = n5w.A02;
        C6403NEb c6403NEb = this.A02;
        69K r3 = c6403NEb.A06;
        if (r3 == null) {
            r3 = new 69K((Integer) null, (Integer) null, (Integer) null, (String) null, 4NS.A0N(), false, false);
        }
        int size = list2.size();
        Integer num2 = r3.A00;
        if (num2 == null || (iIntValue3 = num2.intValue()) < 0 || iIntValue3 >= size) {
            num2 = null;
        }
        C5063MgJ c5063MgJ = C5063MgJ.A00;
        Integer num3 = null;
        Integer num4 = null;
        java.util.Map map = r3.A04;
        Integer num5 = r3.A02;
        Integer num6 = r3.A01;
        boolean z7 = r3.A05;
        boolean z8 = r3.A06;
        String str2 = r3.A03;
        csz.A0n(map);
        MPU mpu = (MPU) QJb.A13(n5w.A02, c5063MgJ.A00(new 69K(num2, num5, num6, str2, map, z7, z8), size));
        int size2 = (mpu == null || (list = mpu.A04) == null) ? 0 : list.size();
        if (num6 != null && (iIntValue2 = num6.intValue()) >= 0 && iIntValue2 < size) {
            num4 = num6;
        }
        if (num5 != null && (iIntValue = num5.intValue()) >= 0 && iIntValue < size2) {
            num3 = num5;
        }
        csz.A0n(map);
        69K r4 = new 69K(num2, num3, num4, str2, map, z7, z8);
        r105.A09(206113583, 0);
        try {
            2Vu r5 = Fv5.A0I(r105, C6562NMk.A04(r4, 22), new Object[]{r4});
            r105.A09(206113584, 0);
            2Vu r86 = Fv5.A0I(r105, C6562NMk.A04(r4, 20), new Object[]{r4});
            r105.A09(206113585, 0);
            2Vu r8 = Fv5.A0I(r105, C6562NMk.A04(r4, 18), new Object[]{r4});
            int iA00 = c5063MgJ.A00(r4, list2.size());
            java.util.Map map2 = r4.A04;
            Integer numValueOf = Integer.valueOf(iA00);
            Integer num7 = (Integer) map2.get(numValueOf);
            r105.A09(206113586, 0);
            2Vu r6 = ANR.A0U(r105, C6562NMk.A04(num7, 19), new Object[]{numValueOf});
            r105.A09(206113587, 0);
            2Vw.A00(r105, new Fvv(num7, r6, 145), new Object[]{numValueOf, num7});
            Integer num8 = (Integer) Fv4.A0i(r105, r5);
            boolean zA1X = 4HX.A1X(r86);
            Integer num9 = (Integer) r8.getValue();
            Integer num10 = r4.A00;
            boolean z9 = r4.A06;
            String str3 = r4.A03;
            csz.A0n(map2);
            69K r21 = new 69K(num10, num8, num9, str3, map2, zA1X, z9);
            r105.A09(206113588, 0);
            2mc.A01(r105, C6615NOm.A04(list2, this, 139), new Object[]{r86.getValue(), num7, r8.getValue()});
            r105.A07();
            r105.A09(206113589, 0);
            ViewOutlineProvider viewOutlineProvider = (ViewOutlineProvider) 2Gp.A00(r105, C6562NMk.A04(r105, 21), new Object[0]);
            r105.A07();
            r105.A09(206113590, 0);
            C6571NMt c6571NMtA02 = C6571NMt.A02(list2, C1655L8w.A00(r105, 6), this, 149);
            String str4 = null;
            if (c6403NEb.A1R || list2.isEmpty()) {
                return null;
            }
            Iterator itA0i = Fv9.A0i(InterfaceC7028Nbx.class, this.A04);
            while (true) {
                if (itA0i.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                    5wd r10 = Fv3.A15(entryA1A);
                    value = entryA1A.getValue();
                    if (Fv4.A1b(InterfaceC7028Nbx.class, r10)) {
                        if (!(value instanceof InterfaceC7028Nbx)) {
                            break;
                        }
                        break;
                    }
                }
                value = null;
                break;
            }
            if (r21.A06) {
                C6605NOc c6605NOc = new C6605NOc(21, r8, value, r21);
                int iA03 = A03(r21, list2);
                int size3 = list2.isEmpty() ? 0 : (iA03 * 100) / list2.size();
                1Rt r94 = A04(viewOutlineProvider, r105, c6571NMtA02);
                ArrayList arrayListA0z2 = 001.A0z();
                String str5 = n5w.A00;
                if (str5 != null && !QJX.A19(str5)) {
                    arrayListA0z2.add(A08(str5));
                }
                String strA0y = Fv5.A0y(r105, Integer.valueOf(iA03), 7Bs.A0i(list2), 2132038748);
                MGV mgv = MGV.A03;
                MGY mgy3 = MGY.A2d;
                String str6 = c6403NEb.A0S;
                20X r7 = 1Rt.A02;
                long jA0O = 2J6.A0O();
                1Rt r33 = 2H1.A0N(r7, 1S9.A06(jA0O));
                1QN r34 = 1QN.A07;
                1RT r36 = 1RT.A03;
                GqK gqK = GqK.A00;
                arrayListA0z2.add(new C3489Ltt(null, null, r33, r34, null, r36, mgy3, mgv, gqK, strA0y, null, null, null, null, str6, 0, 0, 0, false, false, false, false));
                Integer numValueOf2 = Integer.valueOf(size3);
                String strA0J = 2ZT.A0J(r105, numValueOf2, 2132038751);
                MGV mgv2 = MGV.A0a;
                1QN r44 = 1QN.A01;
                1Rt r1 = 2H1.A02(r7);
                long jA0Y = 2J6.A0Y();
                4Yc r45 = null;
                arrayListA0z2.add(new C3489Ltt(null, null, Fv4.A0X(ANS.A0P(r1, jA0Y), r105, numValueOf2, 2132038752), r44, null, r36, mgy3, mgv2, gqK, strA0J, null, null, null, null, str6, 0, 0, 0, false, false, false, false));
                1Rt r84 = ANS.A0P(r7, jA0Y);
                ArrayList arrayListA0z3 = 001.A0z();
                int i2 = 0;
                for (Object obj : list2) {
                    int i3 = i2 + 1;
                    if (i2 >= 0) {
                        MPU mpu2 = (MPU) obj;
                        Object objA0W = 001.A0W(r21.A04, i2);
                        Integer num11 = r21.A01;
                        if (num11 != null) {
                            z5 = num11.intValue() == i2;
                        }
                        boolean zA0o = 002.A0o(i2);
                        L7X l7xA00 = L7X.A00(c6605NOc, i2, 44);
                        if (objA0W != null) {
                            csz.A0q(mpu2, 0);
                            if (mpu2.A02.contains(objA0W)) {
                                z6 = true;
                                mgy2 = MGY.A12;
                            } else {
                                z6 = false;
                                mgy2 = MGY.A15;
                            }
                        } else {
                            z6 = false;
                            mgy2 = MGY.A15;
                        }
                        1Rt r9 = Fv8.A0W(ANS.A0P(2H1.A0C(2H1.A02(r7), 2J6.A0c(52.0f)), zA0o ? ANS.A07() : 2J6.A0U()), 2J6.A0c(16.0f), jA0O);
                        1PS r2 = r105.A0D;
                        9BM r11 = 1Oi.A01(r2);
                        2J8 r12 = 2J8.A02;
                        String str7 = c6403NEb.A0S;
                        r11.A07(r12, AbstractC5346Mmq.A06(r105, mgy2, str7));
                        r11.A06(r12, AbstractC5346Mmq.A02(r105, MGW.A0y) * 2.0f);
                        1Rt r63 = C6612NOj.A00(2Jv.A07(Fv3.A0U(AbstractC1602L6v.A0a(r11, r9, 16.0f)), Fv5.A0y(r105, AbstractC5201Mjd.A01(mpu2.A01), 2ZT.A0I(r105, z6 ? 2132038730 : 2132038731), z5 ? 2132038739 : 2132038738)), l7xA00, 148);
                        1Rt r74 = 2H1.A0N(r7, Fv8.A0o());
                        ArrayList arrayListA0z4 = 001.A0z();
                        2JS r68 = 2JS.A04;
                        ArrayList arrayListA0z5 = 001.A0z();
                        7HS r13 = z6 ? 7HS.A0t : 7HS.A14;
                        Integer numA0N = AbstractC5346Mmq.A0N(r105, mgy2, str7);
                        Float fValueOf = Float.valueOf(0.0f);
                        AbstractC1601L6u.A1R(2Jv.A03(Fv6.A0Q(Fv4.A0S(2QL.A0Q(r7, (1S9) null, (Float) null, fValueOf, (Float) null), jA0Y), jA0O)), r13, numA0N, arrayListA0z5);
                        String strA0y2 = Fv5.A0y(r105, AbstractC1600L6t.A0x(i2), mpu2.A01.A00, 2132038740);
                        MGV mgv3 = MGV.A02;
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        Float fA0d = 7Bs.A0d();
                        arrayListA0z5.add(new C3489Ltt(truncateAt, null, 2QL.A0Q(r7, (1S9) null, fA0d, fA0d, (Float) null), r34, r45, r36, mgy3, mgv3, gqK, strA0y2, null, null, null, null, str7, 1, 0, 0, false, false, false, false));
                        AbstractC1601L6u.A1R(2Jv.A03(Fv4.A0S(2QL.A0Q(r7, (1S9) null, (Float) null, fValueOf, (Float) null), jA0Y)), z5 ? 7HS.A0q : 7HS.A0o, AbstractC5346Mmq.A0N(r105, MGY.A2p, str7), arrayListA0z5);
                        arrayListA0z4.add(new 2JV(r63, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r68, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                        if (z5) {
                            long jA0T = 2J6.A0T();
                            1Rt r65 = 4bK.A01(r2, Fv6.A0V(Fv6.A0R(r7, jA0T), jA0O), 0SF.A0V("study_quiz_recap_body_", i2));
                            ArrayList arrayListA0z6 = 001.A0z();
                            C4853Mck c4853Mck = mpu2.A00;
                            if (c4853Mck != null) {
                                arrayListA0z6.add(A07(c4853Mck, z6 ? MGY.A12 : MGY.A15));
                            }
                            Number number = (Number) QJb.A0y(mpu2.A02);
                            if (number != null) {
                                C4853Mck c4853Mck2 = (C4853Mck) QJb.A13(mpu2.A04, number.intValue());
                                if (c4853Mck2 != null) {
                                    1Rt r53 = ANS.A0P(r7, jA0T);
                                    ArrayList arrayListA0z7 = 001.A0z();
                                    arrayListA0z7.add(new C3489Ltt(null, null, Fv6.A0Q(2QL.A0Q(r7, (1S9) null, (Float) null, fValueOf, (Float) null), jA0O), r34, null, r36, mgy3, mgv, gqK, 2ZT.A0I(r105, 2132038741), null, null, null, null, c6403NEb.A0S, 1, 0, 0, false, false, false, false));
                                    1Rt r41 = 2QL.A0Q(r7, (1S9) null, fA0d, fA0d, (Float) null);
                                    ArrayList arrayListA0z8 = 001.A0z();
                                    arrayListA0z8.add(A07(c4853Mck2, null));
                                    r45 = null;
                                    arrayListA0z7.add(new 2IP(r41, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                                    arrayListA0z6.add(new 2JV(r53, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false));
                                }
                            }
                            arrayListA0z4.add(new 2IP(r65, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                        }
                        arrayListA0z3.add(new 2IP(r74, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                        i2 = i3;
                    }
                }
                arrayListA0z2.add(new 2IP(r84, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                arrayListA0z2.add(A06(r105, MDO.RETRY, C6568NMq.A01(value, this, 36), null, true));
                return new 2IP(r94, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            }
            MPU mpu3 = (MPU) list2.get(iA00);
            boolean zA1T = 001.A1T(num7);
            boolean z10 = false;
            Integer num12 = r21.A02;
            if (num12 != null && !r21.A04.containsKey(numValueOf)) {
                z10 = true;
            }
            Object obj2 = value;
            Hjs hjs = new Hjs(16, obj2, r5, r21, zA1T);
            MDO mdo = (zA1T && 4HX.A1X(r6)) ? 002.A0q(iA00, 18k.A0C(list2)) ? MDO.SEE_STATS : MDO.NEXT : MDO.SUBMIT;
            Object obj3 = value;
            C6538NLm c6538NLm = new C6538NLm(iA00, 1, mpu3, mdo, list2, r21, r5, this, obj3, L7M.A00(list2, this, obj3, r21, 55));
            NMO nmo = iA00 == 0 ? null : new NMO(iA00, 13, r5, obj3, r21);
            1Rt r95 = A04(viewOutlineProvider, r105, c6571NMtA02);
            ArrayList arrayListA0z9 = 001.A0z();
            String str8 = n5w.A00;
            if (str8 != null && !QJX.A19(str8)) {
                str4 = str8;
                arrayListA0z9.add(A08(str8));
            }
            int size4 = list2.size();
            boolean zA1T2 = 001.A1T(str4);
            String str9 = n5w.A01;
            if (str9 == null || QJX.A19(str9)) {
                i = 2132038733;
                numA0x = AbstractC1600L6t.A0x(iA00);
                objArrA1Z = 001.A1Z(numA0x, size4);
            } else {
                i = 2132038732;
                String strA0i = HqB.A0i(str9);
                numA0x = AbstractC1600L6t.A0x(iA00);
                objArrA1Z = ANR.A1a(strA0i, numA0x, size4);
            }
            String strA0K = 2ZT.A0K(r105, objArrA1Z, i);
            MGV mgv4 = MGV.A03;
            MGY mgy4 = MGY.A2d;
            String str10 = c6403NEb.A0S;
            20X r14 = 1Rt.A02;
            1Rt r46 = ANS.A0P(r14, zA1T2 ? 2J6.A0O() : ANS.A07());
            1QN r47 = 1QN.A07;
            1RT r48 = 1RT.A03;
            GqK gqK2 = GqK.A00;
            arrayListA0z9.add(new C3489Ltt(null, null, r46, r47, null, r48, mgy4, mgv4, gqK2, strA0K, null, null, null, null, str10, 0, 0, 0, false, false, false, false));
            C4853Mck c4853Mck3 = mpu3.A01;
            long jA0Y2 = 2J6.A0Y();
            1Rt r66 = ANS.A0P(r14, jA0Y2);
            ArrayList arrayListA0z10 = 001.A0z();
            String strA0J2 = 2ZT.A0J(r105, numA0x, 2132038736);
            String str11 = c6403NEb.A0S;
            Float fValueOf2 = Float.valueOf(0.0f);
            1Rt r15 = 2QL.A0Q(r14, (1S9) null, (Float) null, fValueOf2, (Float) null);
            long jA0O2 = 2J6.A0O();
            Float fA0a = AbstractC1604L6x.A0a(new C3489Ltt(null, null, Fv6.A0Q(r15, jA0O2), r47, null, r48, mgy4, mgv4, gqK2, strA0J2, null, null, null, null, str11, 1, 0, 0, false, false, false, false), arrayListA0z10);
            1Rt r52 = 2QL.A0Q(r14, (1S9) null, (Float) null, fA0a, (Float) null);
            ArrayList arrayListA0z11 = 001.A0z();
            arrayListA0z11.add(A07(c4853Mck3, null));
            arrayListA0z10.add(new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z11, false));
            1Rt r75 = 2H1.A0N(r14, AbstractC1601L6u.A0i(new 2JV(r66, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false), arrayListA0z9, jA0Y2));
            ArrayList arrayListA0z12 = 001.A0z();
            List list3 = mpu3.A04;
            int i4 = 0;
            for (Object obj4 : list3) {
                int i5 = i4 + 1;
                if (i4 >= 0) {
                    C4853Mck c4853Mck4 = (C4853Mck) obj4;
                    if (num7 == null) {
                        num = 0Rv.A00;
                        if (num7 == null) {
                            z2 = false;
                            if (num12 != null) {
                                z3 = true;
                                if (num12.intValue() != i4) {
                                }
                            }
                        } else {
                            z2 = true;
                        }
                        z3 = false;
                    } else {
                        if (mpu3.A02.contains(Integer.valueOf(i4)) && i4 < list3.size()) {
                            num = 0Rv.A01;
                        } else if (num7.intValue() == i4) {
                            num = 0Rv.A0C;
                        } else {
                            num = 0Rv.A00;
                            if (num7 == null) {
                                z2 = false;
                                if (num12 != null) {
                                    z3 = true;
                                    if (num12.intValue() != i4) {
                                    }
                                }
                            }
                            z3 = false;
                        }
                        z2 = true;
                        z3 = false;
                    }
                    L7X l7xA01 = L7X.A00(hjs, i4, 43);
                    Integer num13 = 0Rv.A01;
                    if (num == num13) {
                        mgy = MGY.A12;
                    } else {
                        if (num == 0Rv.A0C) {
                            mgy = MGY.A15;
                        } else if (z3) {
                            mgy = MGY.A02;
                        } else {
                            mgy = MGY.A1n;
                            if (num != 0Rv.A00) {
                            }
                            1Rt r16 = 2H1.A0C(2H1.A02(r14), 2J6.A0c(52.0f));
                            if (i4 == 0) {
                                jA0U = ANS.A07();
                            } else {
                                jA0U = 2J6.A0U();
                            }
                            1Rt r17 = Fv8.A0W(ANS.A0P(r16, jA0U), 2J6.A0c(16.0f), jA0O2);
                            9BM r18 = 1Oi.A01(r105.A0D);
                            2J8 r19 = 2J8.A02;
                            str = c6403NEb.A0S;
                            r18.A07(r19, AbstractC5346Mmq.A06(r105, mgy, str));
                            r18.A06(r19, AbstractC5346Mmq.A02(r105, MGW.A0y) * (z4 ? 2.0f : 1.0f));
                            r0 = AbstractC1602L6v.A0a(r18, r17, 16.0f);
                            if (z2) {
                                r64 = 2Jv.A07(r0, A09(r105, c4853Mck4, num, i4));
                            } else {
                                r64 = C6612NOj.A00(2Jv.A07(20Y.A0g(Fv3.A0U(r0), z3), A09(r105, c4853Mck4, num, i4)), l7xA01, 147);
                            }
                            2JS r69 = 2JS.A04;
                            arrayListA0z = 001.A0z();
                            arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0Q(2QL.A0Q(r14, (1S9) null, (Float) null, fValueOf2, (Float) null), jA0O2), r47, null, r48, mgy4, MGV.A02, gqK2, 2ZT.A0J(r105, AbstractC5201Mjd.A00(i4), 2132038729), null, null, null, null, str, 1, 0, 0, false, false, false, false));
                            1Rt r54 = 2QL.A0Q(r14, (1S9) null, fA0a, fA0a, (Float) null);
                            ArrayList arrayListA0z13 = 001.A0z();
                            arrayListA0z13.add(A07(c4853Mck4, null));
                            arrayListA0z.add(new 2IP(r54, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z13, false));
                            if (num == num13) {
                                AbstractC1601L6u.A1R(2Jv.A03(Fv4.A0S(r14, jA0Y2)), 7HS.A0t, AbstractC5346Mmq.A0N(r105, MGY.A12, str), arrayListA0z);
                            }
                            arrayListA0z12.add(new 2JV(r64, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r69, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                            i4 = i5;
                        }
                        1Rt r110 = 2H1.A0C(2H1.A02(r14), 2J6.A0c(52.0f));
                        if (i4 == 0) {
                            jA0U = ANS.A07();
                        } else {
                            jA0U = 2J6.A0U();
                        }
                        1Rt r111 = Fv8.A0W(ANS.A0P(r110, jA0U), 2J6.A0c(16.0f), jA0O2);
                        9BM r112 = 1Oi.A01(r105.A0D);
                        2J8 r113 = 2J8.A02;
                        str = c6403NEb.A0S;
                        r112.A07(r113, AbstractC5346Mmq.A06(r105, mgy, str));
                        r112.A06(r113, AbstractC5346Mmq.A02(r105, MGW.A0y) * (z4 ? 2.0f : 1.0f));
                        r0 = AbstractC1602L6v.A0a(r112, r111, 16.0f);
                        if (z2) {
                            r64 = C6612NOj.A00(2Jv.A07(20Y.A0g(Fv3.A0U(r0), z3), A09(r105, c4853Mck4, num, i4)), l7xA01, 147);
                        } else {
                            r64 = 2Jv.A07(r0, A09(r105, c4853Mck4, num, i4));
                        }
                        2JS r610 = 2JS.A04;
                        arrayListA0z = 001.A0z();
                        arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0Q(2QL.A0Q(r14, (1S9) null, (Float) null, fValueOf2, (Float) null), jA0O2), r47, null, r48, mgy4, MGV.A02, gqK2, 2ZT.A0J(r105, AbstractC5201Mjd.A00(i4), 2132038729), null, null, null, null, str, 1, 0, 0, false, false, false, false));
                        1Rt r55 = 2QL.A0Q(r14, (1S9) null, fA0a, fA0a, (Float) null);
                        ArrayList arrayListA0z14 = 001.A0z();
                        arrayListA0z14.add(A07(c4853Mck4, null));
                        arrayListA0z.add(new 2IP(r55, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z14, false));
                        if (num == num13) {
                            AbstractC1601L6u.A1R(2Jv.A03(Fv4.A0S(r14, jA0Y2)), 7HS.A0t, AbstractC5346Mmq.A0N(r105, MGY.A12, str), arrayListA0z);
                        }
                        arrayListA0z12.add(new 2JV(r64, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r610, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                        i4 = i5;
                    }
                    if (!z3) {
                        z4 = num != 0Rv.A00;
                    }
                    1Rt r114 = 2H1.A0C(2H1.A02(r14), 2J6.A0c(52.0f));
                    if (i4 == 0) {
                        jA0U = ANS.A07();
                    } else {
                        jA0U = 2J6.A0U();
                    }
                    1Rt r115 = Fv8.A0W(ANS.A0P(r114, jA0U), 2J6.A0c(16.0f), jA0O2);
                    9BM r116 = 1Oi.A01(r105.A0D);
                    2J8 r117 = 2J8.A02;
                    str = c6403NEb.A0S;
                    r116.A07(r117, AbstractC5346Mmq.A06(r105, mgy, str));
                    r116.A06(r117, AbstractC5346Mmq.A02(r105, MGW.A0y) * (z4 ? 2.0f : 1.0f));
                    r0 = AbstractC1602L6v.A0a(r116, r115, 16.0f);
                    if (z2) {
                        r64 = C6612NOj.A00(2Jv.A07(20Y.A0g(Fv3.A0U(r0), z3), A09(r105, c4853Mck4, num, i4)), l7xA01, 147);
                    } else {
                        r64 = 2Jv.A07(r0, A09(r105, c4853Mck4, num, i4));
                    }
                    2JS r611 = 2JS.A04;
                    arrayListA0z = 001.A0z();
                    arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0Q(2QL.A0Q(r14, (1S9) null, (Float) null, fValueOf2, (Float) null), jA0O2), r47, null, r48, mgy4, MGV.A02, gqK2, 2ZT.A0J(r105, AbstractC5201Mjd.A00(i4), 2132038729), null, null, null, null, str, 1, 0, 0, false, false, false, false));
                    1Rt r56 = 2QL.A0Q(r14, (1S9) null, fA0a, fA0a, (Float) null);
                    ArrayList arrayListA0z15 = 001.A0z();
                    arrayListA0z15.add(A07(c4853Mck4, null));
                    arrayListA0z.add(new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z15, false));
                    if (num == num13) {
                        AbstractC1601L6u.A1R(2Jv.A03(Fv4.A0S(r14, jA0Y2)), 7HS.A0t, AbstractC5346Mmq.A0N(r105, MGY.A12, str), arrayListA0z);
                    }
                    arrayListA0z12.add(new 2JV(r64, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r611, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                    i4 = i5;
                }
            }
            arrayListA0z9.add(new 2IP(r75, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z12, false));
            if (!zA1T) {
                boolean z11 = r21.A05;
                NLJ nlj = new NLJ(iA00, 2, r86, r21, this, obj2);
                if (!mpu3.A03.isEmpty()) {
                    arrayListA0z9.add(new C3489Ltt(null, null, C6612NOj.A00(ANS.A0P(r14, jA0Y2), nlj, 146), r47, null, r48, MGY.A1y, MGV.A02, gqK2, 2ZT.A0I(r105, z11 ? 2132038713 : 2132038757), null, null, null, null, c6403NEb.A0S, 0, 0, 0, false, false, false, false));
                }
                if (z11) {
                    long jA0T2 = 2J6.A0T();
                    1Rt r51 = 4bK.A01(r105.A0D, Fv6.A0R(r14, jA0T2), "study_quiz_hints");
                    ArrayList arrayListA0z16 = 001.A0z();
                    int i6 = 0;
                    for (Object obj5 : mpu3.A03) {
                        int i7 = i6 + 1;
                        if (i6 >= 0) {
                            C4853Mck c4853Mck5 = (C4853Mck) obj5;
                            1Rt r42 = ANS.A0P(r14, i6 == 0 ? ANS.A07() : jA0T2);
                            ArrayList arrayListA0z17 = 001.A0z();
                            arrayListA0z17.add(A07(c4853Mck5, MGY.A2p));
                            arrayListA0z16.add(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z17, false));
                            i6 = i7;
                        }
                    }
                    arrayListA0z9.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z16, false));
                }
            }
            if (num7 != null) {
                boolean zContains = mpu3.A02.contains(num7);
                C4853Mck c4853Mck6 = mpu3.A00;
                if (c4853Mck6 != null) {
                    1Rt r43 = 4bK.A01(r105.A0D, Fv6.A0R(r14, jA0Y2), "study_quiz_explanation");
                    ArrayList arrayListA0z18 = 001.A0z();
                    arrayListA0z18.add(A07(c4853Mck6, zContains ? MGY.A12 : MGY.A15));
                    arrayListA0z9.add(new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z18, false));
                }
            }
            MDO mdo2 = mdo;
            if (mdo2 == MDO.SUBMIT) {
                z = z10;
            }
            arrayListA0z9.add(A06(r105, mdo2, c6538NLm, nmo, z));
            return new 2IP(r95, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false);
            3Bc.A0L();
            throw 0S4.createAndThrow();
        } catch (Throwable th) {
            r105.A07();
            throw th;
        }
    }
}
