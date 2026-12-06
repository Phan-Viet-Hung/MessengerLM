package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MjV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5193MjV {
    public static final Yoq A00 = Dhh.A0z(false);

    public static final void A00(RecyclerView recyclerView) {
        InputMethodManager inputMethodManager;
        View viewFindFocus = recyclerView.findFocus();
        if (viewFindFocus instanceof EditText) {
            viewFindFocus.clearFocus();
            Object systemService = recyclerView.getContext().getSystemService("input_method");
            if (!(systemService instanceof InputMethodManager) || (inputMethodManager = (InputMethodManager) systemService) == null) {
                return;
            }
            Fv7.A19(recyclerView, inputMethodManager);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final boolean A01(1uS r2) throws 0Up {
        switch (r2.ordinal()) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 4:
            case 5:
                return true;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                return false;
            default:
                throw 18k.A1A();
        }
    }
}
