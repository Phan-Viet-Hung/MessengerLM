package X;

import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9R implements Runnable {
    public static final String __redex_internal_original_name = "ThreadPreviewView$startVideoIntro$1";
    public final /* synthetic */ LC8 A00;

    public N9R(LC8 lc8) {
        this.A00 = lc8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmersiveVideoPlayerView immersiveVideoPlayerView = this.A00.A05;
        if (immersiveVideoPlayerView != null) {
            immersiveVideoPlayerView.A07();
        }
    }
}
