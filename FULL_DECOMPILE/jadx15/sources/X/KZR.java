package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZR implements Runnable {
    public static final String __redex_internal_original_name = "MomentViewerFragment$onViewCreated$listener$1$1";
    public final /* synthetic */ I0h A00;

    public KZR(I0h i0h) {
        this.A00 = i0h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I0h i0h = this.A00;
        if (!i0h.A09) {
            I0h.A03(i0h).A08();
        } else {
            i0h.A09 = false;
            Kf6.A02(i0h, Fv4.A09(i0h), 4);
        }
    }
}
