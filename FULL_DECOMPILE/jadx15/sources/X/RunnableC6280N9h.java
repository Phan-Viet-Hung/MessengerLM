package X;

import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: X.N9h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6280N9h implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedResponseHtmlPrimitiveComponentKt$discardContainer$1";
    public final /* synthetic */ FrameLayout A00;

    public RunnableC6280N9h(FrameLayout frameLayout) {
        this.A00 = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        FrameLayout frameLayout = this.A00;
        View childAt = frameLayout.getChildAt(0);
        if (!(childAt instanceof WebView) || (webView = (WebView) childAt) == null) {
            return;
        }
        frameLayout.removeView(webView);
        webView.destroy();
    }
}
