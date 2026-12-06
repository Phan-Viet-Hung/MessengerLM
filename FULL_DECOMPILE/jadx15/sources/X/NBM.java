package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NBM implements Runnable {
    public static final String __redex_internal_original_name = "AiHomeAutoplayCoordinator$switchAutoplayTo$1";
    public final /* synthetic */ C5304Mm0 A00;
    public final /* synthetic */ C6236N7p A01;
    public final /* synthetic */ C4657MYf A02;

    public NBM(C5304Mm0 c5304Mm0, C6236N7p c6236N7p, C4657MYf c4657MYf) {
        this.A00 = c5304Mm0;
        this.A02 = c4657MYf;
        this.A01 = c6236N7p;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5304Mm0 c5304Mm0 = this.A00;
        if (c5304Mm0.A02 && c5304Mm0.A01 == null) {
            C4657MYf c4657MYf = this.A02;
            c4657MYf.A02.A03(001.A0L());
            c4657MYf.A01.A00();
            C6236N7p c6236N7p = this.A01;
            c5304Mm0.A01 = c6236N7p;
            C5126MhQ c5126MhQ = c5304Mm0.A00;
            c5304Mm0.A00 = C5126MhQ.A00(c6236N7p, null, c5126MhQ.A02, c5126MhQ.A03);
        }
    }
}
