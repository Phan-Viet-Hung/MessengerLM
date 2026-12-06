package X;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function3;

/* JADX INFO: renamed from: X.MqL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5466MqL implements TextView.OnEditorActionListener {
    public final int $t;
    public final Object A00;

    public C5466MqL(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final /* synthetic */ boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        InputMethodManager inputMethodManager;
        switch (this.$t) {
            case 0:
                return 001.A1V(((Function3) this.A00).invoke(textView, Integer.valueOf(i), keyEvent));
            case TonePalette.NEUTRAL /* 1 */:
                if (i != 6) {
                    return false;
                }
                View view = (View) this.A00;
                Object systemService = view.getContext().getSystemService("input_method");
                if (!(systemService instanceof InputMethodManager) || (inputMethodManager = (InputMethodManager) systemService) == null) {
                    return false;
                }
                Fv7.A19(view, inputMethodManager);
                return false;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ((L9M) this.A00).A02.onEditorAction(textView, i, keyEvent);
            case 3:
                ((L9P) this.A00).A06();
                return false;
            case 4:
                C3464LtU c3464LtU = (C3464LtU) this.A00;
                c3464LtU.A08.invoke(new N2Y(c3464LtU.A03.A00, c3464LtU.A01.A04()));
                return true;
            default:
                4HW.A1R(this.A00);
                return true;
        }
    }
}
