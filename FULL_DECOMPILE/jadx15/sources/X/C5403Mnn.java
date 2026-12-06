package X;

import android.media.MediaPlayer;

/* JADX INFO: renamed from: X.Mnn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5403Mnn implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ C3839Lzd A00;
    public final /* synthetic */ String A01;

    public C5403Mnn(C3839Lzd c3839Lzd, String str) {
        this.A00 = c3839Lzd;
        this.A01 = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws 0S4 {
        C3839Lzd c3839Lzd = this.A00;
        c3839Lzd.A05 = true;
        if (csz.areEqual(c3839Lzd.A0A.getValue(), this.A01)) {
            MediaPlayer mediaPlayer2 = c3839Lzd.A00;
            if (mediaPlayer2 == null) {
                csz.A0x("audioPlayer");
                throw 0S4.createAndThrow();
            }
            mediaPlayer2.start();
            MMj mMj = (MMj) 19I.A0F(c3839Lzd.A08);
            mMj.A03.Fpa(C3912M4c.A00);
        }
    }
}
