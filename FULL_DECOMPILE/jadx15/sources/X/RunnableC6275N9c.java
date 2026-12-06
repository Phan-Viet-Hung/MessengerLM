package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.N9c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6275N9c implements Runnable {
    public static final String __redex_internal_original_name = "MetaAiBottomSheetContainerHolder$UnifiedWindowInsetsListener$onEnd$1";
    public final /* synthetic */ C6209N6n A00;

    public RunnableC6275N9c(C6209N6n c6209N6n) {
        this.A00 = c6209N6n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function0 function0 = this.A00.A04;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
