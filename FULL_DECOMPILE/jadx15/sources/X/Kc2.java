package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kc2 implements Runnable {
    public static final String __redex_internal_original_name = "SpectraAddContactsFragment$showRequestSentSnackbar$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ J3U A01;
    public final /* synthetic */ String A02;

    public Kc2(View view, J3U j3u, String str) {
        this.A01 = j3u;
        this.A00 = view;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputMethodManager inputMethodManager;
        J3U j3u = this.A01;
        if (!j3u.isAdded() || j3u.isStateSaved()) {
            return;
        }
        View view = ((Fragment) j3u).mView;
        if (view != null) {
            Object systemService = j3u.requireContext().getSystemService("input_method");
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                Fv7.A19(view, inputMethodManager);
            }
        }
        HqC.A0o(j3u.A02).A02(new KAP(this.A02, j3u, 6), this.A00, 18m.A0H(), (X1x) null, Fv4.A0m(j3u, 2132038211), j3u.getString(2132038212), 0);
    }
}
