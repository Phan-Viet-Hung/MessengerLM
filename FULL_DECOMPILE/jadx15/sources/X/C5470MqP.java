package X;

import android.view.KeyEvent;
import android.widget.TextView;

/* JADX INFO: renamed from: X.MqP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5470MqP implements TextView.OnEditorActionListener {
    public static final C5470MqP A00 = new C5470MqP();

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6) {
            return false;
        }
        Fv9.A0s(textView);
        textView.clearFocus();
        return true;
    }
}
