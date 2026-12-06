package X;

import android.util.LruCache;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M5I extends ComponentCallbacks2C5363Mn9 {
    public M5I() {
        this.A00 = new LruCache(10);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
