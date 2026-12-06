package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N93 implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$1";
    public final /* synthetic */ C5302Mlx A00;

    public N93(C5302Mlx c5302Mlx) {
        this.A00 = c5302Mlx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5302Mlx c5302Mlx = this.A00;
        c5302Mlx.A03.setTaskRunner(new C3885M1v(c5302Mlx));
    }
}
