package X;

import com.facebook.xapp.messaging.visibility.dialog.events.OnDialogNoLongerShowing;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NA6 implements Runnable {
    public static final String __redex_internal_original_name = "ArenaMarketXmaRefreshEventHandler$onDialogNoLongerShowing$1";
    public final /* synthetic */ C5989Myq A00;
    public final /* synthetic */ OnDialogNoLongerShowing A01;

    public NA6(C5989Myq c5989Myq, OnDialogNoLongerShowing onDialogNoLongerShowing) {
        this.A00 = c5989Myq;
        this.A01 = onDialogNoLongerShowing;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5989Myq c5989Myq = this.A00;
        int i = this.A01.A00;
        boolean zA0p = 002.A0p(c5989Myq.A00);
        c5989Myq.A00 = i;
        if (i > 0) {
            C5989Myq.A04(c5989Myq);
        } else if (zA0p) {
            C5989Myq.A02(c5989Myq);
        }
    }
}
