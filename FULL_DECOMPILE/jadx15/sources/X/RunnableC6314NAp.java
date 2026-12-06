package X;

/* JADX INFO: renamed from: X.NAp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6314NAp implements Runnable {
    public static final String __redex_internal_original_name = "CountdownTimerManager$maybeUpdateCountdownFuture$1";
    public final /* synthetic */ 6Bf A00;
    public final /* synthetic */ C5041Mfs A01;

    public RunnableC6314NAp(6Bf r1, C5041Mfs c5041Mfs) {
        this.A01 = c5041Mfs;
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        5nA r1;
        C5041Mfs c5041Mfs = this.A01;
        long jA00 = c5041Mfs.A01.A00(this.A00);
        if (jA00 <= 0 && (r1 = (5nA) c5041Mfs.A06.get()) != null) {
            r1.A00(new C4503MSe());
        }
        c5041Mfs.A00.A00(Long.valueOf(18k.A0E(jA00)));
    }
}
