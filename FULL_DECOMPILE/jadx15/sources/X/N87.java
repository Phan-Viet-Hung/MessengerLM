package X;

import com.facebook.fds.bottomsheet.FDSBottomSheet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N87 implements Runnable {
    public static final String __redex_internal_original_name = "FDSLargeContentViewerWrapper$render$onDismiss$1$1";
    public final /* synthetic */ 2np A00;

    public N87(2np r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FDSBottomSheet fDSBottomSheet = (FDSBottomSheet) Fv3.A0u(this.A00);
        if (fDSBottomSheet != null) {
            fDSBottomSheet.A02();
        }
    }
}
