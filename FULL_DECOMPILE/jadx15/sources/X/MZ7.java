package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MZ7 {
    public final void A00(Fragment fragment, Function0 function0, Function0 function1) {
        InputMethodManager inputMethodManager;
        fragment.getParentFragmentManager().A1P(new C5478MqX(function0, 13), fragment, "creation_result_key");
        fragment.getParentFragmentManager().A1P(new C5478MqX(function1, 14), fragment, "cancel_result_key");
        View view = fragment.mView;
        if (view != null) {
            Object systemService = view.getContext().getSystemService("input_method");
            if (!(systemService instanceof InputMethodManager) || (inputMethodManager = (InputMethodManager) systemService) == null) {
                return;
            }
            Fv7.A19(view, inputMethodManager);
        }
    }
}
