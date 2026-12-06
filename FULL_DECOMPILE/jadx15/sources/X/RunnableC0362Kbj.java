package X;

import com.facebook.messaging.montage.viewer.activenowmidcard.ActiveNowStoryCardLoader;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.Kbj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0362Kbj implements Runnable {
    public static final String __redex_internal_original_name = "ActiveNowStoryCardLoader$awaitFinalResult$2$1$1";
    public final /* synthetic */ 1nk A00;
    public final /* synthetic */ ActiveNowStoryCardLoader A01;
    public final /* synthetic */ AtomicBoolean A02;

    public RunnableC0362Kbj(1nk r1, ActiveNowStoryCardLoader activeNowStoryCardLoader, AtomicBoolean atomicBoolean) {
        this.A01 = activeNowStoryCardLoader;
        this.A00 = r1;
        this.A02 = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActiveNowStoryCardLoader activeNowStoryCardLoader = this.A01;
        1nk r1 = this.A00;
        if (18m.A1Z(this.A02)) {
            r1.A01 = null;
        }
        r1.AUy(activeNowStoryCardLoader.A00);
    }
}
