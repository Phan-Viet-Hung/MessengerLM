package X;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.KeyListener;
import com.facebook.primitive.textinput.TextInputView;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9P {
    public KeyListener A00;
    public L9O A01 = new L9O();
    public TextInputView A02;
    public L9R A03;
    public CharSequence A04;
    public CharSequence A05;
    public 02y A06;

    @NeverInline
    public L9P() {
    }

    public static Boolean A00(L9P l9p) {
        return Boolean.valueOf(QJX.A19(l9p.A04()));
    }

    public static Boolean A01(Object obj) {
        return Boolean.valueOf(!QJX.A19(QJX.A0Y(((L9P) obj).A04())));
    }

    public static String A02(L9P l9p) {
        return l9p.A04().toString();
    }

    public static final void A03(L9P l9p, int i, int i2) {
        2aZ.A02((String) null);
        TextInputView textInputView = l9p.A02;
        if (textInputView != null) {
            textInputView.setSelection(i, i2);
        }
    }

    public final CharSequence A04() {
        CharSequence text;
        TextInputView textInputView = this.A02;
        return ((textInputView == null || (text = textInputView.getText()) == null) && (text = this.A05) == null) ? "" : text;
    }

    public final void A05() {
        2aZ.A02((String) null);
        TextInputView textInputView = this.A02;
        if (textInputView == null) {
            this.A04 = "";
            return;
        }
        Editable text = textInputView.getText();
        if (text != null) {
            text.clear();
        }
        this.A04 = null;
    }

    public final void A06() {
        2aZ.A02((String) null);
        TextInputView textInputView = this.A02;
        if (textInputView != null) {
            textInputView.clearFocus();
            new 0Vy(textInputView).A00.A01();
        }
    }

    public final void A07() {
        2aZ.A02((String) null);
        TextInputView textInputView = this.A02;
        if (textInputView == null || !textInputView.requestFocus()) {
            return;
        }
        new 0Vy(textInputView).A00.A02();
    }

    public final void A08(TextWatcher textWatcher) {
        csz.A0n(textWatcher);
        2aZ.A02((String) null);
        this.A01.A02.add(textWatcher);
    }

    public final void A09(TextWatcher textWatcher) {
        csz.A0n(textWatcher);
        2aZ.A02((String) null);
        this.A01.A02.remove(textWatcher);
    }

    public final void A0A(CharSequence charSequence) {
        csz.A0n(charSequence);
        2aZ.A02((String) null);
        TextInputView textInputView = this.A02;
        this.A04 = null;
        if (textInputView == null) {
            this.A04 = charSequence;
            return;
        }
        int length = textInputView.getText().length() - textInputView.getSelectionEnd();
        boolean z = textInputView.getSelectionEnd() == 0;
        textInputView.setText(charSequence);
        if (z) {
            return;
        }
        int length2 = charSequence.length();
        int length3 = charSequence.length();
        if (length2 >= length) {
            length3 -= length;
        }
        textInputView.setSelection(length3);
    }
}
