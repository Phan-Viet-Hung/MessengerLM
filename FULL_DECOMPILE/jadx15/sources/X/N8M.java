package X;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8M implements Runnable {
    public static final String __redex_internal_original_name = "ArenaMarketXmaRefreshEventHandler$pollRunnable$1";
    public final /* synthetic */ C5989Myq A00;

    public N8M(C5989Myq c5989Myq) {
        this.A00 = c5989Myq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5989Myq c5989Myq = this.A00;
        if (c5989Myq.A01 && c5989Myq.A02 && c5989Myq.A00 == 0) {
            java.util.Map map = c5989Myq.A08;
            if (map.isEmpty()) {
                return;
            }
            Iterator itA17 = 001.A17(map);
            while (itA17.hasNext()) {
                java.util.Map.Entry entryA1A = 001.A1A(itA17);
                C5989Myq.A01((MYS) entryA1A.getValue(), c5989Myq, 001.A0p(entryA1A));
            }
            c5989Myq.A03.postDelayed(c5989Myq.A07, 10000L);
        }
    }
}
