package X;

import android.view.View;
import com.facebook.litho.LithoView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZC implements Runnable {
    public static final String __redex_internal_original_name = "FeedbackReportFragment$maybeMoveKeyboardFocusToTitleBar$1";
    public final /* synthetic */ LithoView A00;

    public KZC(LithoView lithoView) {
        this.A00 = lithoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewWithTag = this.A00.findViewWithTag("frx_title_bar_view_tag");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.requestFocus();
        }
    }
}
