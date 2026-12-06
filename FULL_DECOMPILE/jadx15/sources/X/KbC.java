package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KbC implements Runnable {
    public static final String __redex_internal_original_name = "PresenceGqlSubscriptionHandler$executeRecovery$1";
    public final /* synthetic */ 7LI A00;
    public final /* synthetic */ Function0 A01;

    public KbC(7LI r1, Function0 function0) {
        this.A00 = r1;
        this.A01 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        7LI r0 = this.A00;
        if (7LI.A01(r0).A02(r0.A09)) {
            this.A01.invoke();
        }
    }
}
