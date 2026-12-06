package X;

import android.app.Application;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import androidx.lifecycle.ViewModel;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDN extends ViewModel {
    public Application A00;
    public MediaPlayer A01;
    public Handler A02;
    public InterfaceC6707NSb A03;
    public C4449MPz A04;
    public Runnable A05;
    public String A06;
    public AtomicBoolean A07;
    public Yoq A08;
    public Yoq A09;
    public Fuk A0A;
    public Fuk A0B;
    public Fuk A0C;

    public static final void A00(LDN ldn) {
        try {
            MediaPlayer mediaPlayer = ldn.A01;
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
        } catch (IllegalStateException unused) {
        }
        ldn.A02.removeCallbacks(ldn.A05);
    }

    public static final void A01(LDN ldn) {
        String str;
        if (18n.A1X(ldn.A0A)) {
            try {
                MediaPlayer mediaPlayer = ldn.A01;
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
            } catch (IllegalStateException unused) {
            }
            C4449MPz c4449MPz = ldn.A04;
            if (c4449MPz == null || (str = c4449MPz.A05) == null) {
                return;
            }
            Uri uri = Uri.parse(str);
            try {
                MediaPlayer mediaPlayer2 = ldn.A01;
                mediaPlayer2.reset();
                mediaPlayer2.setDataSource(ldn.A00, uri);
                mediaPlayer2.setOnPreparedListener(new C5404Mno(ldn, 3));
                mediaPlayer2.prepareAsync();
            } catch (Exception unused2) {
            }
        }
    }
}
