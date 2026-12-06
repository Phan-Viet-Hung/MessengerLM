package X;

import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class NKK extends ct3 implements Function1 {
    public static final NKK A00 = new NKK();

    public NKK() {
        super(1, RgG.class, "discardContainer", "discardContainer(Landroid/widget/FrameLayout;)V", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        WebView webView;
        FrameLayout frameLayout = (FrameLayout) obj;
        csz.A0q(frameLayout, 0);
        if (18n.A1L()) {
            View childAt = frameLayout.getChildAt(0);
            if ((childAt instanceof WebView) && (webView = (WebView) childAt) != null) {
                frameLayout.removeView(webView);
                webView.destroy();
            }
        } else {
            001.A07().post(new RunnableC6280N9h(frameLayout));
        }
        return Unit.INSTANCE;
    }
}
