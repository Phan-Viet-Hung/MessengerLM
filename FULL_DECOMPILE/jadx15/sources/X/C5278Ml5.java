package X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;

/* JADX INFO: renamed from: X.Ml5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5278Ml5 {
    public int A00;
    public boolean A01;
    public boolean A02;
    public final QuickPerformanceLogger A03 = QuickPerformanceLoggerProvider.getQPLInstance();

    public static final void A00(C5278Ml5 c5278Ml5, String str) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (!c5278Ml5.A02 || (quickPerformanceLogger = c5278Ml5.A03) == null) {
            return;
        }
        quickPerformanceLogger.markerPoint(814298364, c5278Ml5.A00, str);
    }

    public static final void A01(C5278Ml5 c5278Ml5, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (!c5278Ml5.A02 || (quickPerformanceLogger = c5278Ml5.A03) == null) {
            return;
        }
        quickPerformanceLogger.markerAnnotate(814298364, c5278Ml5.A00, str, str2);
    }

    public static final void A02(C5278Ml5 c5278Ml5, short s) {
        if (c5278Ml5.A01) {
            return;
        }
        QuickPerformanceLogger quickPerformanceLogger = c5278Ml5.A03;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(814298364, c5278Ml5.A00, s);
        }
        c5278Ml5.A02 = false;
        c5278Ml5.A01 = true;
    }
}
