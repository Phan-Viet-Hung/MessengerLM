package X;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MqN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5468MqN implements TextView.OnEditorActionListener {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C5468MqN(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        L9P l9p;
        switch (this.$t) {
            case 0:
                if (i != 6) {
                    return false;
                }
                Rs0.A01((View) this.A00, (MsgrQuicksnapComposerFragment) this.A01);
                return true;
            case TonePalette.NEUTRAL /* 1 */:
                String strA12 = 4HW.A12(textView.getText().toString());
                Vl4 vl4 = ((Tjm) this.A01).A00;
                if (vl4 == null || i != 3) {
                    return false;
                }
                vl4.F3m(strA12);
                InputMethodManager inputMethodManager = (InputMethodManager) Fv3.A06(this.A00).getSystemService("input_method");
                if (inputMethodManager == null) {
                    return true;
                }
                inputMethodManager.hideSoftInputFromWindow(textView.getWindowToken(), 0);
                return true;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0p(textView);
                if (!C3735Lxu.A04(textView, i)) {
                    return false;
                }
                Ssq.A03((Vln) this.A01, (9Ae) this.A00).A05();
                return true;
            case 3:
                LD1 ld1 = ((C2707LhH) this.A01).A01;
                CharSequence charSequenceA04 = ((L9P) this.A00).A04();
                csz.A0n(charSequenceA04);
                ld1.A01(null, null, 4HW.A12(charSequenceA04));
                return true;
            case 4:
                LCo lCo = ((C2712LhM) this.A01).A01;
                l9p = (L9P) this.A00;
                lCo.A02(l9p.A04());
                l9p.A05();
                break;
            case 5:
                if (keyEvent != null && keyEvent.getAction() != 0) {
                    return false;
                }
                Function1 function1 = ((C3060Lmy) this.A01).A03;
                l9p = (L9P) this.A00;
                function1.invoke(L9P.A02(l9p));
                break;
                break;
            default:
                return false;
        }
        l9p.A06();
        return true;
    }
}
