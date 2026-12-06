package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.MfB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5002MfB {
    public static final 19A A01 = Dhg.A0x("\\s+");
    public static final 19A A00 = Dhg.A0x("[^\\p{L}\\p{Nd}]");

    public static final String A00(String str) {
        String strA0i;
        csz.A0q(str, 0);
        List listA06 = A01.A06(4HW.A12(str), 0);
        ArrayList arrayListA02 = 39B.A02(listA06);
        Iterator it = listA06.iterator();
        while (it.hasNext()) {
            arrayListA02.add(A00.A03(001.A0n(it), ""));
        }
        ArrayList arrayListA0z = 001.A0z();
        Iterator it2 = arrayListA02.iterator();
        while (it2.hasNext()) {
            7Bu.A1A(arrayListA0z, it2);
        }
        if (arrayListA0z.size() >= 2) {
            strA0i = QJb.A15("", "", "", QJb.A1S(arrayListA0z, 3), new Di0(94));
        } else {
            String str2 = (String) QJb.A0y(arrayListA0z);
            if (str2 == null) {
                str2 = "";
            }
            strA0i = Dhg.A0i(str2.substring(0, str2.offsetByCodePoints(0, Math.min(3, str2.codePointCount(0, str2.length())))));
        }
        return A00.A03(strA0i, "");
    }
}
