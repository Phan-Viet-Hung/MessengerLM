package X;

import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NC5 implements Runnable {
    public static final String __redex_internal_original_name = "CvvVerificationBottomsheetComponent$render$2$1";
    public final /* synthetic */ C3187Lp1 A00;
    public final /* synthetic */ 2Gk A01;
    public final /* synthetic */ 1Pz A02;
    public final /* synthetic */ 1Pz A03;
    public final /* synthetic */ 1Pz A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public NC5(C3187Lp1 c3187Lp1, 2Gk r2, 1Pz r3, 1Pz r4, 1Pz r5, boolean z, boolean z2) {
        this.A01 = r2;
        this.A02 = r3;
        this.A04 = r4;
        this.A03 = r5;
        this.A00 = c3187Lp1;
        this.A06 = z;
        this.A05 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        1PS r6 = this.A01.A0D;
        1Pz r5 = this.A02;
        APp.A0B(r6, r5, "");
        1Pz r4 = this.A04;
        APp.A0B(r6, r4, "");
        1Pz r3 = this.A03;
        APp.A0B(r6, r3, "");
        C3187Lp1 c3187Lp1 = this.A00;
        MutableLiveData mutableLiveData = c3187Lp1.A02;
        Boolean boolA0L = 001.A0L();
        mutableLiveData.setValue(boolA0L);
        c3187Lp1.A04.setValue(boolA0L);
        c3187Lp1.A03.setValue(boolA0L);
        if (this.A06) {
            APp.A09(r6, r4);
        } else if (this.A05) {
            APp.A09(r6, r3);
        } else {
            APp.A09(r6, r5);
        }
    }
}
