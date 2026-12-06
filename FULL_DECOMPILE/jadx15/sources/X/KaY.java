package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaY implements Runnable {
    public static final String __redex_internal_original_name = "MessengerSupportInboxItemDetailFragment$refresh$1";
    public final /* synthetic */ J3R A00;
    public final /* synthetic */ boolean A01;

    public KaY(J3R j3r, boolean z) {
        this.A00 = j3r;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        J3R j3r = this.A00;
        if (j3r.isAdded()) {
            if (this.A01) {
                j3r.A06.A08(true);
            }
            j3r.A00++;
            j3r.A1q();
        }
    }
}
