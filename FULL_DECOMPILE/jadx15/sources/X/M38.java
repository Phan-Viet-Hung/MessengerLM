package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M38 extends X1x {
    public final int $t;

    public M38(int i) {
        this.$t = i;
    }

    public /* bridge */ /* synthetic */ void A01(Object obj, int i) {
        switch (this.$t) {
            case 0:
                XcF xcF = (XcF) obj;
                csz.A0n(xcF);
                xcF.A09((View) null);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                XcF xcF2 = (XcF) obj;
                csz.A0n(xcF2);
                xcF2.A09((View) null);
                break;
        }
    }
}
