package X;

import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KaQ implements Runnable {
    public static final String __redex_internal_original_name = "OpenMsysSharedMediaDataSource$loadSnapshot$3";
    public final /* synthetic */ 4qj A00;
    public final /* synthetic */ SettableFuture A01;

    public KaQ(4qj r1, SettableFuture settableFuture) {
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
