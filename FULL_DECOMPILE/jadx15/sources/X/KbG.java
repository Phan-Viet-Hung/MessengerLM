package X;

import android.app.Activity;
import android.content.DialogInterface;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbG implements Runnable {
    public static final String __redex_internal_original_name = "ErrorDialogs$show$reportErrorListener$1$1";
    public final /* synthetic */ DialogInterface A00;
    public final /* synthetic */ K4g A01;

    public KbG(DialogInterface dialogInterface, K4g k4g) {
        this.A00 = dialogInterface;
        this.A01 = k4g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.dismiss();
        Activity activity = this.A01.A01;
        if (activity != null) {
            activity.finish();
        }
    }
}
