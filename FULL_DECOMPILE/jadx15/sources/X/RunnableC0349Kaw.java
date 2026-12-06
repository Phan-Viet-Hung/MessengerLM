package X;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: renamed from: X.Kaw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0349Kaw implements Runnable {
    public static final String __redex_internal_original_name = "SocialInboxGraphQLFetcher$genSocialInboxCueResponse$1";
    public final /* synthetic */ ListenableFuture A00;
    public final /* synthetic */ SettableFuture A01;

    public RunnableC0349Kaw(ListenableFuture listenableFuture, SettableFuture settableFuture) {
        this.A01 = settableFuture;
        this.A00 = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A01.isCancelled()) {
            this.A00.cancel(true);
        }
    }
}
