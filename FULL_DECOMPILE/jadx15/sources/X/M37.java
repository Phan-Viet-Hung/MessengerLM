package X;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M37 extends X1u {
    public final int $t;
    public final Object A00;

    public M37(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void A03(View view, float f) {
        0V3 r0;
        int i = this.$t;
        Object obj = this.A00;
        if (i != 0) {
            int i2 = C5984Myl.A0a;
            r0 = ((C5984Myl) obj).A0N;
        } else {
            int i3 = C5985Mym.A0l;
            r0 = ((C5985Mym) obj).A0U;
        }
        H7c h7c = (H7c) r0.getValue();
        if (h7c != null) {
            h7c.A00(f);
        }
    }

    public void A04(View view, int i) {
    }
}
