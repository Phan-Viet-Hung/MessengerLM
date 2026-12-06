package X;

import android.graphics.RectF;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LvR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3584LvR extends 1NX {
    public static final long A02 = 2J6.A0d(162);
    public static final long A03 = 2J6.A0d(120);
    public 1Rt A00;
    public C1743LCt A01;

    private final C3484Lto A03(65P r23, L9P l9p, C5344Mmo c5344Mmo) {
        int i;
        if (c5344Mmo.A06 == MC5.WARDROBE) {
            i = 2132029426;
        } else {
            i = 2132029264;
            if (AbstractC5346Mmq.A0P(r23, MGU.A0s)) {
                i = 2132029427;
            }
        }
        String strA0I = 2ZT.A0I(r23, i);
        NIY niyA13 = AbstractC1600L6t.A13(this.A01, 90);
        long jA07 = ANS.A07();
        return new C3484Lto(2H1.A0L(AbstractC5346Mmq.A0H(r23, Fv3.A0T(), MGY.A1t, null), AbstractC5346Mmq.A0K(r23, MGX.A0E)), l9p, MGT.A0l, "", strA0I, null, C6558NMg.A02(this, 134), C6570NMs.A00(l9p, this, 116), null, null, null, niyA13, 0, jA07, c5344Mmo.A0T, false, false);
    }

    public static void A04(C5344Mmo c5344Mmo, Object obj, Object obj2, AbstractCollection abstractCollection) {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(obj);
        if (c5344Mmo.A0N) {
            EnumC4147MDq enumC4147MDq = c5344Mmo.A04;
            C6558NMg c6558NMg = new C6558NMg(obj2, 132);
            C6558NMg c6558NMg2 = new C6558NMg(obj2, 133);
            csz.A0q(enumC4147MDq, 0);
            C3286Lqc c3286Lqc = new C3286Lqc();
            c3286Lqc.A00 = enumC4147MDq;
            c3286Lqc.A01 = c6558NMg;
            c3286Lqc.A02 = c6558NMg2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractCollection.add(c3286Lqc);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:151:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:156:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:92:0x031d  */
    /* JADX WARN: Code duplicated, block: B:97:0x032f  */
    public 1Jx render(2Gk r61) throws 0Up {
        boolean z;
        ArrayList arrayList;
        2IP c3222Lpa;
        EnumC4208MGa enumC4208MGa;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        2IP c3222Lpa2;
        EnumC4208MGa enumC4208MGa2;
        csz.A0q(r61, 0);
        r61.A09(428085311, 0);
        try {
            C1743LCt c1743LCt = this.A01;
            C5344Mmo c5344Mmo = (C5344Mmo) 4a9.A01(r61, c1743LCt.A0N);
            r61.A07();
            r61.A09(428085312, 0);
            L9P l9pA00 = AbstractC4943MeD.A00(r61);
            r61.A09(428085313, 0);
            2Vu r8 = C6564NMm.A01(r61, 68);
            Boolean bool = (Boolean) r8.getValue();
            boolean zBooleanValue = bool.booleanValue();
            r61.A09(428085314, 0);
            2nS.A00(r61, NIA.A01(r8, this, null, 88), new Object[]{Unit.INSTANCE});
            r61.A07();
            r61.A09(428085315, 0);
            2nS.A00(r61, new NHq(l9pA00, c5344Mmo, null, 6, zBooleanValue), new Object[]{bool});
            r61.A07();
            r61.A09(428085316, 0);
            boolean z6 = c5344Mmo.A0X;
            2nS.A00(r61, new NHr(l9pA00, this, c5344Mmo, null, 0), new Object[]{Boolean.valueOf(z6)});
            r61.A07();
            MC5 mc5 = c5344Mmo.A06;
            int i = mc5 == MC5.LANDING ? 0 : 250;
            r61.A09(428085317, 0);
            2mc.A01(r61, new L88(i, 22), new Object[]{mc5});
            r61.A07();
            2JS r48 = 2JS.A04;
            1Rt r44 = 2QR.A07(this.A00, C6613NOk.A04(this, 163), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            String str = c5344Mmo.A0B;
            if (!c5344Mmo.A0V && !(c5344Mmo.A03 instanceof C3929M4u)) {
                z = c5344Mmo.A0Q;
            }
            boolean z7 = c5344Mmo.A0L;
            boolean z8 = c5344Mmo.A0K;
            NIU niuA14 = AbstractC1600L6t.A14(c1743LCt, 109);
            NIU niuA15 = AbstractC1600L6t.A14(c1743LCt, 110);
            NIU niuA16 = AbstractC1600L6t.A14(c1743LCt, 111);
            NIU niuA17 = AbstractC1600L6t.A14(c1743LCt, 112);
            NIU niuA18 = AbstractC1600L6t.A14(c1743LCt, 113);
            boolean z9 = c5344Mmo.A0U;
            NIU niuA19 = AbstractC1600L6t.A14(c1743LCt, 114);
            Float f = c5344Mmo.A08;
            MC5 mc6 = MC5.FACE_SWAP;
            List list = mc5 == mc6 ? c5344Mmo.A0G : QJa.A00;
            RectF rectF = mc5 == mc6 ? c5344Mmo.A02 : null;
            NIY niyA13 = AbstractC1600L6t.A13(c1743LCt, 93);
            boolean z10 = c5344Mmo.A0M;
            NIY niyA14 = AbstractC1600L6t.A13(c1743LCt, 94);
            20X r18 = 1Rt.A02;
            Float fA0d = 7Bs.A0d();
            1Rt r17 = 2H1.A02(2QL.A0Q(r18, (1S9) null, fA0d, fA0d, (Float) null));
            csz.A0q(str, 0);
            csz.A0q(list, 13);
            C3185Loz c3185Loz = new C3185Loz();
            c3185Loz.A03 = str;
            c3185Loz.A0G = z;
            c3185Loz.A0E = z7;
            c3185Loz.A0D = z8;
            c3185Loz.A0A = niuA14;
            c3185Loz.A07 = niuA15;
            c3185Loz.A06 = niuA16;
            c3185Loz.A05 = niuA17;
            c3185Loz.A09 = niuA18;
            c3185Loz.A0H = z9;
            c3185Loz.A08 = niuA19;
            c3185Loz.A02 = f;
            c3185Loz.A0I = zBooleanValue;
            c3185Loz.A04 = list;
            c3185Loz.A00 = rectF;
            c3185Loz.A0C = niyA13;
            c3185Loz.A0F = z10;
            c3185Loz.A0B = niyA14;
            c3185Loz.A01 = r17;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3185Loz);
            int iOrdinal = mc5.ordinal();
            if (iOrdinal == 0) {
                1Rt r19 = 4bK.A02(r61.A0D, 2H1.A02(r18), "unified_intent_bottom_content");
                ArrayList arrayListA0z2 = 001.A0z();
                1nX r5 = 39B.A05();
                r5.add(MC6.EDIT);
                r5.add(MC6.RESTYLE);
                if (c5344Mmo.A0S) {
                    r5.add(MC6.FACE_SWAP);
                    if (c5344Mmo.A0O) {
                        r5.add(MC6.ADD_ME);
                    }
                }
                r5.add(MC6.WARDROBE);
                1nX r7 = 39B.A07(r5);
                NIY niyA15 = AbstractC1600L6t.A13(c1743LCt, 95);
                L7H l7hA02 = L7H.A02(this, 108);
                C2887LkB c2887LkB = new C2887LkB();
                c2887LkB.A01 = r7;
                c2887LkB.A02 = niyA15;
                c2887LkB.A03 = l7hA02;
                c2887LkB.A00 = r18;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c2887LkB);
                arrayList = arrayListA0z;
                arrayList.add(new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
            } else if (iOrdinal == 1) {
                1Rt r6 = 2H1.A02(r18);
                Float fValueOf = Float.valueOf(0.0f);
                1Rt r50 = 4bK.A02(r61.A0D, 2QL.A0Q(r6, (1S9) null, (Float) null, fValueOf, (Float) null), "unified_intent_bottom_content");
                ArrayList arrayListA0z3 = 001.A0z();
                if (c5344Mmo.A07 != MC6.EDIT) {
                    if (!zBooleanValue && !z6) {
                        1Rt r9 = 2H1.A02(r18);
                        long j = A02;
                        1Rt r13 = AbstractC1603L6w.A0G(2H1.A0C(2H1.A09(r9, j), j));
                        int iIntValue = c5344Mmo.A09.intValue();
                        if (iIntValue == 1) {
                            c3222Lpa = new C3222Lpa();
                            c3222Lpa.A00 = r13;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else if (iIntValue == 2) {
                            List list2 = c5344Mmo.A0I;
                            if (list2.isEmpty()) {
                                c3222Lpa = new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                            } else {
                                String str2 = c5344Mmo.A0E;
                                Object obj = null;
                                if (str2 != null && (!(list2 instanceof Collection) || !list2.isEmpty())) {
                                    Iterator it = list2.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            str2 = ((C4429MPe) QJb.A0x(list2)).A03;
                                            break;
                                        }
                                    } while (!str2.equals(((C4429MPe) it.next()).A03));
                                } else {
                                    str2 = ((C4429MPe) QJb.A0x(list2)).A03;
                                    break;
                                }
                                for (Object obj2 : list2) {
                                    if (csz.areEqual(((C4429MPe) obj2).A03, str2)) {
                                        obj = obj2;
                                        break;
                                    }
                                }
                                C4429MPe c4429MPe = (C4429MPe) obj;
                                if (c4429MPe == null || (enumC4208MGa = c4429MPe.A01) == null) {
                                    enumC4208MGa = c5344Mmo.A05;
                                }
                                ArrayList arrayListA02 = 39B.A02(list2);
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    arrayListA02.add(((C4429MPe) it2.next()).A01);
                                }
                                boolean zA0o = 002.A0o(arrayListA02.indexOf(enumC4208MGa));
                                long j2 = Gb1.A0F;
                                List list3 = (List) c5344Mmo.A0J.get(enumC4208MGa);
                                C6635NPg c6635NPg = new C6635NPg(this, 4);
                                NPZ npz = new NPZ(this, 16);
                                if (c5344Mmo.A0Y) {
                                    z2 = zA0o;
                                }
                                C6558NMg c6558NMgA02 = C6558NMg.A02(l9pA00, 135);
                                if (c5344Mmo.A0Z) {
                                    z3 = zA0o;
                                }
                                c3222Lpa = new Gb1(r13, enumC4208MGa, str2, list2, list3, c6558NMgA02, C6558NMg.A02(this, 136), AbstractC1600L6t.A13(this.A01, 91), npz, c6635NPg, z2, z3, false, c5344Mmo.A0T);
                            }
                        } else {
                            if (iIntValue != 3 && iIntValue != 0) {
                                throw 18k.A1A();
                            }
                            c3222Lpa = new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                        }
                        arrayListA0z3.add(c3222Lpa);
                    } else if (AbstractC5346Mmq.A0P(r61, MGU.A0t)) {
                        C6615NOm c6615NOmA04 = C6615NOm.A04(l9pA00, this, 81);
                        NIY niyA16 = AbstractC1600L6t.A13(this.A01, 89);
                        1Rt r10 = AbstractC1603L6w.A0G(2QL.A0Q(Fv5.A0U(2H1.A02(r18), 42), (1S9) null, (Float) null, fValueOf, (Float) null));
                        C2800Lim c2800Lim = new C2800Lim();
                        c2800Lim.A02 = c6615NOmA04;
                        c2800Lim.A01 = niyA16;
                        c2800Lim.A00 = r10;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z3.add(c2800Lim);
                    }
                }
                arrayListA0z3.add(A03(r61, l9pA00, c5344Mmo));
                arrayList = arrayListA0z;
                arrayList.add(new 2IP(r50, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
            } else if (iOrdinal == 2) {
                1Rt r11 = 2H1.A02(r18);
                Float fValueOf2 = Float.valueOf(0.0f);
                1Rt r110 = 4bK.A02(r61.A0D, 2H1.A0C(2QL.A0Q(r11, (1S9) null, (Float) null, fValueOf2, (Float) null), A03), "unified_intent_bottom_content");
                ArrayList arrayListA0z4 = 001.A0z();
                if (c5344Mmo.A0R) {
                    C3499Lu3 c3499Lu3 = new C3499Lu3();
                    c3499Lu3.A00 = 5;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z4.add(c3499Lu3);
                } else {
                    boolean z11 = c5344Mmo.A03 instanceof C3929M4u;
                    long j3 = C3434Lt0.A09;
                    List list4 = c5344Mmo.A0H;
                    String str3 = c5344Mmo.A0F;
                    boolean z12 = !z11;
                    C6613NOk c6613NOkA04 = C6613NOk.A04(this, 161);
                    C6558NMg c6558NMgA03 = C6558NMg.A02(this, 130);
                    long jA0E = 2J6.A0E();
                    1S9 r12 = 1S9.A06(jA0E);
                    1S9 r14 = 1S9.A06(jA0E);
                    1Rt r15 = 2QL.A0Q(2H1.A02(r18), (1S9) null, (Float) null, fValueOf2, (Float) null);
                    csz.A0q(list4, 0);
                    C3434Lt0 c3434Lt0 = new C3434Lt0();
                    c3434Lt0.A05 = list4;
                    c3434Lt0.A04 = str3;
                    c3434Lt0.A08 = z12;
                    c3434Lt0.A00 = 7;
                    c3434Lt0.A07 = c6613NOkA04;
                    c3434Lt0.A06 = c6558NMgA03;
                    c3434Lt0.A03 = r12;
                    c3434Lt0.A02 = r14;
                    c3434Lt0.A01 = r15;
                    A04(c5344Mmo, c3434Lt0, this, arrayListA0z4);
                }
                arrayList = arrayListA0z;
                arrayList.add(new 2IP(r110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
            } else if (iOrdinal == 3) {
                1Rt r16 = 2H1.A02(r18);
                Float fValueOf3 = Float.valueOf(0.0f);
                1Rt r111 = 4bK.A02(r61.A0D, 2H1.A0C(2QL.A0Q(r16, (1S9) null, (Float) null, fValueOf3, (Float) null), A03), "unified_intent_bottom_content");
                ArrayList arrayListA0z5 = 001.A0z();
                if (c5344Mmo.A0R) {
                    C3499Lu3 c3499Lu4 = new C3499Lu3();
                    c3499Lu4.A00 = 5;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z5.add(c3499Lu4);
                } else {
                    if (!c5344Mmo.A0Q) {
                        z4 = c5344Mmo.A0P;
                    }
                    long j4 = C3434Lt0.A09;
                    List list5 = c5344Mmo.A0H;
                    String str4 = c5344Mmo.A0F;
                    if (!z4) {
                        z5 = c5344Mmo.A0G.isEmpty() ? false : true;
                    }
                    C6613NOk c6613NOkA05 = C6613NOk.A04(this, 162);
                    C6558NMg c6558NMgA04 = C6558NMg.A02(this, 131);
                    long jA0E2 = 2J6.A0E();
                    1S9 r20 = 1S9.A06(jA0E2);
                    1S9 r21 = 1S9.A06(jA0E2);
                    1Rt r112 = 2QL.A0Q(2H1.A02(r18), (1S9) null, (Float) null, fValueOf3, (Float) null);
                    csz.A0q(list5, 0);
                    C3434Lt0 c3434Lt1 = new C3434Lt0();
                    c3434Lt1.A05 = list5;
                    c3434Lt1.A04 = str4;
                    c3434Lt1.A08 = z5;
                    c3434Lt1.A00 = 7;
                    c3434Lt1.A07 = c6613NOkA05;
                    c3434Lt1.A06 = c6558NMgA04;
                    c3434Lt1.A03 = r20;
                    c3434Lt1.A02 = r21;
                    c3434Lt1.A01 = r112;
                    A04(c5344Mmo, c3434Lt1, this, arrayListA0z5);
                }
                arrayList = arrayListA0z;
                arrayList.add(new 2IP(r111, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
            } else {
                if (iOrdinal != 4) {
                    throw 18k.A1A();
                }
                1Rt r51 = 4bK.A02(r61.A0D, 2QL.A0Q(2H1.A02(r18), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), "unified_intent_bottom_content");
                ArrayList arrayListA0z6 = 001.A0z();
                if (!zBooleanValue && !z6) {
                    1Rt r22 = 2H1.A02(r18);
                    long j5 = A02;
                    1Rt r113 = AbstractC1603L6w.A0G(2H1.A0C(2H1.A09(r22, j5), j5));
                    int iIntValue2 = c5344Mmo.A09.intValue();
                    if (iIntValue2 == 1) {
                        c3222Lpa2 = new C3222Lpa();
                        c3222Lpa2.A00 = r113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else if (iIntValue2 == 2) {
                        List list6 = c5344Mmo.A0I;
                        if (list6.isEmpty()) {
                            c3222Lpa2 = new 2IP(r113, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                        } else {
                            String str5 = c5344Mmo.A0E;
                            Object obj3 = null;
                            if (str5 != null && (!(list6 instanceof Collection) || !list6.isEmpty())) {
                                Iterator it3 = list6.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        str5 = ((C4429MPe) QJb.A0x(list6)).A03;
                                        break;
                                    }
                                } while (!str5.equals(((C4429MPe) it3.next()).A03));
                            } else {
                                str5 = ((C4429MPe) QJb.A0x(list6)).A03;
                                break;
                            }
                            for (Object obj4 : list6) {
                                if (csz.areEqual(((C4429MPe) obj4).A03, str5)) {
                                    obj3 = obj4;
                                    break;
                                }
                            }
                            C4429MPe c4429MPe2 = (C4429MPe) obj3;
                            if (c4429MPe2 == null || (enumC4208MGa2 = c4429MPe2.A01) == null) {
                                enumC4208MGa2 = c5344Mmo.A05;
                            }
                            long j6 = Gb1.A0F;
                            c3222Lpa2 = new Gb1(r113, enumC4208MGa2, str5, list6, (List) c5344Mmo.A0J.get(enumC4208MGa2), C6564NMm.A05(66), C6564NMm.A05(67), AbstractC1600L6t.A13(this.A01, 92), new NPZ(this, 17), new C6635NPg(this, 5), false, false, false, c5344Mmo.A0T);
                        }
                    } else {
                        if (iIntValue2 != 3 && iIntValue2 != 0) {
                            throw 18k.A1A();
                        }
                        c3222Lpa2 = new 2IP(r113, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                    }
                    arrayListA0z6.add(c3222Lpa2);
                }
                arrayListA0z6.add(A03(r61, l9pA00, c5344Mmo));
                arrayList = arrayListA0z;
                arrayList.add(new 2IP(r51, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
            }
            return new 2IP(r44, (1S9) null, (1S9) null, (2JS) null, r48, (2JR) null, (5tT) null, (String) null, arrayList, false);
        } catch (Throwable th) {
            r61.A07();
            throw th;
        }
    }
}
