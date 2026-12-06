package X;

import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MSF {
    public static final C2407LbU A00(C2447LcE c2447LcE, Integer num, String str) {
        csz.A0n(c2447LcE);
        csz.A0o(str);
        List list = c2447LcE.A01;
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (str.equals(((C2451LcI) it.next()).A02)) {
                if (i < 0) {
                    return null;
                }
                int iA0C = 18k.A0C(list) - i;
                int size = list.size();
                C2407LbU c2407LbU = new C2407LbU();
                c2407LbU.A01 = iA0C;
                c2407LbU.A00 = size;
                c2407LbU.A02 = num;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2407LbU;
            }
            i++;
        }
        return null;
    }
}
