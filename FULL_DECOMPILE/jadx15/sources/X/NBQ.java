package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBQ implements Runnable {
    public static final String __redex_internal_original_name = "NTFDSToggleActionAdapter$clickHandlerForAction$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Sui A01;
    public final /* synthetic */ 9Ae A02;
    public final /* synthetic */ boolean A03;

    public NBQ(Sui sui, 9Ae r2, int i, boolean z) {
        this.A01 = sui;
        this.A03 = z;
        this.A00 = i;
        this.A02 = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A05(this.A02, Boolean.valueOf(this.A03), "NTFDSToggleActionAdapter.dispatchOnEvent", 52, this.A00);
    }
}
