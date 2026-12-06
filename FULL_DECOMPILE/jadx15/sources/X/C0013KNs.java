package X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.KNs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0013KNs implements Q6w {
    public Function0 A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public ImmutableList EJU(ImmutableList immutableList) throws 0S4 {
        Integer num;
        csz.A0q(immutableList, 0);
        Iterator it = immutableList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (((PEs) it.next()).A00 == NgB.A0d) {
                if (i2 < 0) {
                    break;
                }
                PEs pEs = (PEs) 18l.A0e(immutableList, i2);
                if (001.A00(this.A00.invoke()) != 2 || (num = pEs.A03) == null) {
                    break;
                    break;
                }
                int iIntValue = num.intValue();
                ImmutableList immutableList2 = pEs.A01;
                if (immutableList2.size() <= iIntValue) {
                    break;
                }
                ImmutableList immutableListSubList = immutableList2.subList(0, iIntValue);
                ArrayList arrayListA0w = ANS.A0w(immutableListSubList);
                Iterator it2 = immutableListSubList.iterator();
                while (it2.hasNext()) {
                    HqE.A1J(arrayListA0w, it2);
                }
                Set setA1Z = QJb.A1Z(arrayListA0w);
                ImmutableList immutableListCopyOf = ImmutableList.copyOf(immutableListSubList);
                ImmutableMap immutableMap = pEs.A02;
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                Iterator it3 = immutableMap.entrySet().iterator();
                while (it3.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(it3);
                    4HX.A1U(entryA1A.getKey(), linkedHashMapA13, entryA1A, setA1Z);
                }
                ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(linkedHashMapA13);
                NgB ngB = pEs.A00;
                String str = pEs.A05;
                boolean z = pEs.A06;
                Integer num2 = pEs.A04;
                csz.A0o(immutableListCopyOf);
                csz.A0i(immutableMapCopyOf);
                PEs pEs2 = new PEs(ngB, immutableListCopyOf, immutableMapCopyOf, num, num2, str, z);
                ArrayList arrayListA02 = 39B.A02(immutableList);
                for (Object obj : immutableList) {
                    int i3 = i + 1;
                    if (i < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    if (i == i2) {
                        obj = pEs2;
                    } else {
                        csz.A0p(obj);
                    }
                    arrayListA02.add(obj);
                    i = i3;
                }
                return ImmutableList.copyOf(arrayListA02);
            }
            i2++;
        }
        return immutableList;
    }
}
