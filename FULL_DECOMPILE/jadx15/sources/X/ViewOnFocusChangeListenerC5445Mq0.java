package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: renamed from: X.Mq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnFocusChangeListenerC5445Mq0 implements View.OnFocusChangeListener {
    public static final ViewOnFocusChangeListenerC5445Mq0 A00 = new ViewOnFocusChangeListenerC5445Mq0();

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        csz.A0p(view);
        Object systemService = view.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (!z) {
            if (inputMethodManager != null) {
                Fv7.A19(view, inputMethodManager);
            }
        } else {
            view.requestFocus();
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 0);
            }
        }
    }
}
