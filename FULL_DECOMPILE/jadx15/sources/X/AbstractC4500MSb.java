package X;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: X.MSb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4500MSb {
    public static final int A00(69K r4) {
        Integer num = r4.A00;
        if (num != null) {
            return num.intValue();
        }
        java.util.Map map = r4.A04;
        Iterator it = new 1L5(0, map.size()).iterator();
        while (it.hasNext()) {
            int iA06 = 18k.A06(it);
            if (!map.containsKey(Integer.valueOf(iA06))) {
                return iA06;
            }
        }
        throw new NoSuchElementException(css.A00(0));
    }
}
