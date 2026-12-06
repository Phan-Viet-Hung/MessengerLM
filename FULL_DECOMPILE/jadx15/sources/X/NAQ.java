package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAQ implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapCornerPeekComponent$render$10$1$1";
    public final /* synthetic */ 2np A00;
    public final /* synthetic */ 2Vu A01;

    public NAQ(2np r1, 2Vu r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        2np r0 = this.A00;
        2Vu r1 = this.A01;
        if (r0 != null) {
            r0.A01();
        } else {
            if (4HX.A1X(r1)) {
                return;
            }
            AbstractC1603L6w.A1M(r1, 86);
        }
    }
}
