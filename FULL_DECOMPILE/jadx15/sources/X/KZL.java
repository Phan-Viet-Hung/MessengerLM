package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZL implements Runnable {
    public static final String __redex_internal_original_name = "MsysThreadsCacheV2$scheduleMaybeUpdateCache$1";
    public final /* synthetic */ 2ih A00;

    public KZL(2ih r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        2ih r2 = this.A00;
        ConcurrentHashMap concurrentHashMap = r2.A07;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        Set setKeySet = concurrentHashMap.keySet();
        csz.A0a(setKeySet);
        ArrayList arrayListA02 = 39B.A02(setKeySet);
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayListA02.add(4HW.A10(18k.A0T(it)));
        }
        Set setKeySet2 = concurrentHashMap.keySet();
        csz.A0a(setKeySet2);
        ArrayList arrayListA03 = 39B.A02(setKeySet2);
        Iterator it2 = setKeySet2.iterator();
        while (it2.hasNext()) {
            ThreadKey threadKeyA0T = 18k.A0T(it2);
            csz.A0p(threadKeyA0T);
            001.A1M(arrayListA03, ANf.A00(threadKeyA0T));
        }
        r2.A04.A01(new KMG(r2, 2), (Long) null, (String) null, arrayListA02, arrayListA03, (Executor) null, 0, arrayListA02.size(), false, true, false, true, true, true, true, true, false, false);
    }
}
