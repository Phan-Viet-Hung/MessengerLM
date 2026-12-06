package X;

import android.media.MediaPlayer;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mnk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5400Mnk implements MediaPlayer.OnCompletionListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5400Mnk(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        switch (this.$t) {
            case 0:
                bLF.A01((bLF) this.A01);
                4HW.A1R(this.A00);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                4HW.A1R(this.A00);
                MZO mzo = (MZO) this.A01;
                MediaPlayer mediaPlayer2 = mzo.A00;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.stop();
                    mediaPlayer2.release();
                }
                mzo.A00 = null;
                break;
            default:
                RkH rkH = (RkH) this.A01;
                if (rkH.A00 == this.A00) {
                    rkH.A03();
                }
                break;
        }
    }
}
