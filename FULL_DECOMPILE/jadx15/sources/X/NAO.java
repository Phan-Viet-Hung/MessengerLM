package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NAO implements Runnable {
    public static final String __redex_internal_original_name = "OmnipickerSearchEditTextKt$postShowKeyboard$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ InputMethodManager A01;

    public NAO(View view, InputMethodManager inputMethodManager) {
        this.A00 = view;
        this.A01 = inputMethodManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.A00;
        InputMethodManager inputMethodManager = this.A01;
        view.requestFocus();
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 0);
        }
    }
}
