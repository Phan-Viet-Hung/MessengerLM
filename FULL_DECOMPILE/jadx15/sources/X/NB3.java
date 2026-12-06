package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NB3 implements Runnable {
    public static final String __redex_internal_original_name = "FDSPopover$showPopover$2";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C1727LBu A01;
    public final /* synthetic */ MWP A02;

    public NB3(View view, C1727LBu c1727LBu, MWP mwp) {
        this.A02 = mwp;
        this.A00 = view;
        this.A01 = c1727LBu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout.LayoutParams layoutParams;
        View view = this.A00;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 17;
            ((ViewGroup.LayoutParams) layoutParams).width = -2;
            ((ViewGroup.LayoutParams) layoutParams).height = -2;
            view.setLayoutParams(layoutParams);
        }
        this.A01.setVisibility(0);
    }
}
