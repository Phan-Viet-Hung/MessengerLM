package X;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAG implements Runnable {
    public static final String __redex_internal_original_name = "MuseHistoryDisplayObserverKt$awaitNextDraw$2$1$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ V19 A01;

    public NAG(View view, V19 v19) {
        this.A00 = view;
        this.A01 = v19;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00;
        V19 v19 = this.A01;
        if (view.getViewTreeObserver().isAlive()) {
            view.getViewTreeObserver().removeOnDrawListener(v19);
        }
    }
}
