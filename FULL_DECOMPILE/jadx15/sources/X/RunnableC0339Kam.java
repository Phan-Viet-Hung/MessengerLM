package X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* JADX INFO: renamed from: X.Kam, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0339Kam implements Runnable {
    public static final String __redex_internal_original_name = "PinnedMessagesViewData$getPinnedMessagesLiveData$1$onChanged$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ KBi A01;

    public RunnableC0339Kam(ThreadKey threadKey, KBi kBi) {
        this.A01 = kBi;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        KBi.A00(this.A00, this.A01);
    }
}
