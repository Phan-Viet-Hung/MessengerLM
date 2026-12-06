package X;

import com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTransport;

/* JADX INFO: renamed from: X.NAh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6306NAh implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceSetTransport$1";
    public final /* synthetic */ C5302Mlx A00;
    public final /* synthetic */ AppDrivenAudioTransport A01;

    public RunnableC6306NAh(C5302Mlx c5302Mlx, AppDrivenAudioTransport appDrivenAudioTransport) {
        this.A00 = c5302Mlx;
        this.A01 = appDrivenAudioTransport;
    }

    @Override // java.lang.Runnable
    public final void run() {
        4de.A01("AndroidAudioStateManager", "audioDeviceSetTransport::begin");
        C5302Mlx c5302Mlx = this.A00;
        java.util.Map mapA04 = 39C.A04("app_driven_audio_setup_for_rtc_end", String.valueOf(c5302Mlx.A02), 02y.A00("app_driven_audio_setup_for_rtc_begin", String.valueOf(c5302Mlx.A01)));
        AppDrivenAudioTransport appDrivenAudioTransport = this.A01;
        appDrivenAudioTransport.notifyStringEvents(2, mapA04);
        c5302Mlx.A0A = appDrivenAudioTransport;
        c5302Mlx.A03.setTransport(appDrivenAudioTransport);
        4de.A01("AndroidAudioStateManager", "audioDeviceSetTransport::end");
    }
}
