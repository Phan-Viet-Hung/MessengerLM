package X;

import android.media.MediaPlayer;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.Mnm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5402Mnm implements MediaPlayer.OnErrorListener {
    public final int $t;
    public final Object A00;

    public C5402Mnm(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        switch (this.$t) {
            case 0:
                9dY r1 = (9dY) this.A00;
                MediaPlayer mediaPlayer2 = r1.A00;
                if (mediaPlayer2 == null) {
                    return true;
                }
                mediaPlayer2.release();
                r1.A00 = null;
                return true;
            case TonePalette.NEUTRAL /* 1 */:
                MZO mzo = (MZO) this.A00;
                MediaPlayer mediaPlayer3 = mzo.A00;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.stop();
                    mediaPlayer3.release();
                }
                mzo.A00 = null;
                return true;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ((eSt) this.A00).A01("");
                return true;
            case 3:
                C4822McE c4822McE = (C4822McE) this.A00;
                c4822McE.A03();
                Dhh.A1I(c4822McE.A04, new C2504LdF(0.0f, false, true));
                return true;
            case 4:
                C4324MKv c4324MKv = (C4324MKv) this.A00;
                c4324MKv.A02.A00();
                c4324MKv.A01.reset();
                return true;
            case 5:
                AhH ahH = (AhH) this.A00;
                synchronized (ahH) {
                    ahH.A01 = null;
                    AhH.A02(ahH);
                    break;
                }
                return false;
            default:
                C5246MkW.A01((C5246MkW) this.A00);
                return true;
        }
    }
}
