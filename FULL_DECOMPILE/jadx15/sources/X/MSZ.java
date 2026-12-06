package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSZ {
    /* JADX WARN: Code duplicated, block: B:14:0x002b A[RETURN] */
    public static final boolean A00(C6403NEb c6403NEb, N5W n5w, String str) {
        List list;
        int iA00;
        csz.A0q(n5w, 0);
        if (!c6403NEb.A1R && str.length() <= 131072) {
            List<MPU> list2 = n5w.A02;
            if (!list2.isEmpty()) {
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (MPU mpu : list2) {
                        if (!QJX.A19(mpu.A01.A00)) {
                            List list3 = mpu.A04;
                            if (list3.size() == 4) {
                                if ((list3 instanceof Collection) && list3.isEmpty()) {
                                    list = mpu.A02;
                                    if (list.size() == 1) {
                                    }
                                } else {
                                    Iterator it = list3.iterator();
                                    while (it.hasNext()) {
                                        if (QJX.A19(((C4853Mck) it.next()).A00)) {
                                        }
                                    }
                                    list = mpu.A02;
                                    if (list.size() == 1 || (iA00 = 001.A00(QJb.A11(list))) < 0 || iA00 >= 4) {
                                    }
                                }
                            }
                        }
                    }
                    if (eCT.A00(c6403NEb.A0V) != null) {
                        return true;
                    }
                } else if (eCT.A00(c6403NEb.A0V) != null) {
                    return true;
                }
            }
        }
        return false;
    }
}
