package X;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: X.Mfs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5041Mfs {
    public 1PX A00;
    public 50u A01;
    public ScheduledExecutorService A02;
    public AtomicBoolean A03;
    public AtomicReference A04;
    public AtomicReference A05;
    public AtomicReference A06;

    public static final void A00(C5041Mfs c5041Mfs) {
        Future future = (Future) c5041Mfs.A04.getAndSet(null);
        if (future != null) {
            future.cancel(false);
        }
    }

    public static final void A01(C5041Mfs c5041Mfs) {
        A00(c5041Mfs);
        6Bf r1 = (6Bf) c5041Mfs.A05.get();
        if (r1 == null || c5041Mfs.A01.A01(r1)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() % 1000;
        c5041Mfs.A04.set(c5041Mfs.A02.schedule(new L85(c5041Mfs), jCurrentTimeMillis, TimeUnit.MILLISECONDS));
    }
}
