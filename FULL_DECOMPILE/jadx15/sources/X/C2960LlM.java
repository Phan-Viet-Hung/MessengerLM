package X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LlM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2960LlM extends 1NX {
    public MLF A00;
    public String A01;
    public Function1 A02;
    public C5309Mm7 A03;
    public NTK A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:132:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:187:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    public 1Jx render(2Gk r73) throws 0S4 {
        NEU neu;
        List list;
        List listA15;
        Iterator it;
        int i;
        String strA0x;
        int iA00;
        MPG mpg;
        List list2;
        String strA0I;
        boolean z;
        String str;
        boolean z2;
        2JV r1;
        AU7 c2979Llf;
        Iterator it2;
        int i2;
        String strA0n;
        String str2;
        csz.A0q(r73, 0);
        r73.A09(-40481204, 0);
        try {
            MLF mlf = this.A00;
            MPN mpn = (MPN) 4a9.A01(r73, mlf.A02);
            r73.A07();
            r73.A09(-40481203, 0);
            2Vu r26 = Fv5.A0H(r73, C1618L7l.A04(this, 121));
            if (mpn != null) {
                neu = mpn.A03;
                if (neu == null || (list = neu.A01) == null) {
                }
                r73.A09(-40481202, 0);
                listA15 = Fv6.A15(r73, C1618L7l.A04(list, 122), new Object[]{list});
                r73.A09(-40481201, 0);
                List listA13 = Fv7.A13(r73, C1618L7l.A04(list, 120), new Object[]{list});
                it = list.iterator();
                i = 0;
                while (true) {
                    if (it.hasNext()) {
                        i = -1;
                        break;
                    }
                    str2 = ((MPG) it.next()).A00;
                    if (str2 == null && str2.equalsIgnoreCase("sources")) {
                        break;
                    }
                    i++;
                }
                r73.A09(-40481200, 0);
                int iA03 = Fv8.A03(r73, L7X.A00(list, i, 36), new Object[]{list});
                r73.A09(-40481199, 0);
                List listA16 = Fv6.A15(r73, new NMM(r73, i, listA13, iA03, 7), new Object[]{listA13, Integer.valueOf(i), Integer.valueOf(iA03)});
                strA0x = Fv3.A0x(r26);
                csz.A0q(listA15, 0);
                if (listA15.isEmpty()) {
                    iA00 = 0;
                } else {
                    int i3 = -1;
                    if (strA0x != null) {
                        it2 = listA15.iterator();
                        i2 = 0;
                        while (it2.hasNext()) {
                            strA0n = 001.A0n(it2);
                            if (strA0n == null && strA0n.equalsIgnoreCase(strA0x)) {
                                i3 = i2;
                                break;
                            }
                            i2++;
                        }
                    }
                    iA00 = 4HW.A00(i3);
                    if (iA00 < 0) {
                        iA00 = 0;
                    }
                }
                mpg = (MPG) QJb.A13(list, iA00);
                if (mpg != null || (list2 = mpg.A02) == null) {
                    list2 = QJa.A00;
                }
                if (mpn != null || neu == null || listA13.isEmpty()) {
                    return AbstractC1600L6t.A0P();
                }
                boolean z3 = mpn.A04;
                Integer num = mpn.A00;
                InterfaceC6750NTu interfaceC6750NTu = (InterfaceC6750NTu) this.A02.invoke(mpg != null ? mpg.A00 : null);
                1PS r0 = r73.A0D;
                int iAYS = AbstractC1602L6v.A0x(r0).AYS(MGY.A1S, MEJ.Default.A00());
                boolean z4 = mlf.A03.A19;
                MN1 mn1 = (MN1) QJb.A0x(listA13);
                MN1 mn2 = (MN1) QJb.A13(listA13, iA00);
                if (mn2 == null) {
                    mn2 = mn1;
                }
                Iterator it3 = 3Bc.A0J(list2).iterator();
                int i4 = 0;
                int i5 = -1;
                while (it3.hasNext()) {
                    int iA06 = 18k.A06(it3);
                    if (i4 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    InterfaceC6732NTa interfaceC6732NTa = ((C5307Mm5) list2.get(iA06)).A00;
                    if ((interfaceC6732NTa instanceof N5Z) || ((interfaceC6732NTa instanceof N6C) && MYJ.A00(iA06, list2))) {
                        i5 = i4;
                    }
                    i4++;
                }
                20X r20 = 1Rt.A02;
                Float fA0d = 7Bs.A0d();
                1Rt r62 = 20Y.A0G(Fv6.A0S(2QL.A0Q(r20, (1S9) null, fA0d, (Float) null, (Float) null), 2J6.A0H()), iAYS);
                ArrayList arrayListA0z = 001.A0z();
                if (!z4) {
                    strA0I = mpn.A01;
                    if (strA0I == null || strA0I.length() == 0 || !AbstractC5346Mmq.A0P(r73, MGU.A0A)) {
                        strA0I = null;
                    }
                } else if ((listA15 instanceof Collection) && listA15.isEmpty()) {
                    strA0I = (String) QJb.A13(listA16, iA00);
                    if (strA0I != null) {
                        strA0I = null;
                    } else {
                        strA0I = null;
                    }
                } else {
                    Iterator it4 = listA15.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            String strA0n2 = 001.A0n(it4);
                            if (strA0n2 != null && strA0n2.equalsIgnoreCase("steps")) {
                                strA0I = 2ZT.A0I(r73, 2132029702);
                            }
                        } else {
                            strA0I = (String) QJb.A13(listA16, iA00);
                            if (strA0I != null || strA0I.length() <= 0) {
                                strA0I = null;
                            }
                        }
                    }
                }
                if (list.size() > 1 && (!(listA16 instanceof Collection) || !listA16.isEmpty())) {
                    Iterator it5 = listA16.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z = false;
                            break;
                        }
                        if (3C9.A0M(001.A0n(it5), strA0I, true)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                if (strA0I != null && !z) {
                    arrayListA0z.add(new C3489Ltt(null, null, AbstractC1603L6w.A0G(r20), 1QN.A01, null, 1RT.A03, z4 ? MGY.A2d : MGY.A2p, MGV.A0E, GqK.A00, strA0I, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                }
                if (list.size() > 1) {
                    C6615NOm c6615NOmA04 = C6615NOm.A04(r26, list, 47);
                    FbUserSession fbUserSession = mlf.A00;
                    csz.A0q(fbUserSession, 0);
                    csz.A0q(listA16, 2);
                    if (QJb.A0p(1Cs.A03(410)) == null || listA16.isEmpty()) {
                        MGY mgy = MGY.A2d;
                        MGY mgy2 = MGY.A2p;
                        MGY mgy3 = MGY.A1N;
                        MGY mgy4 = MGY.A02;
                        MGW mgw = MGW.A27;
                        MGW mgw2 = MGW.A28;
                        iS3 is3 = new iS3();
                        is3.A01 = mgy;
                        is3.A03 = mgy2;
                        is3.A02 = mgy3;
                        is3.A00 = mgy4;
                        is3.A05 = mgw;
                        is3.A04 = mgw2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        L7H l7hA02 = L7H.A02(c6615NOmA04, 87);
                        csz.A0q(mn1, 1);
                        c2979Llf = new C2979Llf();
                        c2979Llf.A02 = is3;
                        c2979Llf.A00 = mn1;
                        c2979Llf.A03 = listA13;
                        c2979Llf.A04 = l7hA02;
                        c2979Llf.A01 = mn2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        9G6 r5 = new 9G6();
                        Iterator it6 = listA16.iterator();
                        while (it6.hasNext()) {
                            r5.A03(001.A0n(it6));
                        }
                        c2979Llf = new AU7(fbUserSession, (1Rt) null, 2As.A04, (7HL) null, 18m.A0H(), ARd.A03, new C5796Mvg(c6615NOmA04, 3), r5.A00(), iA00, true, false, false, false, false, false, false);
                    }
                    arrayListA0z.add(c2979Llf);
                } else if (!z4) {
                    MPG mpg2 = (MPG) QJb.A0y(list);
                    if (mpg2 == null || (str = mpg2.A01) == null) {
                        str = "";
                    }
                    if (str.length() > 0) {
                        arrayListA0z.add(new C3489Ltt(null, null, AbstractC1603L6w.A0G(r20), 1QN.A01, null, 1RT.A03, MGY.A2d, MGV.A0E, GqK.A00, str, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                    }
                }
                1Rt r32 = 2QL.A0Q(r20, (1S9) null, fA0d, (Float) null, (Float) null);
                long jA07 = ANS.A07();
                04s r2 = r0.A03.A01;
                XTE xte = r2.A06;
                boolean z5 = r2.A0O;
                boolean z6 = r2.A0g;
                Integer num2 = 0Rv.A00;
                8ek r3 = Fv3.A0b(r0);
                boolean z7 = false;
                int i6 = 0;
                while (i6 < list2.size()) {
                    C5307Mm5 c5307Mm5 = (C5307Mm5) list2.get(i6);
                    C4777MbU c4777MbUFZB = interfaceC6750NTu.FZB(r3.A00.A0B, list2, this.A03, this.A04, i6, z3);
                    int i7 = i6 + c4777MbUFZB.A00;
                    boolean z8 = c4777MbUFZB.A02;
                    boolean z9 = z7;
                    if (z8) {
                        z9 = true;
                    }
                    1L5 r6 = 1Zw.A0H(i7, list2.size());
                    if ((r6 instanceof Collection) && 18k.A1X(r6)) {
                        z2 = false;
                    } else {
                        Iterator it7 = r6.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                int iA07 = 18k.A06(it7);
                                InterfaceC6732NTa interfaceC6732NTa2 = ((C5307Mm5) list2.get(iA07)).A00;
                                if ((interfaceC6732NTa2 instanceof N5Z) || ((interfaceC6732NTa2 instanceof N6C) && MYJ.A00(iA07, list2))) {
                                    z2 = true;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    }
                    String strA0E = 0SF.A0E(i6, "section_", "_", MT7.A00(num));
                    1Jx r8 = c4777MbUFZB.A01;
                    if (r8 != null) {
                        long jC0z = interfaceC6750NTu.C0z(c5307Mm5);
                        1Rt r34 = Fv6.A0O(r20, interfaceC6750NTu.C0p());
                        ArrayList arrayListA0z2 = 001.A0z();
                        list2.size();
                        boolean zA0q = 002.A0q(i6, i5);
                        boolean z10 = !z8;
                        InterfaceC6732NTa interfaceC6732NTa3 = c5307Mm5.A00;
                        1Jx r4 = interfaceC6750NTu.Din(r3, interfaceC6732NTa3 instanceof N6C ? ((N6C) interfaceC6732NTa3).A00 : null, jC0z, z3, zA0q, z10, z2, z7);
                        if (r4 != null) {
                            arrayListA0z2.add(r4);
                        }
                        arrayListA0z2.add(new 2IP(ANS.A0P(2QL.A0Q(r20, (1S9) null, fA0d, (Float) null, (Float) null), jC0z), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(r8), false));
                        r1 = new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                    } else {
                        r1 = null;
                    }
                    8ek.A02(r1, r3, strA0E);
                    z7 = z9;
                    i6 = i7;
                }
                arrayListA0z.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r32, (2rI) null, (5pK) null, 9Pv.A0A(r0, xte, AbstractC1601L6u.A03(r0, 1, jA07), z5, z6), r3.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, 2, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, true, true, true, true, false));
                return new 2IP(r62, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            }
            neu = null;
            list = QJa.A00;
            r73.A09(-40481202, 0);
            listA15 = Fv6.A15(r73, C1618L7l.A04(list, 122), new Object[]{list});
            r73.A09(-40481201, 0);
            List listA14 = Fv7.A13(r73, C1618L7l.A04(list, 120), new Object[]{list});
            it = list.iterator();
            i = 0;
            while (true) {
                if (it.hasNext()) {
                    i = -1;
                    break;
                }
                str2 = ((MPG) it.next()).A00;
                if (str2 == null) {
                }
                i++;
            }
            r73.A09(-40481200, 0);
            int iA04 = Fv8.A03(r73, L7X.A00(list, i, 36), new Object[]{list});
            r73.A09(-40481199, 0);
            List listA17 = Fv6.A15(r73, new NMM(r73, i, listA14, iA04, 7), new Object[]{listA14, Integer.valueOf(i), Integer.valueOf(iA04)});
            strA0x = Fv3.A0x(r26);
            csz.A0q(listA15, 0);
            if (listA15.isEmpty()) {
                int i8 = -1;
                if (strA0x != null) {
                    it2 = listA15.iterator();
                    i2 = 0;
                    while (it2.hasNext()) {
                        strA0n = 001.A0n(it2);
                        if (strA0n == null) {
                        }
                        i2++;
                    }
                }
                iA00 = 4HW.A00(i8);
                if (iA00 < 0) {
                    iA00 = 0;
                }
            } else {
                iA00 = 0;
            }
            mpg = (MPG) QJb.A13(list, iA00);
            if (mpg != null) {
                list2 = QJa.A00;
            } else {
                list2 = QJa.A00;
            }
            if (mpn != null) {
            }
            return AbstractC1600L6t.A0P();
        } catch (Throwable th) {
            r73.A07();
            throw th;
        }
    }
}
