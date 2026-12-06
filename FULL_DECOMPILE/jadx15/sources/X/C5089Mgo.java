package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.reaction.MontageMessageReactionViewModel;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;

/* JADX INFO: renamed from: X.Mgo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5089Mgo {
    public final Context A00;
    public final View A01;
    public final 1PS A02;
    public final 1ON A03;
    public final Window A04;

    public C5089Mgo(Context context, View view, Window window, 1ON r5) {
        csz.A0g(r5);
        this.A00 = context;
        this.A01 = view;
        this.A04 = window;
        this.A03 = r5;
        this.A02 = Fv5.A0E(context);
    }

    public static final void A00(View view, MontageViewerReactionsOverlayView montageViewerReactionsOverlayView, GDF gdf, String str, boolean z) {
        csz.A0n(gdf);
        Njh njh = (Njh) 190.A03(148079);
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        MontageMessageReactionViewModel montageMessageReactionViewModel = new MontageMessageReactionViewModel(rect, gdf.A08.A0p, str, njh.A01(str), 1);
        if (montageViewerReactionsOverlayView != null) {
            montageViewerReactionsOverlayView.A0b(montageMessageReactionViewModel, z);
        }
    }

    public final LithoView A01() {
        LithoView lithoView = new LithoView(this.A02, (AttributeSet) null);
        lithoView.setPadding(0, lithoView.getResources().getDimensionPixelSize(2132410453), 0, 0);
        20b r1 = ComponentTree.A05(lithoView.A0B);
        09k r0 = 04s.A00(04s.defaultInstance);
        r0.A03(false);
        r1.A01(r0.A00);
        r1.A07 = this.A03;
        AbstractC1600L6t.A1S(r1, lithoView);
        lithoView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        return lithoView;
    }

    public final void A02(View view, int i) {
        View rootView;
        ViewManager viewManager;
        WindowManager.LayoutParams layoutParams;
        Window window = this.A04;
        if (window != null) {
            window.setSoftInputMode(i);
            return;
        }
        if (view == null || (rootView = view.getRootView()) == null || !rootView.isAttachedToWindow()) {
            return;
        }
        Object systemService = this.A00.getSystemService("window");
        if (!(systemService instanceof WindowManager) || (viewManager = (ViewManager) systemService) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
        if (!(layoutParams2 instanceof WindowManager.LayoutParams) || (layoutParams = (WindowManager.LayoutParams) layoutParams2) == null) {
            return;
        }
        layoutParams.softInputMode = i;
        viewManager.updateViewLayout(rootView, layoutParams);
    }
}
