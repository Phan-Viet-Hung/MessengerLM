package X;

import android.media.MediaPlayer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZO {
    public MediaPlayer A00;

    public final void A00(String str, Function0 function0) {
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
        this.A00 = null;
        MediaPlayer mediaPlayer2 = new MediaPlayer();
        this.A00 = mediaPlayer2;
        mediaPlayer2.setOnPreparedListener(new C5405Mnp(mediaPlayer2, this, 0));
        mediaPlayer2.setOnCompletionListener(new C5400Mnk(function0, this, 1));
        mediaPlayer2.setOnErrorListener(new C5402Mnm(this, 1));
        try {
            mediaPlayer2.setDataSource(str);
            mediaPlayer2.prepareAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
