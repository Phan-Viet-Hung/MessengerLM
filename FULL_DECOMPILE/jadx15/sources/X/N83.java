package X;

import android.view.View;
import android.view.ViewManager;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N83 implements Runnable {
    public static final String __redex_internal_original_name = "QPLOverlayUiController$detach$1";
    public final /* synthetic */ iMJ A00;

    public N83(iMJ imj) {
        this.A00 = imj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iMJ imj = this.A00;
        View view = imj.A04;
        view.A11(imj.A03);
        ((ViewManager) 19I.A0F(imj.A02)).removeView(view);
    }
}
