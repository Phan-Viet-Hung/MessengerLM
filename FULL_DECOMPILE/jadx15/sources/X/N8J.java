package X;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8J implements Runnable {
    public static final String __redex_internal_original_name = "ArenaMarketXmaRefreshEventHandler$onThreadClosed$1";
    public final /* synthetic */ C5989Myq A00;

    public N8J(C5989Myq c5989Myq) {
        this.A00 = c5989Myq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5989Myq c5989Myq = this.A00;
        c5989Myq.A02 = false;
        c5989Myq.A00 = 0;
        C5989Myq.A04(c5989Myq);
        java.util.Map map = c5989Myq.A08;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((MYS) it.next()).A01.A01(false);
        }
        map.clear();
    }
}
