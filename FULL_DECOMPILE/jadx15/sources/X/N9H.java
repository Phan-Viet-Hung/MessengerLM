package X;

import android.app.Dialog;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9H implements Runnable {
    public static final String __redex_internal_original_name = "AutoFlexAndFreemiumDialogs$6";
    public final /* synthetic */ C5232MkB A00;

    public N9H(C5232MkB c5232MkB) {
        this.A00 = c5232MkB;
    }

    @Override // java.lang.Runnable
    public void run() {
        Dialog dialog;
        C5232MkB c5232MkB = this.A00;
        if (c5232MkB.A0C.get() || (dialog = c5232MkB.A00) == null) {
            return;
        }
        dialog.show();
    }
}
