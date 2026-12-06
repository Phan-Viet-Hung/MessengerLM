package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N96 implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$startRecordingDevice$1";
    public final /* synthetic */ C5302Mlx A00;

    public N96(C5302Mlx c5302Mlx) {
        this.A00 = c5302Mlx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5302Mlx c5302Mlx = this.A00;
        4de.A01("AndroidAudioStateManager", "initRecordingInternal::begin");
        c5302Mlx.A03.initRecording(false);
        4de.A01("AndroidAudioStateManager", "initRecordingInternal::end");
        C5302Mlx.A00(c5302Mlx);
    }
}
