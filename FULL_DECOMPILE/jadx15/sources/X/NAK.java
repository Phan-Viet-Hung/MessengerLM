package X;

import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAK implements Runnable {
    public static final String __redex_internal_original_name = "AiBotConversationStarterView$onSizeChanged$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ LCZ A01;

    public NAK(LCZ lcz, int i) {
        this.A01 = lcz;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LCZ lcz = this.A01;
        int i = this.A00;
        float f = NestedScrollView.A0T;
        lcz.A00.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
        if (lcz.A0H) {
            return;
        }
        LCZ.A00(lcz);
        lcz.A0H = true;
    }
}
