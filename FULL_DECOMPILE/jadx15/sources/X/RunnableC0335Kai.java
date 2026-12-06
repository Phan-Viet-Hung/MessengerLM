package X;

import android.view.View;

/* JADX INFO: renamed from: X.Kai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0335Kai implements Runnable {
    public static final String __redex_internal_original_name = "MessageExpirationSettingFragment$restorePendingFocus$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ J3w A01;

    public RunnableC0335Kai(View view, J3w j3w) {
        this.A01 = j3w;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewA01 = J3w.A01(this.A00, this.A01);
        if (viewA01 != null) {
            viewA01.requestFocus();
            2Jt.A0B(viewA01);
        }
    }
}
