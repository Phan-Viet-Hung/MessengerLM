package X;

import com.facebook.messaging.msys.thread.aibot.nullstate.creator.AiBotThreadNullStateCreator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8X implements Runnable {
    public static final String __redex_internal_original_name = "AiBotThreadNullStateCreator$setupScrollingLayout$1";
    public final /* synthetic */ AiBotThreadNullStateCreator A00;

    public N8X(AiBotThreadNullStateCreator aiBotThreadNullStateCreator) {
        this.A00 = aiBotThreadNullStateCreator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LCA lca;
        AiBotThreadNullStateCreator aiBotThreadNullStateCreator = this.A00;
        if (!aiBotThreadNullStateCreator.A0f || (lca = ((AlP) aiBotThreadNullStateCreator).A01) == null) {
            return;
        }
        lca.post(new N8Y(aiBotThreadNullStateCreator));
    }
}
