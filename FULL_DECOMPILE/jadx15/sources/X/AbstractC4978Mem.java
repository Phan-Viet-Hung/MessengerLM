package X;

import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: renamed from: X.Mem, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4978Mem {
    public static final DisplayMetrics A00;

    static {
        DisplayMetrics displayMetricsA0E = AbstractC1601L6u.A0E();
        csz.A0a(displayMetricsA0E);
        A00 = displayMetricsA0E;
    }

    public static final int A00(float f) {
        if (f == 0.0f) {
            return 0;
        }
        float fApplyDimension = TypedValue.applyDimension(1, f, A00);
        if (fApplyDimension <= 0.0f || fApplyDimension >= 1.0f) {
            return 1Ok.A00(fApplyDimension);
        }
        return 1;
    }
}
