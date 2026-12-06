package X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ka1 implements Runnable {
    public static final String __redex_internal_original_name = "ThreadOpenUserQueryLogger$scheduleTimeoutRunnable$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Jz8 A01;

    public Ka1(Jz8 jz8, int i) {
        this.A01 = jz8;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Jz8 jz8 = this.A01;
        QuickPerformanceLogger quickPerformanceLoggerA0D = 19I.A0D(jz8.A01);
        int i = this.A00;
        quickPerformanceLoggerA0D.markerEnd(5512986, i, (short) 113);
        jz8.A02.remove(Integer.valueOf(i));
    }
}
