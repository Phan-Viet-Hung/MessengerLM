package X;

import android.content.Context;
import android.widget.Scroller;

/* JADX INFO: renamed from: X.MsH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5585MsH implements YdK {
    public final Scroller A00;
    public final Scroller A01;
    public final Scroller A02;

    public C5585MsH(Context context) {
        csz.A0n(context);
        this.A02 = new Scroller(context, 7YF.A02.value);
        this.A01 = new Scroller(context, 7YF.A03.value);
        this.A00 = new Scroller(context, 7YF.A08.value);
    }

    public int BYU(Integer num) {
        Integer num2;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            num2 = iIntValue != 1 ? 0Rv.A0j : 0Rv.A1G;
        } else {
            num2 = 0Rv.A15;
        }
        return AbstractC4469MQu.A00(num2);
    }

    public Scroller Cy5(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            return iIntValue != 1 ? this.A00 : this.A01;
        }
        return this.A02;
    }
}
