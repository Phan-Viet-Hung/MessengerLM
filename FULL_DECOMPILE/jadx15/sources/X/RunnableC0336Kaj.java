package X;

import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: renamed from: X.Kaj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0336Kaj implements Runnable {
    public static final String __redex_internal_original_name = "MsysLookupService$getThreadByKeyForLocalRead$1";
    public final /* synthetic */ 4qj A00;
    public final /* synthetic */ SettableFuture A01;

    public RunnableC0336Kaj(4qj r1, SettableFuture settableFuture) {
        this.A01 = settableFuture;
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A01.isCancelled()) {
            this.A00.cancel(false);
        }
    }
}
