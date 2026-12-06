package X;

import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: X.MYr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4669MYr {
    public int A00;
    public long A01;
    public Handler A02;
    public Integer A03;
    public Runnable A04;
    public List A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public static final void A00(C4669MYr c4669MYr) {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        List<ViewOnAttachStateChangeListenerC5485Mqe> list = c4669MYr.A05;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (ViewOnAttachStateChangeListenerC5485Mqe viewOnAttachStateChangeListenerC5485Mqe : list) {
                if (viewOnAttachStateChangeListenerC5485Mqe.A01 && ((lifecycle = viewOnAttachStateChangeListenerC5485Mqe.A00) == null || (currentState = lifecycle.getCurrentState()) == null || currentState.isAtLeast(Lifecycle.State.RESUMED))) {
                    if (c4669MYr.A07 || c4669MYr.A08 || c4669MYr.A06) {
                        return;
                    }
                    c4669MYr.A08 = true;
                    c4669MYr.A02.postDelayed(c4669MYr.A04, c4669MYr.A01);
                    return;
                }
            }
        }
        c4669MYr.A02.removeCallbacks(c4669MYr.A04);
        c4669MYr.A08 = false;
        c4669MYr.A06 = false;
        c4669MYr.A03 = null;
    }
}
