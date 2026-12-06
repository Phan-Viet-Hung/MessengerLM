package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8B implements Runnable {
    public static final String __redex_internal_original_name = "FDSTooltipView$onAttachedToWindow$1";
    public final /* synthetic */ LBv A00;

    public N8B(LBv lBv) {
        this.A00 = lBv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LBv lBv = this.A00;
        lBv.requestLayout();
        lBv.invalidate();
    }
}
