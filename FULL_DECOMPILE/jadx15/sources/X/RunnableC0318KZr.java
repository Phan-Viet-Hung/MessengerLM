package X;

import android.view.View;

/* JADX INFO: renamed from: X.KZr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0318KZr implements Runnable {
    public static final String __redex_internal_original_name = "MigAlertDialogListView$render$1$1$1$1$3";
    public final /* synthetic */ View A00;

    public RunnableC0318KZr(View view) {
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00;
        if (view.isAttachedToWindow()) {
            view.performAccessibilityAction(64, null);
            if (view.isInTouchMode()) {
                return;
            }
            view.requestFocus();
        }
    }
}
