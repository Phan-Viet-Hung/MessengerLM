package X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KNr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0012KNr implements Q6w {
    public Function0 A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public ImmutableList EJU(ImmutableList immutableList) throws 0S4 {
        OQK oqk;
        Oqo oqo;
        String str;
        csz.A0n(immutableList);
        Iterator it = immutableList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (((PEs) it.next()).A00 == NgB.A0d) {
                if (i2 < 0) {
                    break;
                }
                PEs pEs = (PEs) 18l.A0e(immutableList, i2);
                Iterator it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    if (((PEs) it2.next()).A00 == NgB.A0X) {
                        if (i < 0) {
                            break;
                        }
                        PEs pEs2 = (PEs) 18l.A0e(immutableList, i);
                        if (001.A00(this.A00.invoke()) != 2) {
                            break;
                        }
                        ImmutableList<Ndq> immutableList2 = pEs2.A01;
                        ArrayList arrayListA0z = 001.A0z();
                        for (Ndq ndq : immutableList2) {
                            csz.A0p(ndq);
                            OQK oqkA02 = ndq.A02();
                            if ((oqkA02 instanceof OQK) && (oqk = oqkA02) != null && (oqo = oqk.A00) != null && (str = oqo.A02) != null) {
                                arrayListA0z.add(str);
                            }
                        }
                        Set setA1Z = QJb.A1Z(arrayListA0z);
                        if (!setA1Z.isEmpty()) {
                            ImmutableList immutableList3 = pEs.A01;
                            ArrayList arrayListA0z2 = 001.A0z();
                            Iterator it3 = immutableList3.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                Object next = it3.next();
                                Ndq ndq2 = (Ndq) next;
                                csz.A0p(ndq2);
                                Nds ndsA02 = ndq2.A02();
                                if (!QJb.A1f(setA1Z, ndsA02 != null ? ndsA02.A03() : null)) {
                                    arrayListA0z2.add(next);
                                }
                            }
                            if (arrayListA0z2.equals(immutableList3)) {
                                break;
                            }
                            ArrayList arrayListA0z3 = 001.A0z();
                            Iterator it4 = arrayListA0z2.iterator();
                            while (it4.hasNext()) {
                                HqE.A1J(arrayListA0z3, it4);
                            }
                            Set setA1Z2 = QJb.A1Z(arrayListA0z3);
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf(arrayListA0z2);
                            ImmutableMap immutableMap = pEs.A02;
                            LinkedHashMap linkedHashMapA13 = 18k.A13();
                            Iterator it5 = immutableMap.entrySet().iterator();
                            while (it5.hasNext()) {
                                java.util.Map.Entry entryA1A = 001.A1A(it5);
                                4HX.A1U(entryA1A.getKey(), linkedHashMapA13, entryA1A, setA1Z2);
                            }
                            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(linkedHashMapA13);
                            NgB ngB = pEs.A00;
                            String str2 = pEs.A05;
                            boolean z = pEs.A06;
                            Integer num = pEs.A03;
                            Integer num2 = pEs.A04;
                            csz.A0o(immutableListCopyOf);
                            csz.A0i(immutableMapCopyOf);
                            PEs pEs3 = new PEs(ngB, immutableListCopyOf, immutableMapCopyOf, num, num2, str2, z);
                            ArrayList arrayListA02 = 39B.A02(immutableList);
                            int i3 = 0;
                            for (Object obj : immutableList) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    3Bc.A0L();
                                    throw 0S4.createAndThrow();
                                }
                                if (i3 == i2) {
                                    obj = pEs3;
                                } else {
                                    csz.A0p(obj);
                                }
                                arrayListA02.add(obj);
                                i3 = i4;
                            }
                            return ImmutableList.copyOf(arrayListA02);
                        }
                        break;
                    }
                    i++;
                }
                break;
            }
            i2++;
        }
        return immutableList;
    }
}
