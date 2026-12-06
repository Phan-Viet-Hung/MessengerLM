package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N8f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6252N8f implements Runnable {
    public static final String __redex_internal_original_name = "StatusBarFragment$deferAudioMessageStatusBarInit$1";
    public final /* synthetic */ 1sm A00;

    public RunnableC6252N8f(1sm r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        1sm r3 = this.A00;
        if (r3.isAdded()) {
            Context contextRequireContext = r3.requireContext();
            C5787MvX c5787MvX = new C5787MvX();
            c5787MvX.A00 = contextRequireContext;
            c5787MvX.A01 = r3;
            c5787MvX.A02 = 19H.A00(165068);
            c5787MvX.A03 = 19H.A00(98907);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            r3.A06.add(c5787MvX);
            if (r3.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                c5787MvX.A8O(r3.A05);
            }
        }
    }
}
