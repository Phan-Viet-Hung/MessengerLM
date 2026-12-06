package X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.MmT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5324MmT {
    public final C4846Mcd A04;
    public final QuickPerformanceLogger A00 = QuickPerformanceLoggerProvider.getQPLInstance();
    public final AtomicBoolean A03 = 4HW.A1B(false);
    public final AtomicBoolean A01 = 4HW.A1B(false);
    public final AtomicBoolean A02 = 4HW.A1B(false);

    public C5324MmT(C4846Mcd c4846Mcd) {
        this.A04 = c4846Mcd;
    }

    public static final void A00(C5324MmT c5324MmT) {
        QuickPerformanceLogger quickPerformanceLogger = c5324MmT.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(325713921, (short) 3);
        }
    }

    public static final void A01(C5324MmT c5324MmT) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (c5324MmT.A03.get() || (quickPerformanceLogger = c5324MmT.A00) == null) {
            return;
        }
        quickPerformanceLogger.markerEnd(325720704, (short) 3);
    }

    public static final void A02(C5324MmT c5324MmT, String str) {
        QuickPerformanceLogger quickPerformanceLogger = c5324MmT.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(325713921, str);
        }
    }

    public static final void A03(C5324MmT c5324MmT, String str) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (c5324MmT.A03.get() || (quickPerformanceLogger = c5324MmT.A00) == null) {
            return;
        }
        quickPerformanceLogger.markerPoint(325720704, str);
    }

    public static final void A04(C5324MmT c5324MmT, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger = c5324MmT.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(325713921, str, str2);
        }
    }

    public static final void A05(C5324MmT c5324MmT, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLogger;
        if (c5324MmT.A03.get() || (quickPerformanceLogger = c5324MmT.A00) == null) {
            return;
        }
        quickPerformanceLogger.markerAnnotate(325720704, str, str2);
    }

    public final void A06() {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(325713921);
        }
        A02(this, "query_begin");
        C4846Mcd c4846Mcd = this.A04;
        A04(this, "bottom_sheet_session_id", c4846Mcd.A07);
        A04(this, "surface_session_id", c4846Mcd.A0A);
        A04(this, "entry_point", 4HW.A15(AbstractC4964MeY.A01(c4846Mcd.A05)));
        String str = c4846Mcd.A08;
        if (str == null) {
            str = "";
        }
        A04(this, "sub_entry_point", str);
        if (this.A03.get()) {
            return;
        }
        A03(this, "query_begin");
    }

    public final void A07() {
        if (this.A03.get()) {
            return;
        }
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerStart(325720704);
        }
        C4846Mcd c4846Mcd = this.A04;
        A05(this, "bottom_sheet_session_id", c4846Mcd.A07);
        A05(this, "surface_session_id", c4846Mcd.A0A);
        A05(this, "entry_point", 4HW.A15(AbstractC4964MeY.A01(c4846Mcd.A05)));
        String str = c4846Mcd.A08;
        if (str == null) {
            str = "";
        }
        A05(this, "sub_entry_point", str);
    }
}
