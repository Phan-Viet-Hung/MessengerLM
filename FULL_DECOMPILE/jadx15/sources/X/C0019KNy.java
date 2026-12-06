package X;

import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KNy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0019KNy implements Q6w {
    public Function0 A00;
    public Function0 A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;

    public static final Oqo A00(Ndq ndq) {
        OQK oqkA00 = Ndt.A00(ndq);
        if (oqkA00 instanceof OQK) {
            Oqo oqo = oqkA00.A00;
            if (oqo.A01()) {
                return oqo;
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:147:0x0270  */
    /* JADX WARN: Code duplicated, block: B:150:0x027e A[LOOP:12: B:148:0x0278->B:150:0x027e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x029e  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:161:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:298:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x02de A[SYNTHETIC] */
    public ImmutableList EJU(ImmutableList immutableList) throws 0S4, 0Up {
        LinkedHashMap linkedHashMapA0N;
        ArrayList arrayListA0z;
        String str;
        LinkedHashMap linkedHashMapA13;
        Iterator it;
        Iterator itA15;
        Object key;
        Iterator it2;
        Object next;
        long jA02;
        Object next2;
        long jA03;
        String strA03;
        String strA0v;
        Integer num;
        PEs pEs;
        String strA04;
        String str2;
        csz.A0q(immutableList, 0);
        Iterator it3 = immutableList.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = -1;
            if (!it3.hasNext()) {
                break;
            }
            if (((PEs) it3.next()).A00 == NgB.A0X) {
                if (i2 < 0) {
                    break;
                }
                PEs pEs2 = (PEs) 18l.A0e(immutableList, i2);
                ImmutableList<Ndq> immutableList2 = pEs2.A01;
                if (!(immutableList2 instanceof Collection) || !immutableList2.isEmpty()) {
                    for (Ndq ndq : immutableList2) {
                        csz.A0p(ndq);
                        if (A00(ndq) != null) {
                            Iterator it4 = immutableList.iterator();
                            int i4 = 0;
                            while (it4.hasNext()) {
                                if (((PEs) it4.next()).A00 == NgB.A0d) {
                                    i3 = i4;
                                    break;
                                }
                                i4++;
                            }
                            int iA00 = 001.A00(this.A00.invoke());
                            PEs pEs3 = (PEs) QJb.A13(immutableList, i3);
                            if (pEs3 == null || iA00 == 2) {
                                linkedHashMapA0N = 4NS.A0N();
                            } else {
                                ImmutableList<Ndq> immutableList3 = pEs3.A01;
                                ArrayList arrayListA0z2 = 001.A0z();
                                for (Ndq ndq2 : immutableList3) {
                                    csz.A0p(ndq2);
                                    String strA05 = Ndt.A00(ndq2).A03();
                                    if (strA05 != null) {
                                        arrayListA0z2.add(strA05);
                                    }
                                }
                                Set setA1Z = QJb.A1Z(arrayListA0z2);
                                if (setA1Z.isEmpty()) {
                                    linkedHashMapA0N = 4NS.A0N();
                                } else {
                                    ArrayList arrayListA0z3 = 001.A0z();
                                    for (Ndq ndq3 : immutableList2) {
                                        csz.A0p(ndq3);
                                        Oqo oqoA00 = A00(ndq3);
                                        if (oqoA00 != null && (str2 = oqoA00.A02) != null && setA1Z.contains(str2)) {
                                            18l.A1P(str2, oqoA00, arrayListA0z3);
                                        }
                                    }
                                    if (arrayListA0z3.isEmpty() || !18m.A1b(this.A01)) {
                                        linkedHashMapA0N = 4NS.A0N();
                                    } else if (iA00 != 0) {
                                        int iA01 = 001.A00(this.A04.invoke());
                                        boolean z = pEs3.A06;
                                        ImmutableList immutableListSubList = immutableList3;
                                        if (z) {
                                            LinkedHashSet linkedHashSetA18 = 4HW.A18();
                                            immutableListSubList = 001.A0z();
                                            for (Object obj : immutableList3) {
                                                Ndq ndq4 = (Ndq) obj;
                                                csz.A0q(ndq4, 0);
                                                Nds ndsA02 = ndq4.A02();
                                                if (ndsA02 == null || (strA04 = ndsA02.A03()) == null || linkedHashSetA18.add(strA04)) {
                                                    immutableListSubList.add(obj);
                                                }
                                            }
                                            LinkedHashSet linkedHashSetA19 = 4HW.A18();
                                            Iterator it5 = immutableList.iterator();
                                            while (it5.hasNext() && (pEs = (PEs) it5.next()) != pEs3) {
                                                if (pEs.A06) {
                                                    Iterator it6 = pEs.A01.iterator();
                                                    while (it6.hasNext()) {
                                                        HqE.A1J(linkedHashSetA19, it6);
                                                    }
                                                }
                                            }
                                            if (!linkedHashSetA19.isEmpty()) {
                                                ImmutableList immutableListA0z = 001.A0z();
                                                for (Object obj2 : immutableListSubList) {
                                                    Ndq ndq5 = (Ndq) obj2;
                                                    csz.A0q(ndq5, 0);
                                                    Nds ndsA03 = ndq5.A02();
                                                    if (!QJb.A1f(linkedHashSetA19, ndsA03 != null ? ndsA03.A03() : null)) {
                                                        immutableListA0z.add(obj2);
                                                    }
                                                }
                                                immutableListSubList = immutableListA0z;
                                            }
                                        }
                                        int size = immutableList3.size();
                                        if (z && (num = pEs3.A03) != null) {
                                            size = Math.min(size, num.intValue());
                                        }
                                        if (iA01 >= 0) {
                                            size = Math.min(size, iA01);
                                        }
                                        if (immutableListSubList.size() > size) {
                                            immutableListSubList = immutableListSubList.subList(0, size);
                                        }
                                        ArrayList<Ndq> arrayListA0z4 = 001.A0z();
                                        for (Object obj3 : immutableListSubList) {
                                            Ndq ndq6 = (Ndq) obj3;
                                            csz.A0q(ndq6, 0);
                                            OQM oqmA00 = Ndt.A00(ndq6);
                                            if (oqmA00 instanceof Ndx) {
                                                strA0v = HqA.A0v(((Ndx) oqmA00).A00);
                                            } else {
                                                if (!(oqmA00 instanceof Ngc)) {
                                                    if (oqmA00 instanceof OQM) {
                                                        strA0v = ((PlatformSearchData) oqmA00.A00).A01.A00();
                                                    } else if (!(oqmA00 instanceof OQJ) && !(oqmA00 instanceof OQI) && !(oqmA00 instanceof OQG)) {
                                                        if (!(oqmA00 instanceof OQL)) {
                                                            if (!(oqmA00 instanceof OQK) && !(oqmA00 instanceof OQH)) {
                                                                throw 18k.A1A();
                                                            }
                                                        }
                                                    }
                                                }
                                                arrayListA0z4.add(obj3);
                                            }
                                            if (strA0v != null && !QJX.A19(strA0v)) {
                                                arrayListA0z4.add(obj3);
                                            }
                                        }
                                        ArrayList arrayListA0z5 = 001.A0z();
                                        for (Ndq ndq7 : arrayListA0z4) {
                                            csz.A0q(ndq7, 0);
                                            Nds ndsA04 = ndq7.A02();
                                            if (ndsA04 != null && (strA03 = ndsA04.A03()) != null) {
                                                arrayListA0z5.add(strA03);
                                            }
                                        }
                                        Set setA1Z2 = QJb.A1Z(arrayListA0z5);
                                        if (setA1Z2.isEmpty()) {
                                            linkedHashMapA0N = 4NS.A0N();
                                        } else {
                                            ArrayList arrayListA0z6 = 001.A0z();
                                            for (Object obj4 : arrayListA0z3) {
                                                if (setA1Z2.contains(((02y) obj4).first)) {
                                                    arrayListA0z6.add(obj4);
                                                }
                                            }
                                            arrayListA0z3 = arrayListA0z6;
                                            if (arrayListA0z3.isEmpty()) {
                                                linkedHashMapA0N = 4NS.A0N();
                                            } else {
                                                linkedHashMapA13 = 18k.A13();
                                                it = arrayListA0z3.iterator();
                                                while (it.hasNext()) {
                                                    02y r5 = 18k.A1B(it);
                                                    ((List) 7Bt.A0q(r5.first, linkedHashMapA13)).add(r5.second);
                                                }
                                                linkedHashMapA0N = 7Bt.A13(linkedHashMapA13);
                                                itA15 = 001.A15(linkedHashMapA13);
                                                while (itA15.hasNext()) {
                                                    java.util.Map.Entry entryA1A = 001.A1A(itA15);
                                                    key = entryA1A.getKey();
                                                    it2 = ((List) entryA1A.getValue()).iterator();
                                                    if (it2.hasNext()) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    next = it2.next();
                                                    if (it2.hasNext()) {
                                                        jA02 = HqE.A02((Oqo) next);
                                                        do {
                                                            next2 = it2.next();
                                                            jA03 = HqE.A02((Oqo) next2);
                                                            if (jA02 < jA03) {
                                                                next = next2;
                                                                jA02 = jA03;
                                                            }
                                                        } while (it2.hasNext());
                                                    }
                                                    linkedHashMapA0N.put(key, next);
                                                }
                                            }
                                        }
                                    } else if (arrayListA0z3.isEmpty()) {
                                        linkedHashMapA13 = 18k.A13();
                                        it = arrayListA0z3.iterator();
                                        while (it.hasNext()) {
                                            02y r6 = 18k.A1B(it);
                                            ((List) 7Bt.A0q(r6.first, linkedHashMapA13)).add(r6.second);
                                        }
                                        linkedHashMapA0N = 7Bt.A13(linkedHashMapA13);
                                        itA15 = 001.A15(linkedHashMapA13);
                                        while (itA15.hasNext()) {
                                            java.util.Map.Entry entryA1A2 = 001.A1A(itA15);
                                            key = entryA1A2.getKey();
                                            it2 = ((List) entryA1A2.getValue()).iterator();
                                            if (it2.hasNext()) {
                                                throw new NoSuchElementException();
                                            }
                                            next = it2.next();
                                            if (it2.hasNext()) {
                                                jA02 = HqE.A02((Oqo) next);
                                                do {
                                                    next2 = it2.next();
                                                    jA03 = HqE.A02((Oqo) next2);
                                                    if (jA02 < jA03) {
                                                        next = next2;
                                                        jA02 = jA03;
                                                    }
                                                } while (it2.hasNext());
                                            }
                                            linkedHashMapA0N.put(key, next);
                                        }
                                    } else {
                                        linkedHashMapA0N = 4NS.A0N();
                                    }
                                }
                            }
                            if (!18m.A1b(this.A02)) {
                                if (linkedHashMapA0N.isEmpty()) {
                                    break;
                                }
                                if (iA00 == 1 || 18m.A1b(this.A03)) {
                                    arrayListA0z = 001.A0z();
                                    for (Object obj5 : immutableList2) {
                                        Ndq ndq8 = (Ndq) obj5;
                                        csz.A0p(ndq8);
                                        Oqo oqoA01 = A00(ndq8);
                                        if (oqoA01 == null || (str = oqoA01.A02) == null || !linkedHashMapA0N.keySet().contains(str)) {
                                            arrayListA0z.add(obj5);
                                        }
                                    }
                                } else {
                                    arrayListA0z = 001.A0z();
                                    for (Object obj6 : immutableList2) {
                                        Ndq ndq9 = (Ndq) obj6;
                                        csz.A0p(ndq9);
                                        if (A00(ndq9) == null) {
                                            arrayListA0z.add(obj6);
                                        }
                                    }
                                }
                            } else {
                                arrayListA0z = 001.A0z();
                                for (Object obj7 : immutableList2) {
                                    Ndq ndq10 = (Ndq) obj7;
                                    csz.A0p(ndq10);
                                    if (A00(ndq10) == null) {
                                        arrayListA0z.add(obj7);
                                    }
                                }
                            }
                            PEs pEsA0T = arrayListA0z.isEmpty() ? null : HqE.A0T(pEs2, ImmutableList.copyOf(arrayListA0z));
                            ArrayList arrayListA0z7 = 001.A0z();
                            for (Object obj8 : immutableList) {
                                int i5 = i + 1;
                                if (i < 0) {
                                    3Bc.A0L();
                                    throw 0S4.createAndThrow();
                                }
                                PEs pEs4 = (PEs) obj8;
                                if (i == i2) {
                                    pEs4 = pEsA0T;
                                } else {
                                    if (i == i3 && !linkedHashMapA0N.isEmpty()) {
                                        csz.A0p(pEs4);
                                        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(linkedHashMapA0N);
                                        NgB ngB = pEs4.A00;
                                        ImmutableList immutableList4 = pEs4.A01;
                                        String str3 = pEs4.A05;
                                        boolean z2 = pEs4.A06;
                                        Integer num2 = pEs4.A03;
                                        Integer num3 = pEs4.A04;
                                        csz.A0o(immutableList4);
                                        csz.A0i(immutableMapCopyOf);
                                        pEs4 = new PEs(ngB, immutableList4, immutableMapCopyOf, num2, num3, str3, z2);
                                    }
                                    arrayListA0z7.add(pEs4);
                                    i = i5;
                                }
                                if (pEs4 != null) {
                                    arrayListA0z7.add(pEs4);
                                }
                                i = i5;
                            }
                            return ImmutableList.copyOf(arrayListA0z7);
                        }
                    }
                    break;
                }
                break;
            }
            i2++;
        }
        return immutableList;
    }
}
