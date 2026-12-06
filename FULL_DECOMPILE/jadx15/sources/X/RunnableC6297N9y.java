package X;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.SortedMap;

/* JADX INFO: renamed from: X.N9y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6297N9y implements Runnable {
    public static final String __redex_internal_original_name = "PerfOverlayController$removePerfMetric$1";
    public final /* synthetic */ 87f A00;
    public final /* synthetic */ 3NL A01;

    public RunnableC6297N9y(87f r1, 3NL r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.M1f, android.view.View, android.view.ViewGroup] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r3;
        87f r0 = this.A00;
        87f.A00(r0);
        WeakReference weakReference = r0.A00;
        if (weakReference == null || (r3 = (C3873M1f) weakReference.get()) == 0) {
            return;
        }
        String str = this.A01.A01;
        csz.A0n(str);
        SortedMap sortedMap = r3.A00;
        if (sortedMap.get(str) != null) {
            sortedMap.remove(str);
            View viewFindViewWithTag = r3.findViewWithTag(str);
            if (viewFindViewWithTag != null) {
                r3.removeView(viewFindViewWithTag);
            }
        }
    }
}
