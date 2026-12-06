package X;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcX implements Runnable {
    public static final String __redex_internal_original_name = "QuickFilterFocusRestorer$scheduleFocusRestore$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ JE6 A02;
    public final /* synthetic */ Object A03;

    public KcX(View view, JE6 je6, Object obj, int i) {
        this.A01 = view;
        this.A03 = obj;
        this.A02 = je6;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WeakHashMap weakHashMap = K3W.A01;
        View view = this.A01;
        Object obj = weakHashMap.get(view);
        Object obj2 = this.A03;
        if (obj == obj2) {
            K3W k3w = K3W.A00;
            JE6 je6 = this.A02;
            View viewA00 = K3W.A00(view, je6, k3w);
            if (viewA00 != null) {
                weakHashMap.remove(view);
                if (!viewA00.isFocusableInTouchMode()) {
                    viewA00.setFocusableInTouchMode(true);
                }
                viewA00.requestFocus();
                viewA00.performAccessibilityAction(64, null);
                return;
            }
            int i = this.A00;
            if (i < 10) {
                view.postDelayed(new KcX(view, je6, obj2, i + 1), 50L);
            } else {
                weakHashMap.remove(view);
            }
        }
    }
}
