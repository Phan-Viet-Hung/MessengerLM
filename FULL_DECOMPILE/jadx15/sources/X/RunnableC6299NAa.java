package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.presence.status.data.model.StatusElementType;

/* JADX INFO: renamed from: X.NAa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6299NAa implements Runnable {
    public static final String __redex_internal_original_name = "StatusComposerFragment$scheduleKeyboardDismissExit$runnable$1";
    public final /* synthetic */ C1791LFi A00;
    public final /* synthetic */ boolean A01;

    public RunnableC6299NAa(C1791LFi c1791LFi, boolean z) {
        this.A00 = c1791LFi;
        this.A01 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        C1791LFi c1791LFi = this.A00;
        CallerContext callerContext = C1791LFi.A0x;
        c1791LFi.A0E = null;
        if (!c1791LFi.isAdded() || c1791LFi.getActivity() == null) {
            return;
        }
        boolean z = c1791LFi.A0M;
        c1791LFi.A0M = false;
        if (AbstractC1602L6v.A0i(c1791LFi).A03 == StatusElementType.ACTIVITY) {
            if (!z) {
                C1791LFi.A06(c1791LFi).A0Z();
            }
            if (this.A01) {
                C1791LFi.A0d(c1791LFi, false);
            }
        }
    }
}
