package X;

import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAL implements Runnable {
    public static final String __redex_internal_original_name = "AiBotNestedScrollingLayout$toggleNullStateWithFadeAnimation$1";
    public final /* synthetic */ ViewGroup A00;
    public final /* synthetic */ LCA A01;

    public NAL(ViewGroup viewGroup, LCA lca) {
        this.A00 = viewGroup;
        this.A01 = lca;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.setAlpha(1.0f);
        LCA.A02(this.A01);
    }
}
