package X;

/* JADX INFO: renamed from: X.NAj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6308NAj implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$playStartEarcon$1";
    public final /* synthetic */ C5302Mlx A00;
    public final /* synthetic */ String A01;

    public RunnableC6308NAj(C5302Mlx c5302Mlx, String str) {
        this.A00 = c5302Mlx;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5302Mlx c5302Mlx = this.A00;
        if (csz.areEqual(c5302Mlx.A0B, this.A01)) {
            4de.A01("AndroidAudioStateManager", "playStartEarcon");
            c5302Mlx.A03.playStartEarcon();
        }
    }
}
