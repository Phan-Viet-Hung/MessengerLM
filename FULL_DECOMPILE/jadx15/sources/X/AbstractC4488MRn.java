package X;

import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.MRn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4488MRn {
    public static final String A00(Resources resources, List list, int i) {
        int i2;
        Object[] objArrA1Z;
        csz.A0q(list, 1);
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA02.add(39F.A0B(it));
        }
        ArrayList arrayListA0z = 001.A0z();
        Iterator it2 = arrayListA02.iterator();
        while (it2.hasNext()) {
            7Bu.A1A(arrayListA0z, it2);
        }
        List listA1S = QJb.A1S(arrayListA0z, 3);
        if (listA1S.isEmpty() || i < listA1S.size()) {
            return null;
        }
        Uvi uviA03 = Uvi.A03();
        ArrayList arrayListA03 = 39B.A02(listA1S);
        Iterator it3 = listA1S.iterator();
        while (it3.hasNext()) {
            arrayListA03.add(uviA03.A05(001.A0n(it3)));
        }
        int size = i - arrayListA03.size();
        int size2 = arrayListA03.size();
        if (size2 != 1) {
            if (size2 != 2) {
                if (size == 0) {
                    return resources.getString(2132025167, arrayListA03.get(0), arrayListA03.get(1), arrayListA03.get(2));
                }
                i2 = 2131886243;
                objArrA1Z = new Object[]{arrayListA03.get(0), arrayListA03.get(1), arrayListA03.get(2), Integer.valueOf(size)};
            } else {
                if (size == 0) {
                    return 4HW.A0z(resources, arrayListA03.get(0), arrayListA03.get(1), 2132025168);
                }
                i2 = 2131886244;
                objArrA1Z = ANR.A1a(arrayListA03.get(0), arrayListA03.get(1), size);
            }
        } else {
            if (size == 0) {
                return 4HW.A0y(resources, arrayListA03.get(0), 2132025166);
            }
            i2 = 2131886242;
            objArrA1Z = 001.A1Z(arrayListA03.get(0), size);
        }
        return resources.getQuantityString(i2, size, objArrA1Z);
    }
}
