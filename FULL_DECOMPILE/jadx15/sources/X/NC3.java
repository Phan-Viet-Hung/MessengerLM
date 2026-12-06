package X;

import com.facebook.rsys.appdrivenaudio.gen.AudioStateManagerListener;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NC3 implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$setupAudioStateForRtc$1";
    public final /* synthetic */ C5302Mlx A00;
    public final /* synthetic */ C2490Lcy A01;
    public final /* synthetic */ AudioStateManagerListener A02;
    public final /* synthetic */ CiX A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public NC3(C5302Mlx c5302Mlx, C2490Lcy c2490Lcy, AudioStateManagerListener audioStateManagerListener, CiX ciX, String str, boolean z) {
        this.A00 = c5302Mlx;
        this.A04 = str;
        this.A01 = c2490Lcy;
        this.A02 = audioStateManagerListener;
        this.A03 = ciX;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5302Mlx c5302Mlx = this.A00;
        String str = this.A04;
        if (C5302Mlx.A03(c5302Mlx, str)) {
            C5302Mlx.A01(c5302Mlx, this.A01, this.A02, this.A03, str, this.A05);
        }
    }
}
