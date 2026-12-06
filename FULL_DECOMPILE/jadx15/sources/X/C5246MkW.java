package X;

import android.content.Context;
import android.media.MediaPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MkW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5246MkW {
    public Context A00;
    public EnumC4099MBt A01;
    public 0V3 A02;
    public Function0 A03;
    public Function0 A04;
    public Function1 A05;
    public 5zU A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static MediaPlayer A00(C5246MkW c5246MkW) {
        return (MediaPlayer) c5246MkW.A02.getValue();
    }

    public static final void A01(C5246MkW c5246MkW) {
        try {
            c5246MkW.A01 = EnumC4099MBt.UNKNOWN;
            A00(c5246MkW).reset();
        } catch (IllegalStateException e) {
            0sS.A0H("ImmersiveAudioPlayer", "reset", e);
        }
    }

    public static final void A02(C5246MkW c5246MkW, Function0 function0) {
        A00(c5246MkW).setOnPreparedListener(new C5405Mnp(function0, c5246MkW, 2));
        try {
            A00(c5246MkW).prepareAsync();
        } catch (IllegalStateException e) {
            0sS.A0H("ImmersiveAudioPlayer", "prepareAsync error", e);
        }
    }

    public final void A03() {
        if (!this.A09) {
            A02(this, C1618L7l.A04(this, 91));
            return;
        }
        this.A08 = true;
        A00(this).start();
        this.A05.invoke(this.A01);
    }

    public final void A04() {
        this.A09 = false;
        this.A08 = false;
        try {
            A00(this).stop();
        } catch (IllegalStateException e) {
            0sS.A0H("ImmersiveAudioPlayer", "stop error", e);
        }
    }

    public final void A05(boolean z) {
        boolean z2;
        if (this.A07 != (!z)) {
            try {
                if (z) {
                    A00(this).setVolume(1.0f, 1.0f);
                    z2 = false;
                } else {
                    A00(this).setVolume(0.0f, 0.0f);
                    z2 = true;
                }
                this.A07 = z2;
            } catch (IllegalStateException e) {
                0sS.A0H("ImmersiveAudioPlayer", 0SF.A1V("Toggle audio failed for audioEnabled: ", z), e);
            }
        }
    }
}
