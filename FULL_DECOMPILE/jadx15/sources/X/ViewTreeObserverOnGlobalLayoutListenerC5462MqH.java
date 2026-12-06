package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MqH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC5462MqH implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ ViewGroup A03;
    public final /* synthetic */ LithoView A04;
    public final /* synthetic */ C5282Ml9 A05;

    public ViewTreeObserverOnGlobalLayoutListenerC5462MqH(ViewGroup viewGroup, LithoView lithoView, C5282Ml9 c5282Ml9, float f, int i, int i2) {
        this.A05 = c5282Ml9;
        this.A04 = lithoView;
        this.A03 = viewGroup;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = f;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        FrameLayout.LayoutParams layoutParams;
        View view;
        View view2;
        C5282Ml9 c5282Ml9 = this.A05;
        if (c5282Ml9.A00 != null) {
            LithoView lithoView = this.A04;
            ViewGroup.LayoutParams layoutParams2 = lithoView.getLayoutParams();
            if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
                return;
            }
            Function0 function0 = c5282Ml9.A08;
            if (function0 == null || (view = (View) function0.invoke()) == null) {
                view = null;
            } else {
                ViewGroup viewGroup = this.A03;
                if (!view.isAttachedToWindow() || view.getHeight() <= 0 || view.getRootView() != viewGroup.getRootView()) {
                    view = null;
                }
            }
            Function0 function1 = c5282Ml9.A09;
            if (function1 == null || (view2 = (View) function1.invoke()) == null) {
                view2 = null;
            } else {
                ViewGroup viewGroup2 = this.A03;
                if (!view2.isAttachedToWindow() || view2.getHeight() <= 0 || view2.getRootView() != viewGroup2.getRootView()) {
                    view2 = null;
                }
            }
            C5282Ml9.A01(view, view2, this.A03, layoutParams, this.A00, this.A02, this.A01);
            lithoView.setLayoutParams(layoutParams);
        }
    }
}
