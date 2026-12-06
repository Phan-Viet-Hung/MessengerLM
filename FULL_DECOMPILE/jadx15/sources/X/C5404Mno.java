package X;

import android.media.MediaPlayer;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* JADX INFO: renamed from: X.Mno, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5404Mno implements MediaPlayer.OnPreparedListener {
    public final int $t;
    public final Object A00;

    public C5404Mno(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView] */
    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        switch (this.$t) {
            case 0:
                C4822McE c4822McE = (C4822McE) this.A00;
                csz.A0p(mediaPlayer);
                if (mediaPlayer == c4822McE.A00) {
                    c4822McE.A06 = true;
                    if (c4822McE.A07) {
                        c4822McE.A07 = false;
                        c4822McE.A02();
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ?? r1 = (ImmersiveVideoPlayerView) this.A00;
                if (r1.A0A) {
                    r1.getHandler().postDelayed(r1.A0F, 0L);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ImmersiveVideoPlayerView immersiveVideoPlayerView = (ImmersiveVideoPlayerView) this.A00;
                AbstractC1605L6y.A0B(immersiveVideoPlayerView);
                NTW ntw = immersiveVideoPlayerView.A07;
                if (ntw != null) {
                    ntw.FG5();
                }
                break;
            default:
                ((LDN) this.A00).A01.start();
                break;
        }
    }
}
