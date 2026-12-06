package X;

import com.facebook.messaging.crossappsaves.ui.CrossAppSavesBottomSheet;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* JADX INFO: renamed from: X.Kba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0353Kba implements Runnable {
    public static final String __redex_internal_original_name = "CrossAppSavesBottomSheet$handleGetStartedClick$1$1";
    public final /* synthetic */ CrossAppSavesBottomSheet A00;
    public final /* synthetic */ 1xf A01;
    public final /* synthetic */ boolean A02;

    public RunnableC0353Kba(CrossAppSavesBottomSheet crossAppSavesBottomSheet, 1xf r2, boolean z) {
        this.A01 = r2;
        this.A00 = crossAppSavesBottomSheet;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        1xf r1 = this.A01;
        if (r1.element) {
            return;
        }
        r1.element = true;
        CrossAppSavesBottomSheet crossAppSavesBottomSheet = this.A00;
        1cg r0 = BaseMigBottomSheetDialogFragment.A00;
        Hw2 hw2 = (Hw2) crossAppSavesBottomSheet.A04.getValue();
        boolean z = this.A02;
        hw2.A0I = false;
        bJ2 bj2 = hw2.A03;
        if (!z) {
            HqB.A0v(JHJ.A01, bj2, 12);
            Hw2.A00(hw2);
        } else {
            HqB.A0v(JHJ.A02, bj2, 13);
            hw2.A0K = false;
            hw2.A02();
        }
    }
}
