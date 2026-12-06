package X;

import android.view.View;
import com.facebook.common.staggeredgrid.HorizontalStaggeredLayoutManager;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NB0 implements Runnable {
    public static final String __redex_internal_original_name = "HorizontalStaggeredLayoutManager$fill$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ HorizontalStaggeredLayoutManager A01;
    public final /* synthetic */ boolean A02;

    public NB0(View view, HorizontalStaggeredLayoutManager horizontalStaggeredLayoutManager, boolean z) {
        this.A01 = horizontalStaggeredLayoutManager;
        this.A00 = view;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentMap concurrentMap = this.A01.A0D;
        View view = this.A00;
        if (concurrentMap.containsKey(view)) {
            concurrentMap.remove(view);
        }
        view.setVisibility(this.A02 ? 0 : 8);
    }
}
