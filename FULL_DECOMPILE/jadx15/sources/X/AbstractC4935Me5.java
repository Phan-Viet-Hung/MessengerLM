package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: X.Me5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4935Me5 {
    public static final String A00(C4853Mck c4853Mck) {
        String str;
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        Iterator it = c4853Mck.A01.iterator();
        while (it.hasNext()) {
            AbstractC1605L6y.A0D(linkedHashMapA13, it);
        }
        StringBuilder sbA0q = 001.A0q();
        int i = 0;
        while (true) {
            str = c4853Mck.A00;
            if (i >= str.length()) {
                break;
            }
            Iterator it2 = linkedHashMapA13.keySet().iterator();
            String str2 = "";
            int length = -1;
            int i2 = -1;
            while (it2.hasNext()) {
                String str3 = (String) 18l.A0d(it2);
                String strA0o = 0SF.A0o("{{", str3, "}}");
                int iA0V = QJX.A0V(str, strA0o, i, false);
                if (iA0V >= 0 && (i2 < 0 || iA0V < i2)) {
                    String strA0o2 = 0SF.A0o("{{/", str3, "}}");
                    int iA0V2 = QJX.A0V(str, strA0o2, strA0o.length() + iA0V, false);
                    if (iA0V2 >= 0) {
                        length = iA0V2 + strA0o2.length();
                        i2 = iA0V;
                        str2 = str3;
                    }
                }
            }
            if (i2 < 0) {
                break;
            }
            sbA0q.append(18k.A0w(C5285MlC.A00(str.substring(i, i2))));
            sbA0q.append((String) 39C.A01(str2, linkedHashMapA13));
            i = length;
        }
        return 4HW.A12(001.A0j(18k.A0w(C5285MlC.A00(str.substring(i))), sbA0q));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    public static final boolean A01(MPU mpu) {
        List list;
        int size;
        List list2;
        int iA00;
        if (!QJX.A19(mpu.A01.A00) && 2 <= (size = (list = mpu.A04).size()) && size < 5) {
            if ((list instanceof Collection) && list.isEmpty()) {
                list2 = mpu.A02;
                if (list2.size() == 1) {
                    int size2 = list.size();
                    iA00 = 001.A00(QJb.A11(list2));
                    if (iA00 < 0) {
                    }
                }
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (QJX.A19(((C4853Mck) it.next()).A00)) {
                    }
                }
                list2 = mpu.A02;
                if (list2.size() == 1) {
                    int size3 = list.size();
                    iA00 = 001.A00(QJb.A11(list2));
                    if (iA00 < 0 && iA00 < size3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
