package X;

import android.media.MediaPlayer;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9W implements Runnable {
    public static final String __redex_internal_original_name = "ImmersiveVideoPlayerView$timeDetector$1";
    public final /* synthetic */ ImmersiveVideoPlayerView A00;

    public N9W(ImmersiveVideoPlayerView immersiveVideoPlayerView) {
        this.A00 = immersiveVideoPlayerView;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r8 = this.A00;
        if (r8.getRootView() != null) {
            try {
                if (r8.A09 == 0Rv.A0C) {
                    r8.getHandler().postDelayed(r8.A0G, 50L);
                    0V3 r9 = r8.A0H;
                    int currentPosition = ((MediaPlayer) r9.getValue()).getCurrentPosition();
                    int duration = ((MediaPlayer) r9.getValue()).getDuration();
                    NTW ntw = r8.A07;
                    if (ntw != null) {
                        ntw.FFq(currentPosition, duration);
                    }
                    long j = r8.A05;
                    if (j >= 0) {
                        long j2 = r8.A04;
                        if (j2 < 0 || currentPosition < j2) {
                            return;
                        }
                        ((MediaPlayer) r9.getValue()).seekTo(j, r8.A03);
                    }
                }
            } catch (Exception e) {
                0sS.A0H("ImmersiveVideoPlayerView", "Time detector error. Did you forget to call AlphaMovieView's onPause in the containing fragment/activity?", e);
            }
        }
    }
}
