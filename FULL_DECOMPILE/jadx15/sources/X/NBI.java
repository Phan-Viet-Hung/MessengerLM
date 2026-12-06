package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBI implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$teardownAudioStateForRtc$1";
    public final /* synthetic */ C5302Mlx A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;

    public NBI(C5302Mlx c5302Mlx, String str, boolean z) {
        this.A00 = c5302Mlx;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5302Mlx.A02(this.A00, this.A01, this.A02);
    }
}
