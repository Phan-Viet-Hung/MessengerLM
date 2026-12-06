package X;

/* JADX INFO: renamed from: X.N7w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6243N7w implements Runnable {
    public static final String __redex_internal_original_name = "ActionSheetNativeBaseDialog$dismissWithSlidingAnimation$1";
    public final /* synthetic */ DialogC1679L9v A00;

    public RunnableC6243N7w(DialogC1679L9v dialogC1679L9v) {
        this.A00 = dialogC1679L9v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DialogC1679L9v dialogC1679L9v = this.A00;
        if (dialogC1679L9v.isShowing()) {
            super/*android.app.Dialog*/.dismiss();
        }
    }
}
