package X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* JADX INFO: renamed from: X.MmB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5310MmB {
    public String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final 0V3 A05;
    public final C4990Mez A06;

    public C5310MmB(String str, String str2, String str3, String str4) {
        csz.A0n(str);
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A01 = str4;
        this.A05 = 0Uz.A01(C6567NMp.A08(143));
        this.A06 = C4990Mez.A00;
    }

    public static QuickPerformanceLogger A00(C5310MmB c5310MmB) {
        return (QuickPerformanceLogger) c5310MmB.A05.getValue();
    }

    public static final void A01(C5310MmB c5310MmB, String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(c5310MmB);
        if (str2 == null) {
            str2 = "unknown";
        }
        quickPerformanceLoggerA00.markerAnnotate(325715839, str, str2);
    }

    private final void A02(String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (str2 == null) {
            str2 = "unknown";
        }
        quickPerformanceLoggerA00.markerAnnotate(325726718, str, str2);
    }

    private final void A03(String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (str2 == null) {
            str2 = "unknown";
        }
        quickPerformanceLoggerA00.markerAnnotate(325724260, str, str2);
    }

    public final void A04() {
        0V3 r3 = this.A05;
        AbstractC1600L6t.A0Y(r3).markerStart(325726718);
        AbstractC1600L6t.A0Y(r3).markerPoint(325726718, "query_begin");
        A02("entry_point", this.A02);
        A02("surface_session_id", this.A04);
        A02("bottom_sheet_session_id", this.A01);
    }

    public final void A05() {
        A00(this).markerStart(325724260);
        A08("query_begin");
        A03("entry_point", this.A02);
        A03("surface_session_id", this.A04);
        A03("bottom_sheet_session_id", this.A01);
    }

    public final void A06(String str) {
        if (str != null) {
            0V3 r3 = this.A05;
            AbstractC1600L6t.A0Y(r3).markerAnnotate(325715894, "error_message", str);
            AbstractC1600L6t.A0Y(r3).markerAnnotate(325725822, "error_message", str);
            AbstractC1600L6t.A0Y(r3).markerAnnotate(325715839, "error_message", str);
            AbstractC1600L6t.A0Y(r3).markerAnnotate(325724260, "error_message", str);
        }
        0V3 r4 = this.A05;
        AbstractC1600L6t.A0Y(r4).markerEnd(325715894, (short) 3);
        AbstractC1600L6t.A0Y(r4).markerEnd(325725822, (short) 3);
        AbstractC1600L6t.A0Y(r4).markerEnd(325715839, (short) 3);
        AbstractC1600L6t.A0Y(r4).markerEnd(325724260, (short) 3);
        this.A00 = null;
    }

    public final void A07(String str) {
        0V3 r3 = this.A05;
        AbstractC1600L6t.A0Y(r3).markerPoint(325715839, "rendered");
        AbstractC1600L6t.A0Y(r3).markerEnd(325715839, (short) 2);
        String str2 = this.A00;
        if (str2 != null && str2.equals(str)) {
            AbstractC1600L6t.A0Y(r3).markerPoint(325715894, "rendered");
            AbstractC1600L6t.A0Y(r3).markerEnd(325715894, (short) 2);
        }
        this.A00 = null;
    }

    public final void A08(String str) {
        A00(this).markerPoint(325724260, str);
    }

    public final void A09(String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (str2 == null) {
            str2 = "unknown";
        }
        quickPerformanceLoggerA00.markerAnnotate(325715894, str, str2);
    }

    public final void A0A(String str, String str2, int i) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (str2 == null) {
            str2 = "unknown";
        }
        quickPerformanceLoggerA00.markerAnnotate(325725822, i, str, str2);
    }

    public final void A0B(boolean z, String str) {
        this.A00 = str;
        A09("is_personalized", String.valueOf(z));
        0V3 r2 = this.A05;
        AbstractC1600L6t.A0Y(r2).markerPoint(325715894, "query_end");
        AbstractC1600L6t.A0Y(r2).markerPoint(325715839, "query_end");
    }
}
