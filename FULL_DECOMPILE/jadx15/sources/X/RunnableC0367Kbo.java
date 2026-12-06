package X;

/* JADX INFO: renamed from: X.Kbo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0367Kbo implements Runnable {
    public static final String __redex_internal_original_name = "DrawerListVerticalScrollListener$onScrolled$1";
    public final /* synthetic */ HwF A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public RunnableC0367Kbo(HwF hwF, boolean z, boolean z2) {
        this.A02 = z;
        this.A01 = z2;
        this.A00 = hwF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JF8 jf8;
        boolean z = this.A02;
        boolean z2 = this.A01;
        if (z) {
            jf8 = z2 ? JF8.A04 : JF8.A05;
        } else {
            jf8 = z2 ? JF8.A02 : JF8.A03;
        }
        this.A00.A01.invoke(jf8);
    }
}
