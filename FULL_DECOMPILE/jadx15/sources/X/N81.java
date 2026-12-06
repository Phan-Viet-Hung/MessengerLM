package X;

import android.os.Handler;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N81 implements Runnable {
    public static final String __redex_internal_original_name = "DebugOverlayControllerWithMonotonicClock$toggleClock$1";
    public final /* synthetic */ LG1 A00;

    public N81(LG1 lg1) {
        this.A00 = lg1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LG1 lg1 = this.A00;
        if (!lg1.A09.get()) {
            LG1.A00(lg1);
            return;
        }
        lg1.A02();
        WeakReference weakReference = lg1.A00;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        Object obj = weakReference.get();
        csz.A0p(obj);
        ((View) obj).setVisibility(0);
        fo4 fo4Var = lg1.A04;
        cto ctoVar = lg1.A05;
        fo4Var.FUo(ctoVar);
        fo4Var.FM7(ctoVar);
        Handler handler = ((1nz) lg1).A02;
        Runnable runnable = lg1.A06;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 15000L);
    }
}
