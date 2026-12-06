package X;

import java.util.Iterator;

/* JADX INFO: renamed from: X.MgJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5063MgJ {
    public static final C5063MgJ A00 = new C5063MgJ();

    public final int A00(69K r6, int i) {
        Object next;
        Number number = r6.A00;
        if (number == null) {
            Iterator it = 1Zw.A0H(0, i).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (r6.A04.containsKey(Integer.valueOf(001.A00(next))));
            number = (Number) next;
            if (number == null) {
                return 0;
            }
        }
        return number.intValue();
    }
}
