package X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.primitive.textinput.TextInputView;
import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: renamed from: X.Mpd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5422Mpd implements TextWatcher {
    public float A00;
    public int A01;
    public final TextInputView A02;
    public final fum A03;

    public C5422Mpd(TextInputView textInputView, fum fumVar) {
        this.A02 = textInputView;
        this.A03 = fumVar;
        this.A01 = textInputView.getLineCount();
        this.A00 = textInputView.getTextSize();
    }

    public static final void A00(C5422Mpd c5422Mpd) {
        TextInputView textInputView = c5422Mpd.A02;
        if (textInputView.getLineCount() == c5422Mpd.A01 && textInputView.getTextSize() == c5422Mpd.A00) {
            return;
        }
        Dhg.A1N(Integer.valueOf(c5422Mpd.A01), c5422Mpd.A03, textInputView.getLineCount());
        c5422Mpd.A01 = textInputView.getLineCount();
        c5422Mpd.A00 = textInputView.getTextSize();
    }

    @Override // android.text.TextWatcher
    @NeverInline
    public void afterTextChanged(Editable editable) {
        TextInputView textInputView = this.A02;
        if (textInputView.getLayout() == null) {
            textInputView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5448Mq3(this, 5));
        } else {
            A00(this);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
