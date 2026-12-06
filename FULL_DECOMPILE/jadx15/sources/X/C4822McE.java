package X;

import android.media.MediaPlayer;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.McE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4822McE {
    public MediaPlayer A00;
    public Function0 A01;
    public 5zU A02;
    public 5Jf A03;
    public Yoq A04;
    public Fuk A05;
    public boolean A06;
    public boolean A07;

    public static final void A00(MediaPlayer mediaPlayer, C4822McE c4822McE) {
        try {
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = mediaPlayer.getDuration();
            if (duration > 0) {
                Yoq yoq = c4822McE.A04;
                C2504LdF c2504LdF = (C2504LdF) yoq.getValue();
                Dhh.A1I(yoq, new C2504LdF(currentPosition / duration, c2504LdF.A02, c2504LdF.A01));
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void A01() {
        this.A07 = false;
        5Jf r4 = AbstractC1602L6v.A18(this.A03);
        this.A03 = r4;
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer != null && this.A06) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                }
            } catch (IllegalStateException unused) {
            }
            A00(mediaPlayer, this);
        }
        Yoq yoq = this.A04;
        C2504LdF c2504LdF = (C2504LdF) yoq.getValue();
        Dhg.A1K(yoq, r4, new C2504LdF(c2504LdF.A00, false, c2504LdF.A01));
    }

    public final void A02() {
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer != null) {
            if (!this.A06) {
                this.A07 = true;
                return;
            }
            Yoq yoq = this.A04;
            if (((C2504LdF) yoq.getValue()).A02) {
                return;
            }
            try {
                mediaPlayer.start();
                C2504LdF c2504LdF = (C2504LdF) yoq.getValue();
                Dhg.A1K(yoq, (Object) null, new C2504LdF(c2504LdF.A00, true, c2504LdF.A01));
                5Jf r0 = this.A03;
                if (r0 != null) {
                    r0.AUe((CancellationException) null);
                }
                this.A03 = 1G9.A05(new NIC(mediaPlayer, this, (5Bx) null, 34), this.A02);
            } catch (IllegalStateException unused) {
            }
        }
    }

    public final void A03() {
        5Jf r0 = this.A03;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A03 = null;
        MediaPlayer mediaPlayer = this.A00;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.A00 = null;
        this.A06 = false;
        this.A07 = false;
        Dhg.A1K(this.A04, (Object) null, new C2504LdF(0.0f, false, false));
    }
}
