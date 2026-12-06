package X;

import android.view.WindowManager;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NA8 implements Runnable {
    public static final String __redex_internal_original_name = "CsmFeedbackUtil$showFeedbackToast$1";
    public final /* synthetic */ WindowManager A00;
    public final /* synthetic */ LinearLayout A01;

    public NA8(WindowManager windowManager, LinearLayout linearLayout) {
        this.A01 = linearLayout;
        this.A00 = windowManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            LinearLayout linearLayout = this.A01;
            if (linearLayout.isAttachedToWindow()) {
                this.A00.removeView(linearLayout);
            }
        } catch (Exception unused) {
        }
        C5234MkE.A00 = null;
    }
}
