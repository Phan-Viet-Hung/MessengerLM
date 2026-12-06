package X;

import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAM implements Runnable {
    public static final String __redex_internal_original_name = "AiBotNullStateView$updateContainerHeight$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1731LCa A01;

    public NAM(C1731LCa c1731LCa, int i) {
        this.A01 = c1731LCa;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A0I.setLayoutParams(new FrameLayout.LayoutParams(-1, this.A00));
    }
}
