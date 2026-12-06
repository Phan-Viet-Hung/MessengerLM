package X;

import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.N8c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6249N8c implements Runnable {
    public static final String __redex_internal_original_name = "OnScreenDwell$fire$1";
    public final /* synthetic */ C4669MYr A00;

    public RunnableC6249N8c(C4669MYr c4669MYr) {
        this.A00 = c4669MYr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        C4669MYr c4669MYr = this.A00;
        c4669MYr.A08 = false;
        Object obj = null;
        c4669MYr.A03 = null;
        List list = c4669MYr.A05;
        for (Object obj2 : list) {
            ViewOnAttachStateChangeListenerC5485Mqe viewOnAttachStateChangeListenerC5485Mqe = (ViewOnAttachStateChangeListenerC5485Mqe) obj2;
            if (viewOnAttachStateChangeListenerC5485Mqe.A01 && ((lifecycle = viewOnAttachStateChangeListenerC5485Mqe.A00) == null || (currentState = lifecycle.getCurrentState()) == null || currentState.isAtLeast(Lifecycle.State.RESUMED))) {
                if (18m.A1b(viewOnAttachStateChangeListenerC5485Mqe.A04)) {
                    obj = obj2;
                    break;
                }
            }
        }
        ViewOnAttachStateChangeListenerC5485Mqe viewOnAttachStateChangeListenerC5485Mqe2 = (ViewOnAttachStateChangeListenerC5485Mqe) obj;
        if (viewOnAttachStateChangeListenerC5485Mqe2 != null) {
            c4669MYr.A06 = true;
            viewOnAttachStateChangeListenerC5485Mqe2.A05.invoke();
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ViewOnAttachStateChangeListenerC5485Mqe) it.next()).A01 = false;
            }
        }
    }
}
