package X;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.view.View;
import android.widget.TextView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.primitive.textinput.TextInputView;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mpz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ViewOnFocusChangeListenerC5444Mpz implements View.OnFocusChangeListener {
    public final int $t;
    public final Object A00;

    @NeverInline
    public ViewOnFocusChangeListenerC5444Mpz(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        switch (this.$t) {
            case 0:
                1R5 r1 = new 1R5();
                csz.A0p(view);
                r1.A00 = view;
                r1.A01 = z;
                ANR.A1M(this.A00, r1);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                if (view instanceof TextInputView) {
                    if (!z) {
                        TextInputView textInputView = (TextInputView) view;
                        if (textInputView.getEllipsize() == null && L9H.A04(textInputView) && L9H.A03(textInputView)) {
                            L9H.A00(TextUtils.TruncateAt.END, (L9P) this.A00, textInputView);
                            return;
                        }
                        return;
                    }
                    TextView textView = (TextView) view;
                    L9P l9p = (L9P) this.A00;
                    csz.A0n(textView);
                    KeyListener keyListener = l9p.A00;
                    if (keyListener == null) {
                        L9R l9r = l9p.A03;
                        if (l9r == null) {
                            throw 001.A0P();
                        }
                        keyListener = l9r.A0H;
                    }
                    if (textView.getKeyListener() == keyListener && textView.getEllipsize() == null) {
                        return;
                    }
                    textView.setKeyListener(keyListener);
                    textView.setEllipsize(null);
                    textView.getExtendedPaddingTop();
                    textView.getViewTreeObserver().addOnPreDrawListener(new Sm8(textView, 2));
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (z) {
                    Fv7.A19(view, AbstractC1603L6w.A0B((Context) this.A00));
                    return;
                }
                return;
            default:
                L9M l9m = (L9M) this.A00;
                Function0 function0 = z ? l9m.A0O : l9m.A0P;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
        }
    }
}
