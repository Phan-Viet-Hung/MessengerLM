package X;

import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9U implements Runnable {
    public static final String __redex_internal_original_name = "ImmersiveVideoPlayerView$addOnVideoRendererListener$1$onFirstFrameAvailable$1";
    public final /* synthetic */ ImmersiveVideoPlayerView A00;

    public N9U(ImmersiveVideoPlayerView immersiveVideoPlayerView) {
        this.A00 = immersiveVideoPlayerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A00;
        NTW ntw = immersiveVideoPlayerView.A07;
        if (ntw != null) {
            ntw.EfM(immersiveVideoPlayerView.A06);
        }
    }
}
