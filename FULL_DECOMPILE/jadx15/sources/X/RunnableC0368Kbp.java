package X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* JADX INFO: renamed from: X.Kbp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0368Kbp implements Runnable {
    public static final String __redex_internal_original_name = "ArmadilloThreadViewLauncher$launchThreadView$1$1$onSuccess$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ 1hs A01;
    public final /* synthetic */ ThreadViewParams A02;

    public RunnableC0368Kbp(ThreadKey threadKey, 1hs r2, ThreadViewParams threadViewParams) {
        this.A01 = r2;
        this.A02 = threadViewParams;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        1hs r3 = this.A01;
        5mI r2 = new 5mI();
        ThreadViewParams threadViewParams = this.A02;
        r2.A01(threadViewParams);
        ThreadKey threadKey = this.A00;
        if (threadKey == null) {
            threadKey = threadViewParams.A0A;
        }
        r2.A00(threadKey);
        r3.A00(new ThreadViewParams(r2));
    }
}
