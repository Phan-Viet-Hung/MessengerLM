package X;

/* JADX INFO: renamed from: X.NBd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6328NBd implements Runnable {
    public static final String __redex_internal_original_name = "NTSwitchComponentSpec$1";
    public final /* synthetic */ Sui A00;
    public final /* synthetic */ Vln A01;
    public final /* synthetic */ 9Ae A02;
    public final /* synthetic */ boolean A03;

    public RunnableC6328NBd(Sui sui, Vln vln, 9Ae r3, boolean z) {
        this.A00 = sui;
        this.A03 = z;
        this.A01 = vln;
        this.A02 = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A05(this.A02, Boolean.valueOf(this.A03), "NTSwitchComponent.onSwitchChange", 57, this.A01.BH7());
    }
}
