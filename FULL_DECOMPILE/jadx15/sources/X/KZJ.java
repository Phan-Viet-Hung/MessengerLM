package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZJ implements Runnable {
    public static final String __redex_internal_original_name = "LayoutsPreloaderUtil$preloadMontageViewerLayouts$1";
    public final /* synthetic */ LayoutInflater A00;

    public KZJ(LayoutInflater layoutInflater) {
        this.A00 = layoutInflater;
    }

    @Override // java.lang.Runnable
    public final void run() {
        02k.A05("LayoutsPreloaderUtil:preloadMontageViewerLayouts", -1445384597);
        try {
            int[] iArr = JsJ.A05;
            int i = 0;
            do {
                try {
                    this.A00.inflate(iArr[i], (ViewGroup) null);
                } catch (Throwable th) {
                    0sS.A0I("LayoutsPreloaderUtil", "Failed to preload layout", th);
                }
                i++;
            } while (i < 9);
            02k.A00(2091101765);
        } catch (Throwable th2) {
            02k.A00(56359608);
            throw th2;
        }
    }
}
