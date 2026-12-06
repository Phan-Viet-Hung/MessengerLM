package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.litho.LithoView;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;

/* JADX INFO: renamed from: X.N8y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6271N8y implements Runnable {
    public static final String __redex_internal_original_name = "FriendStatusViewerDelegate$onViewCreated$1";
    public final /* synthetic */ FriendStatusViewerDelegate A00;

    public RunnableC6271N8y(FriendStatusViewerDelegate friendStatusViewerDelegate) {
        this.A00 = friendStatusViewerDelegate;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        View viewFindFocus;
        FriendStatusViewerDelegate friendStatusViewerDelegate = this.A00;
        LithoView lithoView = friendStatusViewerDelegate.A08;
        if (lithoView != null) {
            lithoView.requestFocus();
        }
        LithoView lithoView2 = friendStatusViewerDelegate.A08;
        if (lithoView2 == null || (viewFindFocus = lithoView2.findFocus()) == null) {
            return;
        }
        InputMethodManager inputMethodManager = friendStatusViewerDelegate.A02;
        if (inputMethodManager == null) {
            AbstractC1600L6t.A1G();
            throw 0S4.createAndThrow();
        }
        inputMethodManager.showSoftInput(viewFindFocus, 1);
    }
}
