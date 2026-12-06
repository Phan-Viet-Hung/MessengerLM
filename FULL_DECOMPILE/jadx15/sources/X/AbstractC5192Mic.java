package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.Mic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5192Mic {
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    public static final int A00(69K r7, List list) {
        Integer numValueOf;
        int iIntValue;
        ?? A1Y = ANS.A1Y(r7, list);
        int i = 0;
        if (list.isEmpty()) {
            return A1Y == true ? 1 : 0;
        }
        Integer num = r7.A00;
        int i2 = -1;
        if (num != null) {
            int iIntValue2 = num.intValue();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (18m.A03(it) >= iIntValue2) {
                    i2 = i;
                    break;
                }
                i++;
            }
            numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() < 0) {
                return 18k.A0C(list);
            }
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Number number = (Number) 001.A0W(r7.A04, 18m.A03(it2));
                if (number == null || A1Y > (iIntValue = number.intValue()) || iIntValue > 3) {
                    i2 = i;
                    break;
                }
                i++;
            }
            numValueOf = Integer.valueOf(i2);
            if (numValueOf.intValue() < 0) {
                return A1Y == true ? 1 : 0;
            }
        }
        return numValueOf.intValue();
    }

    public static final Integer A01(MPU mpu, Integer num) {
        int iIntValue;
        csz.A0n(mpu);
        if (num == null || (iIntValue = num.intValue()) < 0 || iIntValue >= mpu.A04.size()) {
            return null;
        }
        return num;
    }

    public static final List A02(N5W n5w) {
        csz.A0n(n5w);
        List list = n5w.A02;
        1L5 r0 = 3Bc.A0J(list);
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : r0) {
            MPU mpu = (MPU) list.get(001.A00(obj));
            if (!QJX.A19(mpu.A01.A00)) {
                List list2 = mpu.A04;
                if (list2.size() == 4) {
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (QJX.A19(((C4853Mck) it.next()).A00)) {
                                }
                            }
                        }
                    }
                    List list3 = mpu.A02;
                    if (list3.size() == 1) {
                        int size = list2.size();
                        int iA00 = 001.A00(QJb.A11(list3));
                        if (iA00 >= 0 && iA00 < size) {
                            arrayListA0z.add(obj);
                        }
                    }
                }
            }
        }
        return arrayListA0z;
    }
}
