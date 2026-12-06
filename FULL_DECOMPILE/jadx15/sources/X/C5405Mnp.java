package X;

import android.media.MediaPlayer;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* JADX INFO: renamed from: X.Mnp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5405Mnp implements MediaPlayer.OnPreparedListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5405Mnp(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        switch (this.$t) {
            case 0:
                ((MediaPlayer) this.A00).start();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                RkH rkH = (RkH) this.A01;
                MediaPlayer mediaPlayer2 = rkH.A00;
                MediaPlayer mediaPlayer3 = (MediaPlayer) this.A00;
                if (mediaPlayer2 == mediaPlayer3) {
                    mediaPlayer3.start();
                    RkH.A00(rkH);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C5246MkW c5246MkW = (C5246MkW) this.A01;
                c5246MkW.A09 = true;
                4HW.A1R(this.A00);
                c5246MkW.A04.invoke();
                break;
            default:
                ImmersiveVideoPlayerView immersiveVideoPlayerView = (ImmersiveVideoPlayerView) this.A01;
                ImmersiveVideoPlayerView.A04(immersiveVideoPlayerView, 0Rv.A01);
                NTW ntw = immersiveVideoPlayerView.A07;
                if (ntw != null) {
                    ntw.FFp();
                }
                ((MediaPlayer.OnPreparedListener) this.A00).onPrepared(mediaPlayer);
                break;
        }
    }
}
