package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N9I implements Runnable {
    public static final String __redex_internal_original_name = "ArenaLineChartView$showCrosshairRunnable$1";
    public final /* synthetic */ LC9 A00;

    public N9I(LC9 lc9) {
        this.A00 = lc9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LC9 lc9 = this.A00;
        lc9.A0M = true;
        lc9.A0N = true;
        float f = lc9.A02;
        lc9.A0F = Float.valueOf(f);
        lc9.A03 = f;
        AbstractC1602L6v.A1D(lc9, true);
        lc9.performHapticFeedback(0);
        lc9.invalidate();
    }
}
