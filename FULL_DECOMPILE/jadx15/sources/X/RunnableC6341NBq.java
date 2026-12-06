package X;

import kotlin.Unit;

/* JADX INFO: renamed from: X.NBq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6341NBq implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$teardownAudioStateForRtcAndWait$2$1$1";
    public final /* synthetic */ C5302Mlx A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ 5xQ A02;
    public final /* synthetic */ 5zU A03;
    public final /* synthetic */ boolean A04;

    public RunnableC6341NBq(C5302Mlx c5302Mlx, String str, 5xQ r3, 5zU r4, boolean z) {
        this.A02 = r3;
        this.A03 = r4;
        this.A00 = c5302Mlx;
        this.A01 = str;
        this.A04 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Unit unitA1C;
        5xQ r3 = this.A02;
        try {
            C5302Mlx.A02(this.A00, this.A01, this.A04);
            unitA1C = Unit.INSTANCE;
        } catch (Throwable th) {
            unitA1C = 4HW.A1C(th);
        }
        r3.resumeWith(unitA1C);
    }
}
