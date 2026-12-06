package X;

import com.facebook.quicklog.QuickEventImpl;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N9z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6298N9z implements Runnable {
    public static final String __redex_internal_original_name = "QPLOverlayUiImpl$addOrUpdateIfTracked$1";
    public final /* synthetic */ C5554Mrm A00;
    public final /* synthetic */ 17O A01;

    public RunnableC6298N9z(C5554Mrm c5554Mrm, 17O r2) {
        this.A00 = c5554Mrm;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5554Mrm c5554Mrm = this.A00;
        MZM mzm = c5554Mrm.A04;
        QuickEventImpl quickEventImpl = this.A01;
        java.util.Map mapA0H = 4NS.A0H(Integer.valueOf(quickEventImpl.A04), mzm.A00);
        csz.A0n(mapA0H);
        MZM mzm2 = new MZM();
        mzm2.A00 = mapA0H;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5554Mrm.A00(mzm2, c5554Mrm);
    }
}
