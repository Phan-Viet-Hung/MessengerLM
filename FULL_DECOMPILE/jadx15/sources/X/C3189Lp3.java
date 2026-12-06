package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lp3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3189Lp3 extends 1NX {
    public 1Rt A00;
    public C5333Mmd A01;
    public String A02;
    public String A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function0 A0C;
    public Function0 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public Function1 A0I;
    public Function1 A0J;
    public Function1 A0K;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:69:0x0160  */
    /* JADX WARN: Code duplicated, block: B:71:0x0167  */
    /* JADX WARN: Code duplicated, block: B:74:0x0184  */
    /* JADX WARN: Code duplicated, block: B:77:0x03bb  */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0160, please report this as an issue */
    public 1Jx render(2Gk r39) throws 0Up {
        C6002MzC c6002MzC;
        MQ7 mq7;
        Integer num;
        Integer num2;
        String str;
        C4409MOk c4409MOk;
        String str2;
        boolean z;
        InterfaceC6678NQy interfaceC6678NQy;
        boolean z2;
        MCT mct;
        String strName;
        int iA00;
        String str3;
        List list;
        Object next;
        csz.A0q(r39, 0);
        Object objA0y = AbstractC1601L6u.A0y(r39, AbstractC4595MVu.A00);
        if (!(objA0y instanceof C6002MzC) || (c6002MzC = (C6002MzC) objA0y) == null) {
            throw 001.A0Q("The pick sheet requires a host renderer with pick controls");
        }
        Locale localeA14 = Fv8.A14();
        r39.A09(144047417, 0);
        try {
            C5221Mk0 c5221Mk0 = (C5221Mk0) L7G.A01(r39, localeA14, new Object[]{localeA14}, 122);
            r39.A07();
            r39.A09(144047418, 0);
            List listA13 = Fv7.A13(r39, C1664L9f.A03(r39, this, 116), new Object[]{localeA14});
            C5333Mmd c5333Mmd = this.A01;
            C4845Mcc c4845MccA07 = c5333Mmd.A07();
            if (c4845MccA07 == null || (list = c4845MccA07.A0I) == null) {
                mq7 = null;
            } else {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!csz.areEqual(((MQ7) next).A06, c5333Mmd.A0B));
                mq7 = (MQ7) next;
            }
            r39.A09(144047419, 0);
            List listA15 = Fv6.A15(r39, L7G.A03(c4845MccA07, 123), new Object[]{c4845MccA07 != null ? c4845MccA07.A0I : null});
            1Rt r0 = this.A00;
            int iIntValue = c5333Mmd.A07.intValue();
            if (iIntValue == 0 || iIntValue == 1) {
                num = 0Rv.A00;
            } else if (iIntValue == 2) {
                num = 0Rv.A01;
            } else if (iIntValue == 3) {
                num = 0Rv.A0C;
            } else {
                if (iIntValue != 4) {
                    throw 18k.A1A();
                }
                num = 0Rv.A0N;
            }
            InterfaceC6677NQx interfaceC6677NQx = c5333Mmd.A02;
            if (interfaceC6677NQx.equals(C6008MzI.A00)) {
                num2 = 0Rv.A00;
            } else if (interfaceC6677NQx.equals(C6007MzH.A00)) {
                num2 = 0Rv.A01;
            } else {
                if (!(interfaceC6677NQx instanceof C6006MzG)) {
                    throw 18k.A1A();
                }
                num2 = 0Rv.A0C;
            }
            if (c4845MccA07 == null || (str = c4845MccA07.A0H) == null) {
                str = "";
            }
            if (mq7 != null) {
                String str4 = mq7.A07;
                int i = mq7.A00;
                String str5 = mq7.A05;
                if (str5 == null && (str5 = c4845MccA07.A0F) == null) {
                    str5 = c4845MccA07.A0A;
                }
                String str6 = mq7.A06;
                csz.A0q(listA15, 0);
                csz.A0o(str6);
                LinkedHashSet linkedHashSetA18 = 4HW.A18();
                Iterator it2 = listA15.iterator();
                do {
                    if (!it2.hasNext()) {
                        iA00 = AbstractC4982Mer.A00(null, str6);
                        break;
                    }
                    MKO mko = (MKO) it2.next();
                    String str7 = mko.A00;
                    str3 = mko.A01;
                    iA00 = AbstractC4982Mer.A00(str7, str3);
                    if (!linkedHashSetA18.add(Integer.valueOf(iA00))) {
                        int[] iArr = AbstractC4982Mer.A00;
                        int i2 = 0;
                        do {
                            int i3 = iArr[i2];
                            if (linkedHashSetA18.add(Integer.valueOf(i3))) {
                                iA00 = 4HW.A00(i3);
                                break;
                            }
                            i2++;
                        } while (i2 < 3);
                    }
                } while (!str6.equals(str3));
                csz.A0q(str4, 0);
                c4409MOk = new C4409MOk();
                c4409MOk.A03 = str4;
                c4409MOk.A01 = i;
                c4409MOk.A02 = str5;
                c4409MOk.A00 = iA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c4409MOk = null;
            }
            if (c4845MccA07 != null) {
                str2 = c4845MccA07.A0A;
                z = true;
                if (!c4845MccA07.A0K) {
                }
                int i4 = c5333Mmd.A01;
                String str8 = c5333Mmd.A0A;
                Integer num3 = c5333Mmd.A08;
                C4770MbN c4770MbN = c5333Mmd.A06;
                int i5 = c4770MbN.A00;
                int iA06 = c5333Mmd.A06();
                int i6 = c4770MbN.A01;
                boolean zA08 = c5333Mmd.A08();
                interfaceC6678NQy = c5333Mmd.A03;
                if (!(interfaceC6678NQy instanceof C6011MzL)) {
                    z2 = c5333Mmd.A04 instanceof C6011MzL;
                }
                boolean z3 = interfaceC6678NQy instanceof C6009MzJ;
                boolean z4 = c5333Mmd.A04 instanceof C6009MzJ;
                int i7 = c5333Mmd.A00;
                String str9 = c5333Mmd.A0C;
                String str10 = this.A02;
                String str11 = this.A03;
                mct = c5333Mmd.A05;
                if (mct != null) {
                    strName = mct.name();
                } else {
                    strName = null;
                }
                csz.A0q(str10, 19);
                csz.A0q(listA13, 21);
                C4847Mce c4847Mce = new C4847Mce();
                c4847Mce.A08 = num;
                c4847Mce.A07 = num2;
                c4847Mce.A0E = str;
                c4847Mce.A06 = c4409MOk;
                c4847Mce.A0C = str2;
                c4847Mce.A0J = z;
                c4847Mce.A04 = i4;
                c4847Mce.A0D = str8;
                c4847Mce.A09 = num3;
                c4847Mce.A03 = i5;
                c4847Mce.A02 = iA06;
                c4847Mce.A05 = i6;
                c4847Mce.A01 = 6;
                c4847Mce.A0I = zA08;
                c4847Mce.A0L = z2;
                c4847Mce.A0K = z3;
                c4847Mce.A0M = z4;
                c4847Mce.A00 = i7;
                c4847Mce.A0G = str9;
                c4847Mce.A0A = str10;
                c4847Mce.A0B = str11;
                c4847Mce.A0H = listA13;
                c4847Mce.A0F = strName;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                String strA0I = 2ZT.A0I(r39, 2132019173);
                String strA0I2 = 2ZT.A0I(r39, 2132019154);
                String strA0I3 = 2ZT.A0I(r39, 2132019161);
                String strA0I4 = 2ZT.A0I(r39, 2132019158);
                String strA0I5 = 2ZT.A0I(r39, 2132019175);
                String strA0I6 = 2ZT.A0I(r39, 2132019187);
                String strA0I7 = 2ZT.A0I(r39, 2132019185);
                String strA0I8 = 2ZT.A0I(r39, 2132019176);
                String strA0I9 = 2ZT.A0I(r39, 2132019178);
                String strA0I10 = 2ZT.A0I(r39, 2132019172);
                String strA0I11 = 2ZT.A0I(r39, 2132019169);
                String strA0I12 = 2ZT.A0I(r39, 2132019171);
                String strA0I13 = 2ZT.A0I(r39, 2132019159);
                String strA0I14 = 2ZT.A0I(r39, 2132019168);
                String strA0I15 = 2ZT.A0I(r39, 2132019155);
                String strA0I16 = 2ZT.A0I(r39, 2132019170);
                String strA0I17 = 2ZT.A0I(r39, 2132019177);
                String strA0I18 = 2ZT.A0I(r39, 2132019160);
                String strA0I19 = 2ZT.A0I(r39, 2132019183);
                String strA0I20 = 2ZT.A0I(r39, 2132019184);
                String strA0I21 = 2ZT.A0I(r39, 2132019166);
                String strA0I22 = 2ZT.A0I(r39, 2132019180);
                String strA0I23 = 2ZT.A0I(r39, 2132019181);
                String strA0I24 = 2ZT.A0I(r39, 2132019179);
                String strA0I25 = 2ZT.A0I(r39, 2132019182);
                C6615NOm c6615NOmA04 = C6615NOm.A04(c5221Mk0, r39, 25);
                C6615NOm c6615NOmA05 = C6615NOm.A04(c5221Mk0, r39, 26);
                L81 l81A0K = L81.A0K(c5221Mk0, r39, 43);
                L89 l89A00 = L89.A00(c5221Mk0, this, r39, 73);
                C1612L7f c1612L7fA03 = C1612L7f.A03(r39, 47);
                MQJ mqj = new MQJ();
                mqj.A0P = localeA14;
                mqj.A0F = strA0I;
                mqj.A00 = strA0I2;
                mqj.A04 = strA0I3;
                mqj.A01 = strA0I4;
                mqj.A0D = strA0I5;
                mqj.A0O = strA0I6;
                mqj.A0M = strA0I7;
                mqj.A0H = strA0I8;
                mqj.A0J = strA0I9;
                mqj.A0E = strA0I10;
                mqj.A08 = strA0I11;
                mqj.A0C = strA0I12;
                mqj.A02 = strA0I13;
                mqj.A06 = strA0I14;
                mqj.A07 = strA0I15;
                mqj.A0B = strA0I16;
                mqj.A03 = strA0I18;
                mqj.A0K = strA0I19;
                mqj.A0L = strA0I20;
                mqj.A05 = strA0I21;
                mqj.A0A = strA0I22;
                mqj.A0G = strA0I23;
                mqj.A09 = strA0I24;
                mqj.A0N = strA0I25;
                mqj.A0T = c6615NOmA04;
                mqj.A0S = c6615NOmA05;
                mqj.A0U = l81A0K;
                mqj.A0Q = l89A00;
                mqj.A0R = c1612L7fA03;
                mqj.A0I = strA0I17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Function0 function0 = this.A0B;
                Function1 function1 = this.A0E;
                Function1 function2 = this.A0J;
                Function0 function3 = this.A0A;
                Function1 function4 = this.A0F;
                Function1 function5 = this.A0K;
                Function0 function6 = this.A0C;
                Function0 function7 = this.A09;
                Function0 function8 = this.A0D;
                Function0 function9 = this.A07;
                Function1 function10 = this.A0H;
                C1612L7f c1612L7fA04 = C1612L7f.A03(this, 48);
                Function0 function11 = this.A08;
                Function1 function12 = this.A0G;
                Function0 function13 = this.A06;
                Function0 function14 = this.A05;
                Function0 function15 = this.A04;
                csz.A0q(function0, 0);
                Fv8.A1R(function1, function2, function3, function4, function5);
                ANS.A1H(function6, function7, function8);
                csz.A0m(function9);
                csz.A0d(function10);
                csz.A0q(function11, 12);
                Dhi.A19(function12, function13);
                csz.A0q(function15, 16);
                MQF mqf = new MQF();
                mqf.A07 = function0;
                mqf.A0A = function1;
                mqf.A0F = function2;
                mqf.A06 = function3;
                mqf.A0B = function4;
                mqf.A0G = function5;
                mqf.A08 = function6;
                mqf.A04 = function7;
                mqf.A09 = function8;
                mqf.A05 = function9;
                mqf.A0D = function10;
                mqf.A0E = c1612L7fA04;
                mqf.A03 = function11;
                mqf.A0C = function12;
                mqf.A02 = function13;
                mqf.A01 = function14;
                mqf.A00 = function15;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                csz.A0g(c6002MzC);
                csz.A0h(r0);
                C3589LvW c3589LvW = new C3589LvW();
                c3589LvW.A03 = c4847Mce;
                c3589LvW.A04 = mqj;
                c3589LvW.A02 = mqf;
                c3589LvW.A01 = c6002MzC;
                c3589LvW.A00 = r0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3589LvW;
            }
            str2 = null;
            z = false;
            int i8 = c5333Mmd.A01;
            String str12 = c5333Mmd.A0A;
            Integer num4 = c5333Mmd.A08;
            C4770MbN c4770MbN2 = c5333Mmd.A06;
            int i9 = c4770MbN2.A00;
            int iA07 = c5333Mmd.A06();
            int i10 = c4770MbN2.A01;
            boolean zA09 = c5333Mmd.A08();
            interfaceC6678NQy = c5333Mmd.A03;
            if (!(interfaceC6678NQy instanceof C6011MzL)) {
                if (c5333Mmd.A04 instanceof C6011MzL) {
                }
            }
            boolean z5 = interfaceC6678NQy instanceof C6009MzJ;
            boolean z6 = c5333Mmd.A04 instanceof C6009MzJ;
            int i11 = c5333Mmd.A00;
            String str13 = c5333Mmd.A0C;
            String str14 = this.A02;
            String str15 = this.A03;
            mct = c5333Mmd.A05;
            if (mct != null) {
                strName = mct.name();
            } else {
                strName = null;
            }
            csz.A0q(str14, 19);
            csz.A0q(listA13, 21);
            C4847Mce c4847Mce2 = new C4847Mce();
            c4847Mce2.A08 = num;
            c4847Mce2.A07 = num2;
            c4847Mce2.A0E = str;
            c4847Mce2.A06 = c4409MOk;
            c4847Mce2.A0C = str2;
            c4847Mce2.A0J = z;
            c4847Mce2.A04 = i8;
            c4847Mce2.A0D = str12;
            c4847Mce2.A09 = num4;
            c4847Mce2.A03 = i9;
            c4847Mce2.A02 = iA07;
            c4847Mce2.A05 = i10;
            c4847Mce2.A01 = 6;
            c4847Mce2.A0I = zA09;
            c4847Mce2.A0L = z2;
            c4847Mce2.A0K = z5;
            c4847Mce2.A0M = z6;
            c4847Mce2.A00 = i11;
            c4847Mce2.A0G = str13;
            c4847Mce2.A0A = str14;
            c4847Mce2.A0B = str15;
            c4847Mce2.A0H = listA13;
            c4847Mce2.A0F = strName;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strA0I26 = 2ZT.A0I(r39, 2132019173);
            String strA0I27 = 2ZT.A0I(r39, 2132019154);
            String strA0I28 = 2ZT.A0I(r39, 2132019161);
            String strA0I29 = 2ZT.A0I(r39, 2132019158);
            String strA0I30 = 2ZT.A0I(r39, 2132019175);
            String strA0I31 = 2ZT.A0I(r39, 2132019187);
            String strA0I32 = 2ZT.A0I(r39, 2132019185);
            String strA0I33 = 2ZT.A0I(r39, 2132019176);
            String strA0I34 = 2ZT.A0I(r39, 2132019178);
            String strA0I110 = 2ZT.A0I(r39, 2132019172);
            String strA0I111 = 2ZT.A0I(r39, 2132019169);
            String strA0I112 = 2ZT.A0I(r39, 2132019171);
            String strA0I113 = 2ZT.A0I(r39, 2132019159);
            String strA0I114 = 2ZT.A0I(r39, 2132019168);
            String strA0I115 = 2ZT.A0I(r39, 2132019155);
            String strA0I116 = 2ZT.A0I(r39, 2132019170);
            String strA0I117 = 2ZT.A0I(r39, 2132019177);
            String strA0I118 = 2ZT.A0I(r39, 2132019160);
            String strA0I119 = 2ZT.A0I(r39, 2132019183);
            String strA0I210 = 2ZT.A0I(r39, 2132019184);
            String strA0I211 = 2ZT.A0I(r39, 2132019166);
            String strA0I212 = 2ZT.A0I(r39, 2132019180);
            String strA0I213 = 2ZT.A0I(r39, 2132019181);
            String strA0I214 = 2ZT.A0I(r39, 2132019179);
            String strA0I215 = 2ZT.A0I(r39, 2132019182);
            C6615NOm c6615NOmA06 = C6615NOm.A04(c5221Mk0, r39, 25);
            C6615NOm c6615NOmA07 = C6615NOm.A04(c5221Mk0, r39, 26);
            L81 l81A0K2 = L81.A0K(c5221Mk0, r39, 43);
            L89 l89A01 = L89.A00(c5221Mk0, this, r39, 73);
            C1612L7f c1612L7fA05 = C1612L7f.A03(r39, 47);
            MQJ mqj2 = new MQJ();
            mqj2.A0P = localeA14;
            mqj2.A0F = strA0I26;
            mqj2.A00 = strA0I27;
            mqj2.A04 = strA0I28;
            mqj2.A01 = strA0I29;
            mqj2.A0D = strA0I30;
            mqj2.A0O = strA0I31;
            mqj2.A0M = strA0I32;
            mqj2.A0H = strA0I33;
            mqj2.A0J = strA0I34;
            mqj2.A0E = strA0I110;
            mqj2.A08 = strA0I111;
            mqj2.A0C = strA0I112;
            mqj2.A02 = strA0I113;
            mqj2.A06 = strA0I114;
            mqj2.A07 = strA0I115;
            mqj2.A0B = strA0I116;
            mqj2.A03 = strA0I118;
            mqj2.A0K = strA0I119;
            mqj2.A0L = strA0I210;
            mqj2.A05 = strA0I211;
            mqj2.A0A = strA0I212;
            mqj2.A0G = strA0I213;
            mqj2.A09 = strA0I214;
            mqj2.A0N = strA0I215;
            mqj2.A0T = c6615NOmA06;
            mqj2.A0S = c6615NOmA07;
            mqj2.A0U = l81A0K2;
            mqj2.A0Q = l89A01;
            mqj2.A0R = c1612L7fA05;
            mqj2.A0I = strA0I117;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Function0 function16 = this.A0B;
            Function1 function17 = this.A0E;
            Function1 function18 = this.A0J;
            Function0 function19 = this.A0A;
            Function1 function20 = this.A0F;
            Function1 function21 = this.A0K;
            Function0 function22 = this.A0C;
            Function0 function23 = this.A09;
            Function0 function24 = this.A0D;
            Function0 function25 = this.A07;
            Function1 function110 = this.A0H;
            C1612L7f c1612L7fA06 = C1612L7f.A03(this, 48);
            Function0 function111 = this.A08;
            Function1 function112 = this.A0G;
            Function0 function113 = this.A06;
            Function0 function114 = this.A05;
            Function0 function115 = this.A04;
            csz.A0q(function16, 0);
            Fv8.A1R(function17, function18, function19, function20, function21);
            ANS.A1H(function22, function23, function24);
            csz.A0m(function25);
            csz.A0d(function110);
            csz.A0q(function111, 12);
            Dhi.A19(function112, function113);
            csz.A0q(function115, 16);
            MQF mqf2 = new MQF();
            mqf2.A07 = function16;
            mqf2.A0A = function17;
            mqf2.A0F = function18;
            mqf2.A06 = function19;
            mqf2.A0B = function20;
            mqf2.A0G = function21;
            mqf2.A08 = function22;
            mqf2.A04 = function23;
            mqf2.A09 = function24;
            mqf2.A05 = function25;
            mqf2.A0D = function110;
            mqf2.A0E = c1612L7fA06;
            mqf2.A03 = function111;
            mqf2.A0C = function112;
            mqf2.A02 = function113;
            mqf2.A01 = function114;
            mqf2.A00 = function115;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            csz.A0g(c6002MzC);
            csz.A0h(r0);
            C3589LvW c3589LvW2 = new C3589LvW();
            c3589LvW2.A03 = c4847Mce2;
            c3589LvW2.A04 = mqj2;
            c3589LvW2.A02 = mqf2;
            c3589LvW2.A01 = c6002MzC;
            c3589LvW2.A00 = r0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c3589LvW2;
        } catch (Throwable th) {
            r39.A07();
            throw th;
        }
    }
}
