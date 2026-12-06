package X;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8L implements Runnable {
    public static final String __redex_internal_original_name = "ArenaMarketXmaRefreshEventHandler$onThreadVisible$1";
    public final /* synthetic */ C5989Myq A00;

    public N8L(C5989Myq c5989Myq) {
        this.A00 = c5989Myq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5989Myq c5989Myq = this.A00;
        if (c5989Myq.A02) {
            return;
        }
        c5989Myq.A02 = true;
        Iterator it = c5989Myq.A08.values().iterator();
        while (it.hasNext()) {
            ((MYS) it.next()).A01.A01(true);
        }
        C5989Myq.A02(c5989Myq);
    }
}
