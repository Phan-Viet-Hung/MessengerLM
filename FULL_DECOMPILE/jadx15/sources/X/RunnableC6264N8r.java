package X;

import androidx.lifecycle.ProcessLifecycleOwner;

/* JADX INFO: renamed from: X.N8r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6264N8r implements Runnable {
    public static final String __redex_internal_original_name = "SelfStoryReactionEmitterSessionPacing$1";
    public final /* synthetic */ C5480MqZ A00;

    public RunnableC6264N8r(C5480MqZ c5480MqZ) {
        this.A00 = c5480MqZ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProcessLifecycleOwner.newInstance.getLifecycle().addObserver(this.A00);
    }
}
