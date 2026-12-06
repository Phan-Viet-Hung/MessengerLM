package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KZV implements Runnable {
    public static final String __redex_internal_original_name = "ProfileThreadSummaryHydrationController$timeoutRunnable$1";
    public final /* synthetic */ JVC A00;

    public KZV(JVC jvc) {
        this.A00 = jvc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JVC jvc = this.A00;
        if (jvc.A0B || jvc.A0A || jvc.A0D) {
            return;
        }
        jvc.A0D = true;
        jvc.A05.invoke();
    }
}
