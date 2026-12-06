package X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Ka7 implements Runnable {
    public static final String __redex_internal_original_name = "OmnipickerRealtimeSearchViewModelController$initCommunitySize$1";
    public final /* synthetic */ KBO A00;
    public final /* synthetic */ ListenableFuture A01;

    public Ka7(KBO kbo, ListenableFuture listenableFuture) {
        this.A01 = listenableFuture;
        this.A00 = kbo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [long] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        long j;
        ?? A04 = "OmnipickerRealtimeSearchViewModelController";
        try {
            Object obj = this.A01.get();
            csz.A0a(obj);
            A04 = 001.A04(obj);
            j = A04;
        } catch (InterruptedException e) {
            e = e;
            str = "InterruptedException while fetching community size.";
            str2 = A04;
            0sS.A0N(str2, e, str);
            j = 0;
        } catch (ExecutionException e2) {
            e = e2;
            str = "ExecutionException while fetching community size.";
            str2 = A04;
            0sS.A0N(str2, e, str);
            j = 0;
        }
        this.A00.A0A = Long.valueOf(j);
    }
}
