package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N95 implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceStopRecording$1";
    public final /* synthetic */ C5302Mlx A00;

    public N95(C5302Mlx c5302Mlx) {
        this.A00 = c5302Mlx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        4de.A01("AndroidAudioStateManager", "audioDeviceStopRecording::begin");
        this.A00.A03.stopRecording();
        4de.A01("AndroidAudioStateManager", "audioDeviceStopRecording::end");
    }
}
