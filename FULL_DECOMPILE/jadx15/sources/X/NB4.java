package X;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NB4 implements Runnable {
    public static final String __redex_internal_original_name = "FDSLargeContentViewerWrapper$motionEvent$pendingLongPress$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ MYN A01;
    public final /* synthetic */ Runnable A02;

    public NB4(View view, MYN myn, Runnable runnable) {
        this.A01 = myn;
        this.A00 = view;
        this.A02 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MYN myn = this.A01;
        myn.A02 = null;
        myn.A03 = true;
        AbstractC1602L6v.A1D(this.A00, true);
        this.A02.run();
    }
}
