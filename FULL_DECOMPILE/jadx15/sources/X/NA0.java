package X;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NA0 implements Runnable {
    public static final String __redex_internal_original_name = "FDSPressedStateExperimental$FDSCustomTouchDetector$Gesture$postLongPress$runnable$1";
    public final /* synthetic */ MLL A00;
    public final /* synthetic */ WeakReference A01;

    public NA0(MLL mll, WeakReference weakReference) {
        this.A01 = weakReference;
        this.A00 = mll;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = (View) this.A01.get();
        if (view == null || !view.isAttachedToWindow()) {
            return;
        }
        MLL mll = this.A00;
        mll.A03 = true;
        mll.A02 = view.performLongClick();
    }
}
