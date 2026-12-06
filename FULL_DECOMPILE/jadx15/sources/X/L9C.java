package X;

import android.app.Activity;
import android.content.Context;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9C implements NSU {
    public final int $t;
    public final Object A00;

    public L9C(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.NSU
    public final void onCancel() {
        switch (this.$t) {
            case 0:
                SyH syH = (SyH) this.A00;
                SyH.A02(syH);
                syH.A00 = 6;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Context context = ((C5214Mjq) this.A00).A00;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                4HW.A1R(this.A00);
                break;
            case 3:
                Fv3.A1X(this.A00);
                break;
        }
    }
}
