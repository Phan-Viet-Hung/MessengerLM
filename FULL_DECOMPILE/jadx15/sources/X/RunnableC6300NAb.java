package X;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.presence.status.creation.composer.fragment.StatusComposerFragmentConfig;

/* JADX INFO: renamed from: X.NAb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6300NAb implements Runnable {
    public static final String __redex_internal_original_name = "StatusComposerFragment$showSoftInputOnFocusedBubble$listener$1$onWindowFocusChanged$1";
    public final /* synthetic */ C1791LFi A00;
    public final /* synthetic */ eqL A01;

    public RunnableC6300NAb(C1791LFi c1791LFi, eqL eql) {
        this.A00 = c1791LFi;
        this.A01 = eql;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        C1791LFi c1791LFi = this.A00;
        CallerContext callerContext = C1791LFi.A0x;
        ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener = c1791LFi.A02;
        ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener2 = this.A01;
        if (onWindowFocusChangeListener == onWindowFocusChangeListener2) {
            LithoView lithoView = c1791LFi.A08;
            if (lithoView == null) {
                csz.A0x("lithoView");
                throw 0S4.createAndThrow();
            }
            if (!lithoView.hasWindowFocus()) {
                LithoView lithoView2 = c1791LFi.A08;
                if (lithoView2 == null) {
                    csz.A0x("lithoView");
                    throw 0S4.createAndThrow();
                }
                ViewTreeObserver viewTreeObserver = lithoView2.getViewTreeObserver();
                viewTreeObserver.addOnWindowFocusChangeListener(onWindowFocusChangeListener2);
                c1791LFi.A03 = viewTreeObserver;
                return;
            }
            c1791LFi.A02 = null;
            StatusComposerFragmentConfig statusComposerFragmentConfig = c1791LFi.A0C;
            if (statusComposerFragmentConfig == null) {
                csz.A0x("config");
                throw 0S4.createAndThrow();
            }
            if (!statusComposerFragmentConfig.A0A || c1791LFi.A0N) {
                LithoView lithoView3 = c1791LFi.A08;
                if (lithoView3 == null) {
                    csz.A0x("lithoView");
                    throw 0S4.createAndThrow();
                }
                View viewFindFocus = lithoView3.findFocus();
                if (!(viewFindFocus instanceof EditText) || viewFindFocus == null) {
                    return;
                }
                InputMethodManager inputMethodManager = c1791LFi.A04;
                if (inputMethodManager == null) {
                    AbstractC1600L6t.A1G();
                    throw 0S4.createAndThrow();
                }
                inputMethodManager.showSoftInput(viewFindFocus, 1);
            }
        }
    }
}
