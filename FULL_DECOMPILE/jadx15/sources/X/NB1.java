package X;

import java.lang.ref.WeakReference;
import java.util.SortedMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NB1 implements Runnable {
    public static final String __redex_internal_original_name = "PerfOverlayController$handleMetricValue$1";
    public final /* synthetic */ 87f A00;
    public final /* synthetic */ 3NL A01;
    public final /* synthetic */ String A02;

    public NB1(87f r1, 3NL r2, String str) {
        this.A00 = r1;
        this.A01 = r2;
        this.A02 = str;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.M1f, android.view.View] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r3;
        87f r0 = this.A00;
        87f.A00(r0);
        3NL r1 = this.A01;
        String str = this.A02;
        WeakReference weakReference = r0.A00;
        if (weakReference == null || (r3 = (C3873M1f) weakReference.get()) == 0) {
            return;
        }
        String str2 = r1.A01;
        csz.A0n(str2);
        SortedMap sortedMap = r3.A00;
        if (!sortedMap.containsKey(str2)) {
            C3873M1f.A02(r3, str2, str);
            return;
        }
        sortedMap.put(str2, str);
        iEE ieeFindViewWithTag = r3.findViewWithTag(str2);
        if (ieeFindViewWithTag != null) {
            ieeFindViewWithTag.A01.setText(str);
        }
    }
}
