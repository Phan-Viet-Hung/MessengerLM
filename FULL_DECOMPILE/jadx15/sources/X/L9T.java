package X;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.primitive.textinput.TextInputView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L9T implements 4Hf {
    public static final L9T A00 = new L9T();

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0q(context, 0);
        try {
            TextInputView textInputView = new TextInputView(context, null);
            textInputView.setBackgroundResource(R.color.transparent);
            return textInputView;
        } catch (NullPointerException e) {
            String message = e.getMessage();
            if (message == null || !QJX.A1K(message, "ConstantState.newDrawable", false)) {
                throw e;
            }
            View viewInflate = LayoutInflater.from(context).inflate(2132804026, (ViewGroup) null, false);
            csz.A0t(viewInflate, "null cannot be cast to non-null type com.facebook.primitive.textinput.TextInputView");
            return viewInflate;
        }
    }
}
