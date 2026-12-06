package X;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NC4 implements Runnable {
    public static final String __redex_internal_original_name = "HostOwnedCaptionDeckComponent$render$5$1$settledPositionStyle$1$recordTopRunnable$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ 2np A01;
    public final /* synthetic */ 2Vu A02;
    public final /* synthetic */ MPK A03;
    public final /* synthetic */ 1G5 A04;
    public final /* synthetic */ boolean A05;

    public NC4(View view, 2np r2, 2Vu r3, MPK mpk, 1G5 r5, boolean z) {
        this.A05 = z;
        this.A01 = r2;
        this.A00 = view;
        this.A04 = r5;
        this.A02 = r3;
        this.A03 = mpk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A05;
        2np r1 = this.A01;
        C5934Mxv.A00(this.A00, r1, this.A02, this.A03, this.A04, z);
    }
}
