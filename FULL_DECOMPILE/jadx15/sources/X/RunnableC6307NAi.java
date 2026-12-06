package X;

/* JADX INFO: renamed from: X.NAi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6307NAi implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$notifyMicrophoneMute$1";
    public final /* synthetic */ C5302Mlx A00;
    public final /* synthetic */ boolean A01;

    public RunnableC6307NAi(C5302Mlx c5302Mlx, boolean z) {
        this.A00 = c5302Mlx;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A03.notifyMicrophoneMute(this.A01);
    }
}
