package X;

import android.os.SystemClock;
import android.view.animation.Interpolator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N89 implements Runnable {
    public static final String __redex_internal_original_name = "FDSProgressRingDrawable$countdownStepRunnable$1";
    public final /* synthetic */ LAS A00;

    public N89(LAS las) {
        this.A00 = las;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LAS las = this.A00;
        Interpolator interpolator = LAS.A0S;
        float fA03 = 1Zw.A03(1.0f - (SystemClock.uptimeMillis() / 0.0f), 0.0f, 1.0f);
        las.A00 = fA03;
        las.A02 = 360.0f * fA03;
        las.invalidateSelf();
        int iA05 = AbstractC1600L6t.A05(((fA03 * 100.0f) / 5.0f) - 1.0E-4f) * 5;
        if (iA05 < las.A07) {
            las.A07 = iA05;
            Function1 function1 = las.A0F;
            if (function1 != null) {
                Fv3.A1Z(function1, iA05);
            }
        }
        if (fA03 > 0.0f) {
            las.scheduleSelf(las.A0P, SystemClock.uptimeMillis());
        }
    }
}
