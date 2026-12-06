package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: X.KNz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0020KNz implements Q6w {
    public static final Q6w A00 = new C0020KNz();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public ImmutableList EJU(ImmutableList immutableList) throws 0S4 {
        String str;
        String str2;
        csz.A0n(immutableList);
        1L5 r0 = 3Bc.A0J(immutableList);
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : r0) {
            if (((PEs) immutableList.get(001.A00(obj))).A00 == NgB.A0X) {
                arrayListA0z.add(obj);
            }
        }
        if (arrayListA0z.size() <= 1) {
            return immutableList;
        }
        int iA00 = 001.A00(QJb.A0x(arrayListA0z));
        ArrayList<Ndq> arrayListA0z2 = 001.A0z();
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            QJc.A1p(((PEs) immutableList.get(18m.A03(it))).A01, arrayListA0z2);
        }
        HashMap mapA12 = 001.A12();
        for (Ndq ndq : arrayListA0z2) {
            csz.A0p(ndq);
            OQK oqkA00 = Ndt.A00(ndq);
            if (oqkA00 instanceof OQK) {
                Oqo oqo = oqkA00.A00;
                if (oqo.A01() && (str2 = oqo.A02) != null) {
                    Ndq ndq2 = (Ndq) mapA12.get(str2);
                    if (ndq2 != null) {
                        long jA02 = HqE.A02(oqo);
                        OQK oqkA01 = Ndt.A00(ndq2);
                        if (oqkA01 instanceof OQK) {
                            Oqo oqo2 = oqkA01.A00;
                            if (oqo2.A01()) {
                                if (jA02 >= HqE.A02(oqo2)) {
                                }
                            }
                        }
                        throw 001.A0P();
                    }
                    mapA12.put(str2, ndq);
                }
            }
        }
        ArrayList arrayListA0z3 = 001.A0z();
        for (Object obj2 : arrayListA0z2) {
            Ndq ndq3 = (Ndq) obj2;
            csz.A0p(ndq3);
            OQK oqkA02 = Ndt.A00(ndq3);
            if (oqkA02 instanceof OQK) {
                Oqo oqo3 = oqkA02.A00;
                if (!oqo3.A01() || (str = oqo3.A02) == null || mapA12.get(str) == ndq3) {
                }
            }
            arrayListA0z3.add(obj2);
        }
        PEs pEsA0T = HqE.A0T((PEs) 18l.A0e(immutableList, iA00), ImmutableList.copyOf(arrayListA0z3));
        ArrayList arrayListA0z4 = 001.A0z();
        int i = 0;
        for (Object obj3 : immutableList) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            if (i == iA00) {
                obj3 = pEsA0T;
            } else {
                if (arrayListA0z.contains(Integer.valueOf(i)) || obj3 == null) {
                }
                i = i2;
            }
            arrayListA0z4.add(obj3);
            i = i2;
        }
        return ImmutableList.copyOf(arrayListA0z4);
    }
}
