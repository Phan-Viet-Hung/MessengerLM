package X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;

/* JADX INFO: renamed from: X.Ml6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5279Ml6 {
    public int A00;
    public boolean A01;
    public boolean A02;
    public final QuickPerformanceLogger A03 = QuickPerformanceLoggerProvider.getQPLInstance();

    public static final void A00(C5279Ml6 c5279Ml6, String str) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (!c5279Ml6.A02 || (quickPerformanceLogger = c5279Ml6.A03) == null) {
            return;
        }
        quickPerformanceLogger.markerPoint(814287459, c5279Ml6.A00, str);
    }

    public static final void A01(C5279Ml6 c5279Ml6, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (!c5279Ml6.A02 || (quickPerformanceLogger = c5279Ml6.A03) == null) {
            return;
        }
        quickPerformanceLogger.markerAnnotate(814287459, c5279Ml6.A00, str, str2);
    }

    public static final void A02(C5279Ml6 c5279Ml6, short s) {
        if (!c5279Ml6.A02 || c5279Ml6.A01) {
            return;
        }
        c5279Ml6.A01 = true;
        c5279Ml6.A02 = false;
        QuickPerformanceLogger quickPerformanceLogger = c5279Ml6.A03;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(814287459, c5279Ml6.A00, s);
        }
    }
}
