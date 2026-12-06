package X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPR extends Vuw implements fum {
    public final int $t;
    public final float A00;
    public final float A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final Object A08;
    public final Object A09;
    public final Object A0A;
    public final Object A0B;
    public final Object A0C;
    public final Object A0D;
    public final Object A0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPR(Drawable drawable, Drawable drawable2, 6CF r24, 1Rt r25, C3507LuB c3507LuB, Function0 function0, 1G5 r28, float f, float f2, int i, int i2, long j, long j2, long j3, long j4, long j5) {
        super(2);
        this.$t = i2;
        this.A02 = i;
        if (i2 != 0) {
            this.A0E = c3507LuB;
            this.A07 = j;
            this.A0C = function0;
            this.A04 = j2;
            this.A03 = j3;
            this.A05 = j4;
            this.A06 = j5;
            this.A00 = f;
            this.A08 = r24;
            this.A0B = r28;
            this.A09 = r25;
            this.A0A = drawable;
            this.A01 = f2;
            this.A0D = drawable2;
        } else {
            this.A0B = r28;
            this.A01 = f;
            this.A0E = c3507LuB;
            this.A07 = j;
            this.A0D = drawable;
            this.A0C = function0;
            this.A04 = j2;
            this.A03 = j3;
            this.A05 = j4;
            this.A06 = j5;
            this.A00 = f2;
            this.A08 = r24;
            this.A09 = r25;
            this.A0A = drawable2;
        }
    }

    public static C3489Ltt A00(1Rt r20, CharSequence charSequence, long j) {
        MGV mgv = MGV.A0J;
        MGY mgy = MGY.A0J;
        long jA0G = 2J6.A0G();
        return new C3489Ltt(null, null, 2H1.A0n(r20, new 1S9(jA0G), new 1S9(jA0G), new 1S9(j)), 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, charSequence, null, null, null, null, null, 0, 0, 0, false, false, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:23:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:25:0x0113  */
    /* JADX WARN: Code duplicated, block: B:27:0x0116  */
    /* JADX WARN: Code duplicated, block: B:29:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x0304  */
    /* JADX WARN: Code duplicated, block: B:67:0x0358 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x035a  */
    /* JADX WARN: Code duplicated, block: B:70:0x03f6  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0Up {
        1S9 r7;
        long jA0G;
        int iOrdinal;
        C2703LhD c2703LhD;
        1Rt r2;
        1S9 r10;
        int iOrdinal2;
        C2703LhD c2703LhD2;
        int i = this.$t;
        8em r15 = (8em) obj;
        1xS r11 = (1xS) obj2;
        boolean zA1Q = 18m.A1Q(r15, r11);
        if (i == 0) {
            MKX mkx = (MKX) r11.A01;
            if (!(mkx instanceof M58)) {
                1Rt r8 = null;
                if (!(mkx instanceof M57)) {
                    throw 18k.A1A();
                }
                int i2 = mkx.A00;
                int i3 = this.A02;
                int i4 = (i2 - i3) % 2;
                C5160Mhz c5160Mhz = ((M57) mkx).A00;
                String str = (String) ((1G5) this.A0B).element;
                int i5 = r11.A00;
                20X r9 = 1Rt.A02;
                1Rt r12 = 2QL.A05(4HX.A0L(r9, (int) this.A01));
                if (i3 >= 0) {
                    if (i4 == 0) {
                        r7 = Fv5.A0m();
                        jA0G = 2J6.A07();
                    } else {
                        long jA07 = 2J6.A07();
                        if (i4 == zA1Q) {
                            r7 = 1S9.A06(jA07);
                            jA0G = 2J6.A0G();
                        } else {
                            r8 = Fv6.A0O(r9, jA07);
                        }
                    }
                    r8 = Fv6.A0g(r9, r7, jA0G);
                }
                return C3507LuB.A03((Drawable) this.A0D, r15, r12.A00(r8), 2QL.A05(2H1.A08(r9, 100.0f)), (C3507LuB) this.A0E, c5160Mhz, MBZ.IMAGE_WITH_TEXT, str, i5, this.A07, false);
            }
            C3507LuB c3507LuB = (C3507LuB) this.A0E;
            LEF lef = new LEF(mkx, c3507LuB, 2);
            20X r3 = 1Rt.A02;
            1Rt r20 = Fv5.A0Q(r3, 100.0f);
            long j = this.A07;
            Function0 function0 = (Function0) this.A0C;
            long j2 = this.A04;
            long j3 = this.A03;
            long j4 = this.A05;
            long jA06 = this.A06;
            float f = this.A00;
            6CF r19 = (6CF) this.A08;
            1G5 r13 = (1G5) this.A0B;
            1Rt r18 = (1Rt) this.A09;
            Drawable drawable = (Drawable) this.A0A;
            ArrayList arrayListA0z = 001.A0z();
            M58 m58 = (M58) mkx;
            C4447MPw c4447MPw = m58.A00;
            MBZ mbz = c4447MPw.A01;
            if (mbz != MBZ.CAMERA_ROLL_IMAGES) {
                arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0n(r3, Fv5.A0m(), 1S9.A06(j2), 1S9.A06(j3)), 1QN.A07, null, 1RT.A03, MGY.A0J, MGV.A0J, GqK.A00, c4447MPw.A06, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                1Rt r14 = 2H1.A08(r3, 100.0f);
                iOrdinal = mbz.ordinal();
                if (iOrdinal != 0) {
                    jA06 = j4;
                } else if (iOrdinal != 2) {
                    jA06 = Fv5.A06((int) f);
                }
                1Rt r30 = 2H1.A0L(2H1.A09(r14, jA06), Fv5.A0t());
                long jA08 = ANS.A07();
                6C6 r25 = 8et.A0U;
                1PS r16 = r15.A00;
                04s r4 = r16.A03.A01;
                XTE xte = r4.A06;
                boolean z = r4.A0O;
                boolean z2 = r4.A0g;
                Integer num = 0Rv.A00;
                8ek r6 = Fv3.A0b(r16);
                8ek.A05(r6, QJb.A1a(c4447MPw.A07), L82.A01(158), new NP1(drawable, r18, mkx, c3507LuB, 0, j));
                c2703LhD = new 8er(r25, r19, (5yA) null, lef, (2Cj) null, r30, (2rI) null, (5pK) null, 9Pv.A07(r16, xte, AbstractC1601L6u.A03(r16, zA1Q ? 1 : 0, jA08), z, z2), r6.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, zA1Q, zA1Q, zA1Q, zA1Q, false);
            } else {
                C5160Mhz c5160Mhz2 = (C5160Mhz) QJb.A0y(c4447MPw.A07);
                if ((c5160Mhz2 != null ? c5160Mhz2.A01 : null) == 0Rv.A0N) {
                    csz.A0q(function0, zA1Q ? 1 : 0);
                    c2703LhD = new C2703LhD();
                    c2703LhD.A00 = j;
                    c2703LhD.A01 = function0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    arrayListA0z.add(new C3489Ltt(null, null, 2H1.A0n(r3, Fv5.A0m(), 1S9.A06(j2), 1S9.A06(j3)), 1QN.A07, null, 1RT.A03, MGY.A0J, MGV.A0J, GqK.A00, c4447MPw.A06, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    1Rt r17 = 2H1.A08(r3, 100.0f);
                    iOrdinal = mbz.ordinal();
                    if (iOrdinal != 0) {
                        jA06 = j4;
                    } else if (iOrdinal != 2) {
                        jA06 = Fv5.A06((int) f);
                    }
                    1Rt r31 = 2H1.A0L(2H1.A09(r17, jA06), Fv5.A0t());
                    long jA09 = ANS.A07();
                    6C6 r26 = 8et.A0U;
                    1PS r110 = r15.A00;
                    04s r5 = r110.A03.A01;
                    XTE xte2 = r5.A06;
                    boolean z3 = r5.A0O;
                    boolean z4 = r5.A0g;
                    Integer num2 = 0Rv.A00;
                    8ek r21 = Fv3.A0b(r110);
                    8ek.A05(r21, QJb.A1a(c4447MPw.A07), L82.A01(158), new NP1(drawable, r18, mkx, c3507LuB, 0, j));
                    c2703LhD = new 8er(r26, r19, (5yA) null, lef, (2Cj) null, r31, (2rI) null, (5pK) null, 9Pv.A07(r110, xte2, AbstractC1601L6u.A03(r110, zA1Q ? 1 : 0, jA09), z3, z4), r21.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, zA1Q, zA1Q, zA1Q, zA1Q, false);
                }
            }
            arrayListA0z.add(c2703LhD);
            String str2 = m58.A01;
            if (str2 == null) {
                str2 = "";
            }
            r13.element = str2;
            if (str2.length() > 0) {
                arrayListA0z.add(A00(r3, str2, j3));
            }
            return Fv5.A0d(r20, arrayListA0z, false);
        }
        MKX mkx2 = (MKX) r11.A01;
        if (!(mkx2 instanceof M58)) {
            if (!(mkx2 instanceof M57)) {
                throw 18k.A1A();
            }
            int i6 = mkx2.A00;
            int i7 = this.A02;
            int i8 = (i6 - i7) % 2;
            20X r22 = 1Rt.A02;
            1Rt r23 = 2H1.A08(20Y.A0C(r22, 0.3f), 100.0f);
            long jA010 = 2J6.A07();
            1Rt r36 = Fv6.A0O(r23, jA010);
            1G5 r24 = (1G5) this.A0B;
            float f2 = this.A01;
            C3507LuB c3507LuB2 = (C3507LuB) this.A0E;
            long j5 = this.A07;
            Drawable drawable2 = (Drawable) this.A0D;
            ArrayList arrayListA0z2 = 001.A0z();
            C5160Mhz c5160Mhz3 = ((M57) mkx2).A00;
            String str3 = (String) r24.element;
            int i9 = r11.A00;
            1Rt r27 = 2QL.A05(4HX.A0L(r22, (int) f2));
            if (i7 < 0) {
                r2 = null;
            } else {
                if (i8 == 0) {
                    r10 = Fv5.A0m();
                } else if (i8 == zA1Q) {
                    r10 = 1S9.A06(jA010);
                    jA010 = 2J6.A0G();
                } else {
                    r2 = Fv6.A0O(r22, jA010);
                }
                r2 = Fv6.A0g(r22, r10, jA010);
            }
            arrayListA0z2.add(C3507LuB.A03(drawable2, r15, r27.A00(r2), 2QL.A05(2H1.A08(r22, 100.0f)), c3507LuB2, c5160Mhz3, MBZ.IMAGE_WITH_TEXT, str3, i9, j5, zA1Q));
            return new 2IP(r36, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
        }
        C3507LuB c3507LuB3 = (C3507LuB) this.A0E;
        LEF lef2 = new LEF(mkx2, c3507LuB3, 3);
        20X r28 = 1Rt.A02;
        1Rt r29 = Fv5.A0Q(20Y.A0C(r28, 0.3f), 100.0f);
        long j6 = this.A07;
        Function0 function1 = (Function0) this.A0C;
        long j7 = this.A04;
        long j8 = this.A03;
        long j9 = this.A05;
        long jA011 = this.A06;
        float f3 = this.A00;
        6CF r111 = (6CF) this.A08;
        1G5 r32 = (1G5) this.A0B;
        1Rt r112 = (1Rt) this.A09;
        Drawable drawable3 = (Drawable) this.A0A;
        ArrayList arrayListA0z3 = 001.A0z();
        M58 m59 = (M58) mkx2;
        C4447MPw c4447MPw2 = m59.A00;
        MBZ mbz2 = c4447MPw2.A01;
        if (mbz2 != MBZ.CAMERA_ROLL_IMAGES) {
            arrayListA0z3.add(new C3489Ltt(null, null, 2H1.A0n(r28, Fv5.A0m(), 1S9.A06(j7), 1S9.A06(j8)), 1QN.A07, null, 1RT.A03, MGY.A0J, MGV.A0J, GqK.A00, c4447MPw2.A06, null, null, null, null, null, 0, 0, 0, false, false, false, false));
            1Rt r33 = 2H1.A08(r28, 100.0f);
            iOrdinal2 = mbz2.ordinal();
            if (iOrdinal2 != 0) {
                jA011 = j9;
            } else if (iOrdinal2 != 2) {
                jA011 = Fv5.A06((int) f3);
            }
            1Rt r34 = 2H1.A0L(2H1.A09(r33, jA011), Fv5.A0t());
            Integer numA0v = AbstractC1600L6t.A0v();
            long jA012 = ANS.A07();
            6C6 r210 = 8et.A0U;
            1PS r35 = r15.A00;
            04s r37 = r35.A03.A01;
            XTE xte3 = r37.A06;
            boolean z5 = r37.A0O;
            boolean z6 = r37.A0g;
            Integer num3 = 0Rv.A00;
            8ek r38 = Fv3.A0b(r35);
            8ek.A05(r38, QJb.A1a(c4447MPw2.A07), L82.A01(160), new NP1(drawable3, r112, mkx2, c3507LuB3, zA1Q ? 1 : 0, j6));
            c2703LhD2 = new 8er(r210, r111, (5yA) null, lef2, (2Cj) null, r34, (2rI) null, (5pK) null, 9Pv.A07(r35, xte3, AbstractC1601L6u.A03(r35, zA1Q ? 1 : 0, jA012), z5, z6), r38.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, numA0v, (Integer) null, (Integer) null, num3, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, zA1Q, zA1Q, zA1Q, zA1Q, false);
        } else {
            C5160Mhz c5160Mhz4 = (C5160Mhz) QJb.A0y(c4447MPw2.A07);
            if ((c5160Mhz4 != null ? c5160Mhz4.A01 : null) == 0Rv.A0N) {
                csz.A0q(function1, zA1Q ? 1 : 0);
                c2703LhD2 = new C2703LhD();
                c2703LhD2.A00 = j6;
                c2703LhD2.A01 = function1;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                arrayListA0z3.add(new C3489Ltt(null, null, 2H1.A0n(r28, Fv5.A0m(), 1S9.A06(j7), 1S9.A06(j8)), 1QN.A07, null, 1RT.A03, MGY.A0J, MGV.A0J, GqK.A00, c4447MPw2.A06, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                1Rt r39 = 2H1.A08(r28, 100.0f);
                iOrdinal2 = mbz2.ordinal();
                if (iOrdinal2 != 0) {
                    jA011 = j9;
                } else if (iOrdinal2 != 2) {
                    jA011 = Fv5.A06((int) f3);
                }
                1Rt r310 = 2H1.A0L(2H1.A09(r39, jA011), Fv5.A0t());
                Integer numA0v2 = AbstractC1600L6t.A0v();
                long jA013 = ANS.A07();
                6C6 r211 = 8et.A0U;
                1PS r311 = r15.A00;
                04s r312 = r311.A03.A01;
                XTE xte4 = r312.A06;
                boolean z7 = r312.A0O;
                boolean z8 = r312.A0g;
                Integer num4 = 0Rv.A00;
                8ek r313 = Fv3.A0b(r311);
                8ek.A05(r313, QJb.A1a(c4447MPw2.A07), L82.A01(160), new NP1(drawable3, r112, mkx2, c3507LuB3, zA1Q ? 1 : 0, j6));
                c2703LhD2 = new 8er(r211, r111, (5yA) null, lef2, (2Cj) null, r310, (2rI) null, (5pK) null, 9Pv.A07(r311, xte4, AbstractC1601L6u.A03(r311, zA1Q ? 1 : 0, jA013), z7, z8), r313.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, false, false, (Boolean) null, (Integer) null, numA0v2, (Integer) null, (Integer) null, num4, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, zA1Q, zA1Q, zA1Q, zA1Q, false);
            }
        }
        arrayListA0z3.add(c2703LhD2);
        String str4 = m59.A01;
        if (str4 == null) {
            str4 = "";
        }
        r32.element = str4;
        if (str4.length() > 0) {
            arrayListA0z3.add(A00(r28, str4, j8));
        }
        return Fv5.A0d(r29, arrayListA0z3, false);
    }
}
