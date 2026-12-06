package X;

import android.view.View;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: X.Kau, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0347Kau implements Runnable {
    public static final String __redex_internal_original_name = "MessageSearchScrimScreenFragment$retrySubmittedQueryWhenViewReady$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ I0y A01;

    public RunnableC0347Kau(View view, I0y i0y) {
        this.A01 = i0y;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        I0y i0y = this.A01;
        if (((Fragment) i0y).mView != this.A00 || (str = i0y.A08) == null) {
            return;
        }
        I0y.A04(i0y, str);
    }
}
