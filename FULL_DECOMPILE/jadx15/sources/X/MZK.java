package X;

import android.content.Context;
import android.os.Build;
import android.view.WindowManager;
import android.view.WindowMetrics;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZK {
    public final 0MK A00 = 18v.A00(99193);

    public final int A00(Context context, C2456LcN c2456LcN) {
        int iA08;
        int iA07;
        csz.A0n(context);
        if (Build.VERSION.SDK_INT >= 30) {
            02y r4 = 1g0.A01;
            if (AbstractC1602L6v.A0E(r4) == -1 || AbstractC1602L6v.A0D(r4) == -1) {
                Object systemService = context.getSystemService("window");
                csz.A0t(systemService, ANQ.A00(0));
                WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
                csz.A0a(currentWindowMetrics);
                iA08 = currentWindowMetrics.getBounds().width();
                iA07 = currentWindowMetrics.getBounds().height();
            } else {
                iA08 = AbstractC1602L6v.A0E(r4);
                iA07 = AbstractC1602L6v.A0D(r4);
            }
        } else {
            0MK r1 = this.A00;
            iA08 = ((SlB) 18k.A0n(r1)).A08();
            iA07 = ((SlB) 18k.A0n(r1)).A07();
        }
        return 20T.A01((Math.min(iA07, iA08) - 0AL.A00(context, 32.0f)) / c2456LcN.A00);
    }
}
