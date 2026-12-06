package X;

import java.lang.ref.WeakReference;
import java.util.SortedMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N82 implements Runnable {
    public static final String __redex_internal_original_name = "PerfOverlayController$showOverlayIfNecessary$1";
    public final /* synthetic */ 87f A00;

    public N82(87f r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3873M1f c3873M1f;
        87f r1 = this.A00;
        87f.A00(r1);
        WeakReference weakReference = r1.A00;
        if (weakReference == null || (c3873M1f = (C3873M1f) weakReference.get()) == null) {
            return;
        }
        SortedMap sortedMap = r1.A07;
        SortedMap sortedMap2 = c3873M1f.A00;
        sortedMap2.clear();
        sortedMap2.putAll(sortedMap);
        C3873M1f.A01(c3873M1f);
    }
}
