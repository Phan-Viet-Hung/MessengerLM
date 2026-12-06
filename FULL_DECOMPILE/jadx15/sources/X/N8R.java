package X;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class N8R implements Runnable {
    public static final String __redex_internal_original_name = "CloseFriendsInFeedInstantNuxDwell$updateTimer$qualify$1";
    public final /* synthetic */ C4664MYm A00;

    public N8R(C4664MYm c4664MYm) {
        this.A00 = c4664MYm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4664MYm c4664MYm = this.A00;
        c4664MYm.A01 = null;
        Function0 function0 = c4664MYm.A02;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
