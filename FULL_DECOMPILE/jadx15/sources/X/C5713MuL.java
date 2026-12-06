package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MuL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5713MuL implements 5dU {
    public final int $t;
    public final Object A00;

    public C5713MuL(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public final void FF7(1PX r3) {
        switch (this.$t) {
            case 0:
                csz.A0n(r3);
                float fA05 = AbstractC1602L6v.A05(r3);
                View view = (View) this.A00;
                view.setScaleX(fA05);
                view.setScaleY(fA05);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(r3);
                ((T4r) this.A00).A00(001.A00(r3.A00));
                break;
            default:
                csz.A0n(r3);
                ((T4r) this.A00).A00(001.A00(r3.A00));
                break;
        }
    }
}
