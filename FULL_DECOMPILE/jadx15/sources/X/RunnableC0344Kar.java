package X;

/* JADX INFO: renamed from: X.Kar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0344Kar implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapComposerArchiveHandoff$holdComposerOnceCovered$1";
    public final /* synthetic */ Rjg A00;
    public final /* synthetic */ Runnable A01;

    public RunnableC0344Kar(Rjg rjg, Runnable runnable) {
        this.A00 = rjg;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rjg rjg = this.A00;
        Runnable runnable = rjg.A07;
        Runnable runnable2 = this.A01;
        if (runnable == runnable2) {
            rjg.A00.postDelayed(runnable2, 500L);
        }
    }
}
