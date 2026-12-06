package X;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MMe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4354MMe {
    public Context A00;
    public AudioManager A01;
    public BUy A02;
    public 0Bb A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;

    public final void A00() {
        AudioManager audioManager = this.A01;
        if (audioManager == null || !this.A06) {
            return;
        }
        this.A00.unregisterReceiver(this.A03);
        BUy bUy = this.A02;
        if (bUy == null) {
            throw 001.A0O("AudioFocusRequestCompat must not be null");
        }
        audioManager.abandonAudioFocusRequest((AudioFocusRequest) bUy.A01);
        this.A06 = false;
        this.A05 = false;
    }

    public final boolean A01() {
        AudioManager audioManager = this.A01;
        if (audioManager == null || this.A05) {
            return true;
        }
        BUy bUy = this.A02;
        if (bUy == null) {
            throw 001.A0O("AudioFocusRequestCompat must not be null");
        }
        boolean zA0q = 002.A0q(audioManager.requestAudioFocus((AudioFocusRequest) bUy.A01), 1);
        this.A05 = zA0q;
        if (zA0q && !this.A06) {
            09n.A00();
            0iV.A03(this.A00, this.A03);
            this.A06 = true;
        }
        return this.A05;
    }
}
