package X;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L85 implements Runnable {
    public static final String __redex_internal_original_name = "CountdownTimerManager$updateCountdownFuture$1";
    public final /* synthetic */ C5041Mfs A00;

    public L85(C5041Mfs c5041Mfs) {
        this.A00 = c5041Mfs;
    }

    @Override // java.lang.Runnable
    public void run() {
        C5041Mfs c5041Mfs = this.A00;
        6Bf r9 = (6Bf) c5041Mfs.A05.get();
        if (r9 == null) {
            c5041Mfs.A00.A00(0L);
            C5041Mfs.A00(c5041Mfs);
            return;
        }
        50u r5 = c5041Mfs.A01;
        c5041Mfs.A04.set(c5041Mfs.A02.schedule(this, r5.A01(r9) ? 2147483647L : 1000L, TimeUnit.MILLISECONDS));
        long jA00 = r5.A00(r9);
        if (jA00 <= 0) {
            C5041Mfs.A00(c5041Mfs);
            5nA r1 = (5nA) c5041Mfs.A06.get();
            if (r1 != null) {
                r1.A00(new C4503MSe());
            }
        }
        c5041Mfs.A00.A00(Long.valueOf(18k.A0E(jA00)));
    }
}
