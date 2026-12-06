package X;

import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MzU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6020MzU implements Hmu {
    public final int $t;
    public final Object A00;

    public C6020MzU(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void EZZ(int i) {
        MCJ mcj;
        if (this.$t == 0) {
            if (18m.A1Y(AbstractC5301Mlw.A02, i)) {
                4HW.A1R(this.A00);
                return;
            }
            return;
        }
        Function1 function1 = ((C4718MaV) this.A00).A07;
        switch (i) {
            case TonePalette.NEUTRAL /* 1 */:
                mcj = MCJ.PROGRAMMATIC;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                mcj = MCJ.ANDROID_BACK_BUTTON;
                break;
            case 3:
                mcj = MCJ.SWIPE_AWAY;
                break;
            case 4:
                mcj = MCJ.TOUCH_OUTSIDE;
                break;
            case 5:
                mcj = MCJ.ACCESSIBILITY_ACTION;
                break;
            case 6:
                mcj = MCJ.NATIVE_LOADING_CANCEL_BUTTON;
                break;
            default:
                mcj = MCJ.UNKNOWN;
                break;
        }
        function1.invoke(mcj);
    }
}
