package X;

import android.app.Dialog;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;
import com.facebook.prefs.shared.FbSharedPreferences;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M1Z extends S8A {
    public final int $t;
    public final Object A00;

    public M1Z(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void F6s(BPS bps) {
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                Dialog dialogA1B = ((ViewOnTouchListenerC5458MqD) this.A00).A02.A1B();
                if (dialogA1B != null) {
                    dialogA1B.dismiss();
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                LCA lca = (LCA) this.A00;
                MYU myu = lca.A0B;
                if (myu != null) {
                    boolean z = lca.A0I;
                    AiBotThreadNullStateCreator aiBotThreadNullStateCreator = myu.A03;
                    C1731LCa c1731LCa = aiBotThreadNullStateCreator.A0O;
                    if (c1731LCa != null) {
                        c1731LCa.A0R(z);
                        C4707MaJ c4707MaJ = c1731LCa.A0O;
                        if (!c4707MaJ.A01()) {
                            0MK r3 = c4707MaJ.A00;
                            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) r3.DRE();
                            1Dh r2 = 1FI.A0C;
                            18l.A1L(((FbSharedPreferences) r3.DRE()).edit(), r2, fbSharedPreferences.BzP(r2, 0));
                        }
                        c1731LCa.A0C = false;
                    }
                    LCZ lcz = aiBotThreadNullStateCreator.A0N;
                    if (lcz != null && lcz.A0L) {
                        lcz.A0P(z);
                        C4707MaJ c4707MaJ2 = lcz.A09;
                        if (!c4707MaJ2.A01()) {
                            0MK r4 = c4707MaJ2.A00;
                            FbSharedPreferences fbSharedPreferences2 = (FbSharedPreferences) r4.DRE();
                            1Dh r5 = 1FI.A0C;
                            18l.A1L(((FbSharedPreferences) r4.DRE()).edit(), r5, fbSharedPreferences2.BzP(r5, 0));
                        }
                        lcz.A0I = false;
                        break;
                    }
                }
                break;
        }
    }

    public void F6x(BPS bps) {
        if (this.$t == 0) {
            csz.A0n(bps);
            float f = (float) bps.A09.A00;
            ViewOnTouchListenerC5458MqD viewOnTouchListenerC5458MqD = (ViewOnTouchListenerC5458MqD) this.A00;
            ViewOnTouchListenerC5458MqD.A02(viewOnTouchListenerC5458MqD, f);
            if (Float.compare(f, 0.0f) == 0) {
                viewOnTouchListenerC5458MqD.A00 = 0Rv.A0N;
            }
            viewOnTouchListenerC5458MqD.A01.setTranslationY(f);
        }
    }
}
