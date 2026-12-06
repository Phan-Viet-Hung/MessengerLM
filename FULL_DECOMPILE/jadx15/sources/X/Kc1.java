package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kc1 implements Runnable {
    public static final String __redex_internal_original_name = "SpectraAddContactsFragment$showRequestErrorSnackbar$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ J3U A01;
    public final /* synthetic */ Integer A02;

    public Kc1(View view, J3U j3u, Integer num) {
        this.A01 = j3u;
        this.A02 = num;
        this.A00 = view;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // java.lang.Runnable
    public final void run() throws 0Up {
        int i;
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
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        int iIntValue = this.A02.intValue();
        if (iIntValue == 1) {
            i = 2132038206;
        } else if (iIntValue == 2) {
            i = 2132038205;
        } else if (iIntValue == 3) {
            i = 2132038208;
        } else {
            if (iIntValue != 0) {
                throw 18k.A1A();
            }
            i = 2132038207;
        }
        HqC.A0o(j3u.A02).A05(this.A00, migColorSchemeA0H, Fv4.A0m(j3u, i));
    }
}
