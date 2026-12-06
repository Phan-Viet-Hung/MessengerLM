package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBK implements Runnable {
    public static final String __redex_internal_original_name = "HostOwnedCaptionDeckComponent$render$4$removeOutgoingCaption$1";
    public final /* synthetic */ 2Vu A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ String A02;

    public NBK(2Vu r1, 2Vu r2, String str) {
        this.A00 = r1;
        this.A01 = r2;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        2Vu r1 = this.A00;
        String str = this.A02;
        NOJ.A00(r1, str, 15);
        NOJ.A00(this.A01, str, 16);
    }
}
