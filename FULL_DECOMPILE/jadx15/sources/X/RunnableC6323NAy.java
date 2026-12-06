package X;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: renamed from: X.NAy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6323NAy implements Runnable {
    public static final String __redex_internal_original_name = "BiometricPaymentUsageBottomsheet$BiometricPaymentUsageBottomsheetComponent$render$2$1";
    public final /* synthetic */ C3186Lp0 A00;
    public final /* synthetic */ 2Gk A01;
    public final /* synthetic */ boolean A02;

    public RunnableC6323NAy(C3186Lp0 c3186Lp0, 2Gk r2, boolean z) {
        this.A01 = r2;
        this.A00 = c3186Lp0;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        1PS r5 = this.A01.A0D;
        C3186Lp0 c3186Lp0 = this.A00;
        1Pz r3 = c3186Lp0.A09;
        APp.A0B(r5, r3, "");
        1Pz r2 = c3186Lp0.A0A;
        APp.A0B(r5, r2, "");
        MutableLiveData mutableLiveData = c3186Lp0.A01;
        Boolean boolA0L = 001.A0L();
        mutableLiveData.setValue(boolA0L);
        c3186Lp0.A02.setValue(boolA0L);
        if (this.A02) {
            r3 = r2;
        }
        APp.A09(r5, r3);
    }
}
