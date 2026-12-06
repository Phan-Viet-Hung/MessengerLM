package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Loo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3174Loo extends 1NX {
    public float A00;
    public int A01;
    public int A02;
    public 1Rt A03;
    public C4731Maj A04;
    public EnumC4098MBs A05;
    public MBW A06;
    public C1739LCk A07;
    public LDG A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function3 A0D;
    public Function3 A0E;
    public Function3 A0F;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:40:0x0115  */
    /* JADX WARN: Code duplicated, block: B:64:0x02d9  */
    public 1Jx render(2Gk r71) throws 0Up {
        8er c3175Lop;
        1Rt r4;
        C1618L7l c1618L7lA04;
        boolean z;
        csz.A0q(r71, 0);
        r71.A09(1019464680, 0);
        try {
            C1739LCk c1739LCk = this.A07;
            C5153Mhs c5153Mhs = (C5153Mhs) 4a9.A01(r71, c1739LCk.A05);
            r71.A07();
            r71.A09(1019464681, 0);
            C4832McO c4832McO = (C4832McO) 4a9.A01(r71, this.A08.A04);
            r71.A07();
            r71.A09(1019464682, 0);
            float fA01 = Fv8.A01(r71, C1664L9f.A03(r71, this, 158), new Object[0]);
            r71.A09(1019464683, 0);
            1PX r11 = Fv7.A0Q(r71, -fA01);
            r71.A09(1019464684, 0);
            2Vu r20 = AbstractC1602L6v.A0X(r71, C6567NMp.A08(102));
            r71.A09(1019464685, 0);
            2Vw.A00(r71, C6567NMp.A08(101), new Object[]{Unit.INSTANCE});
            r71.A07();
            r71.A09(1019464686, 0);
            2mN r1 = Fv3.A0X("NAV_BAR_TRANSITION_KEY");
            r1.A04(2ae.A0A);
            2mc.A00(r71, r1);
            r71.A07();
            1Rt r0 = this.A03;
            MGY mgy = MGY.A3K;
            1Rt r60 = AbstractC5346Mmq.A0H(r71, r0, mgy, null);
            ArrayList arrayListA0z = 001.A0z();
            int iOrdinal = this.A05.ordinal();
            if (iOrdinal == 0) {
                MEK mek = c5153Mhs.A04;
                if (mek == MEK.Loading || mek == MEK.Initial) {
                    c3175Lop = new iDD(Fv5.A0Q(1Rt.A02, 100.0f));
                } else if (mek == MEK.Failed && c5153Mhs.A06.isEmpty()) {
                    r4 = Fv5.A0Q(1Rt.A02, 100.0f);
                    c1618L7lA04 = C1618L7l.A04(this, 70);
                    c3175Lop = new C2699Lh9();
                    c3175Lop.A00 = r4;
                    c3175Lop.A01 = c1618L7lA04;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    float f = this.A00;
                    Yod yod = c5153Mhs.A07;
                    Yod yod2 = c5153Mhs.A06;
                    int i = c5153Mhs.A03;
                    int i2 = c5153Mhs.A00;
                    int i3 = c5153Mhs.A01;
                    1Rt r15 = Fv5.A0Q(1Rt.A02, 100.0f);
                    C1618L7l c1618L7lA05 = C1618L7l.A04(this, 71);
                    boolean zA1W = 001.A1W(mek, MEK.RefreshLoading);
                    C1612L7f c1612L7fA03 = C1612L7f.A03(this, 90);
                    C1612L7f c1612L7fA04 = C1612L7f.A03(this, 91);
                    C1612L7f c1612L7fA05 = C1612L7f.A03(this, 92);
                    C1612L7f c1612L7fA06 = C1612L7f.A03(this, 93);
                    L7H l7hA02 = L7H.A02(this, 79);
                    L7H l7hA03 = L7H.A02(this, 80);
                    C4731Maj c4731Maj = this.A04;
                    csz.A0q(yod, 1);
                    AbstractC1602L6v.A1O(yod2, 2, c4731Maj);
                    c3175Lop = new C3175Lop();
                    c3175Lop.A00 = f;
                    c3175Lop.A0E = yod;
                    c3175Lop.A0D = yod2;
                    c3175Lop.A03 = i;
                    c3175Lop.A01 = i2;
                    c3175Lop.A02 = i3;
                    c3175Lop.A04 = r15;
                    c3175Lop.A06 = c1618L7lA05;
                    c3175Lop.A0F = zA1W;
                    c3175Lop.A07 = c1612L7fA03;
                    c3175Lop.A09 = c1612L7fA04;
                    c3175Lop.A08 = c1612L7fA05;
                    c3175Lop.A0A = c1612L7fA06;
                    c3175Lop.A0C = l7hA02;
                    c3175Lop.A0B = l7hA03;
                    c3175Lop.A05 = c4731Maj;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } else if (iOrdinal == 2) {
                20X r5 = 1Rt.A02;
                1Rt r26 = 2H1.A0R(Fv5.A0Q(r5, 100.0f), Fv7.A0x(this.A01));
                ArrayList arrayListA0z2 = 001.A0z();
                float f2 = this.A00;
                Yod yod3 = c5153Mhs.A07;
                Yod yod4 = c5153Mhs.A06;
                int i4 = c5153Mhs.A03;
                int i5 = c5153Mhs.A02;
                String str = c5153Mhs.A05;
                int i6 = c5153Mhs.A01;
                1Rt r21 = Fv5.A0Q(r5, 100.0f);
                C4731Maj c4731Maj2 = this.A04;
                Function1 function1 = this.A0C;
                L7H l7hA04 = L7H.A02(this, 81);
                C1612L7f c1612L7fA07 = C1612L7f.A03(this, 94);
                L7H l7hA05 = L7H.A02(this, 82);
                C1612L7f c1612L7fA08 = C1612L7f.A03(this, 95);
                C1612L7f c1612L7fA09 = C1612L7f.A03(this, 96);
                L7H l7hA06 = L7H.A02(this, 83);
                csz.A0q(yod3, 2);
                csz.A0g(yod4);
                csz.A0q(function1, 13);
                csz.A0q(c4731Maj2, 16);
                csz.A0q(r11, 17);
                C3184Loy c3184Loy = new C3184Loy();
                c3184Loy.A08 = c1739LCk;
                c3184Loy.A01 = f2;
                c3184Loy.A0I = yod3;
                c3184Loy.A0H = yod4;
                c3184Loy.A09 = str;
                c3184Loy.A02 = i6;
                c3184Loy.A04 = i4;
                c3184Loy.A03 = i5;
                c3184Loy.A06 = r21;
                c3184Loy.A0E = l7hA04;
                c3184Loy.A0D = c1612L7fA07;
                c3184Loy.A0G = l7hA05;
                c3184Loy.A0B = c1612L7fA08;
                c3184Loy.A0C = function1;
                c3184Loy.A0A = c1612L7fA09;
                c3184Loy.A0F = l7hA06;
                c3184Loy.A07 = c4731Maj2;
                c3184Loy.A05 = r11;
                c3184Loy.A00 = fA01;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                1Rt r12 = 2QL.A0C(AbstractC1601L6u.A0X(r5, c3184Loy, arrayListA0z2), Fv8.A0o());
                int i7 = this.A02;
                1Rt r2 = Fv6.A0J(2H1.A08(AbstractC5346Mmq.A0H(r71, 2H1.A0S(r12, Fv7.A0x(i7)), mgy, null), 100.0f), i7 + 92.0f);
                Float fA0i = ANR.A0i();
                1Rt r13 = 5H5.A06(r11, 4bK.A02(r71.A0D, 2QL.A0Q(r2, (1S9) null, (Float) null, fA0i, (Float) null), "NAV_BAR_TRANSITION_KEY"));
                ArrayList arrayListA0z3 = 001.A0z();
                1Rt r3 = Fv6.A0O(2H1.A08(r5, 100.0f), 2J6.A0H());
                C2701LhB c2701LhB = new C2701LhB();
                c2701LhB.A01 = function1;
                c2701LhB.A00 = r3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z3.add(c2701LhB);
                arrayListA0z3.add(new C3376Ls4(2QL.A0Q(2H1.A0j(r5, Fv5.A0m(), Fv5.A0l()), (1S9) null, (Float) null, fA0i, (Float) null), c4731Maj2, null, L7H.A02(this, 84), yod3, i4));
                arrayListA0z2.add(new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
                c3175Lop = new 2IP(r26, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            } else {
                if (iOrdinal != 3) {
                    if (iOrdinal != 1) {
                        throw 18k.A1A();
                    }
                    throw 001.A0O("Horizontal grid AI Home Layout using separate fragment");
                }
                MEK mek2 = c5153Mhs.A04;
                if (mek2 == MEK.Loading || mek2 == MEK.Initial) {
                    c3175Lop = new iDD(Fv5.A0Q(1Rt.A02, 100.0f));
                } else if (mek2 == MEK.Failed && c5153Mhs.A06.isEmpty()) {
                    r4 = Fv5.A0Q(1Rt.A02, 100.0f);
                    c1618L7lA04 = C1618L7l.A04(this, 66);
                    c3175Lop = new C2699Lh9();
                    c3175Lop.A00 = r4;
                    c3175Lop.A01 = c1618L7lA04;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    C1618L7l c1618L7lA06 = C1618L7l.A04(r20, 67);
                    C1618L7l c1618L7lA07 = C1618L7l.A04(r20, 68);
                    C1612L7f c1612L7fA010 = C1612L7f.A03(this, 86);
                    C1618L7l c1618L7lA08 = C1618L7l.A04(this, 69);
                    Function0 function0 = this.A09;
                    String strA0I = 2ZT.A0I(r71, 2132018705);
                    1S9 r14 = Fv6.A0u(50);
                    if (!4HX.A1X(r20)) {
                        z = c4832McO.A04.length() > 0;
                    }
                    20X r6 = 1Rt.A02;
                    csz.A0h(function0);
                    C3148LoO c3148LoO = new C3148LoO();
                    c3148LoO.A05 = c1618L7lA06;
                    c3148LoO.A06 = c1618L7lA07;
                    c3148LoO.A08 = c1612L7fA010;
                    c3148LoO.A07 = c1618L7lA08;
                    c3148LoO.A04 = function0;
                    c3148LoO.A00 = r6;
                    c3148LoO.A03 = strA0I;
                    c3148LoO.A02 = "";
                    c3148LoO.A01 = r14;
                    c3148LoO.A0A = true;
                    c3148LoO.A0B = z;
                    c3148LoO.A09 = true;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c3148LoO);
                    1Rt r30 = 2QR.A04(2QL.A0Q(2H1.A08(r6, 100.0f), (1S9) null, 7Bs.A0d(), (Float) null, (Float) null), C1612L7f.A03(this, 87));
                    long jA07 = ANS.A07();
                    6C6 r25 = 8et.A0U;
                    1PS r7 = r71.A0D;
                    04s r8 = r7.A03.A01;
                    XTE xte = r8.A06;
                    boolean z2 = r8.A0O;
                    boolean z3 = r8.A0g;
                    Integer num = 0Rv.A00;
                    8ek r9 = Fv3.A0b(r7);
                    8ek.A05(r9, (4HX.A1X(r20) || c4832McO.A04.length() > 0) ? QJa.A00 : c5153Mhs.A06, L82.A01(102), L81.A0K(c5153Mhs, this, 46));
                    if (!4HX.A1X(r20) && c4832McO.A04.length() <= 0) {
                        Function0 function2 = this.A0A;
                        csz.A0q(function2, 0);
                        C2633Lg4 c2633Lg4 = new C2633Lg4();
                        c2633Lg4.A00 = function2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        8ek.A00(c2633Lg4, r9);
                    }
                    8ek.A00(new 2JV(Fv5.A0U(r6, 75), (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), r9);
                    c3175Lop = new 8er(r25, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r30, (2rI) null, (5pK) null, 9Pv.A0A(r7, xte, AbstractC1601L6u.A03(r7, 1, jA07), z2, z3), r9.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false);
                }
            }
            arrayListA0z.add(c3175Lop);
            return new 2IP(r60, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r71.A07();
            throw th;
        }
    }
}
