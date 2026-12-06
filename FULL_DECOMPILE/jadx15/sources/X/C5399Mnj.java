package X;

import android.media.MediaPlayer;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;

/* JADX INFO: renamed from: X.Mnj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5399Mnj implements MediaPlayer.OnCompletionListener {
    public final int $t;
    public final Object A00;

    public C5399Mnj(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        switch (this.$t) {
            case 0:
                9dY r1 = (9dY) this.A00;
                MediaPlayer mediaPlayer2 = r1.A00;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.release();
                    r1.A00 = null;
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                C3839Lzd c3839Lzd = (C3839Lzd) this.A00;
                c3839Lzd.A0A.Fpa((Object) null);
                c3839Lzd.A03 = null;
                MMj mMj = (MMj) 19I.A0F(c3839Lzd.A08);
                mMj.A03.Fpa(C3910M4a.A00);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((eSt) this.A00).A00();
                return;
            case 3:
                C4822McE c4822McE = (C4822McE) this.A00;
                5Jf r4 = AbstractC1602L6v.A18(c4822McE.A03);
                c4822McE.A03 = r4;
                MediaPlayer mediaPlayer3 = c4822McE.A00;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.seekTo(0);
                }
                Dhg.A1K(c4822McE.A04, r4, new C2504LdF(0.0f, false, false));
                return;
            case 4:
                C4324MKv c4324MKv = (C4324MKv) this.A00;
                c4324MKv.A01.reset();
                C5233MkC c5233MkC = c4324MKv.A02.A00;
                C5043Mfu c5043Mfu = (C5043Mfu) c5233MkC.A0E.getValue();
                c5043Mfu.A00 = 0;
                C5043Mfu.A00(c5043Mfu);
                19I.A0D(c5233MkC.A04).markerPoint(544418043, c5233MkC.A00, "confirmation_question_shown");
                return;
            case 5:
                AhH ahH = (AhH) this.A00;
                synchronized (ahH) {
                    ahH.A01 = null;
                    AhH.A02(ahH);
                    break;
                }
                return;
            case 6:
                ((C5246MkW) this.A00).A03.invoke();
                return;
            default:
                ImmersiveVideoPlayerView immersiveVideoPlayerView = (ImmersiveVideoPlayerView) this.A00;
                NTW ntw = immersiveVideoPlayerView.A07;
                if (ntw != null) {
                    ntw.FFY();
                }
                long j = immersiveVideoPlayerView.A05;
                if (j < 0 || immersiveVideoPlayerView.A04 != -1) {
                    ImmersiveVideoPlayerView.A04(immersiveVideoPlayerView, 0Rv.A0N);
                    return;
                }
                0V3 r2 = immersiveVideoPlayerView.A0H;
                ((MediaPlayer) r2.getValue()).seekTo(j, immersiveVideoPlayerView.A03);
                ((MediaPlayer) r2.getValue()).start();
                return;
        }
    }
}
