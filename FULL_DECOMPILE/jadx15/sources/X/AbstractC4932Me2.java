package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: X.Me2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4932Me2 {
    public static final int A00(String str, List list) {
        csz.A0n(list);
        if (str != null) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (str.equals(((C2451LcI) it.next()).A02)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    public static final void A01(String str, List list, ConcurrentMap concurrentMap, boolean z) {
        float f;
        csz.A0n(concurrentMap);
        csz.A0o(list);
        if (str != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                } else if (str.equals(((C2451LcI) it.next()).A02)) {
                    concurrentMap.putIfAbsent(str, Fv6.A0H(1.0f));
                    break;
                }
            }
        } else {
            str = null;
            break;
        }
        Iterator itA17 = 001.A17(concurrentMap);
        while (itA17.hasNext()) {
            java.util.Map.Entry entryA1A = 001.A1A(itA17);
            Object key = entryA1A.getKey();
            1PX r1 = (1PX) entryA1A.getValue();
            if (csz.areEqual(key, str)) {
                f = 1.0f;
            } else {
                f = 0.85f;
                if (z) {
                    f = 1.0f;
                }
            }
            Fv4.A1G(r1, f);
        }
    }
}
