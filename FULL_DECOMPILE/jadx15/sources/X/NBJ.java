package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBJ implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceDataCache$2";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ 4gA A01;
    public final /* synthetic */ 59f A02;

    public NBJ(Activity activity, 4gA r2, 59f r3) {
        this.A00 = activity;
        this.A02 = r3;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Lifecycle lifecycle = this.A00.getLifecycle();
        59f r4 = this.A02;
        4gA r0 = this.A01;
        C5488Mqh c5488Mqh = new C5488Mqh();
        c5488Mqh.A00 = lifecycle;
        c5488Mqh.A02 = r4;
        c5488Mqh.A01 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lifecycle.addObserver(c5488Mqh);
        if (4HX.A0G().A0H() == null || !18k.A1Y(1B2.A06(), 72344317464821685L)) {
            return;
        }
        Iterator it = r4.A09().iterator();
        while (it.hasNext()) {
            r4.A0B(001.A0n(it), (Object) null);
        }
    }
}
