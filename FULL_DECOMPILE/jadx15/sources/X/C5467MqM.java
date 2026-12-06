package X;

import android.view.KeyEvent;
import android.widget.TextView;
import com.facebook.ui.search.SearchEditText;

/* JADX INFO: renamed from: X.MqM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5467MqM implements TextView.OnEditorActionListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ 5nA A01;
    public final /* synthetic */ SearchEditText A02;

    public C5467MqM(5nA r1, SearchEditText searchEditText, int i) {
        this.A01 = r1;
        this.A00 = i;
        this.A02 = searchEditText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        5nA r2 = this.A01;
        if (r2 != null) {
            CharSequence text = textView.getText();
            C4626MXa c4626MXa = new C4626MXa();
            c4626MXa.A00 = textView;
            c4626MXa.A01 = text;
            r2.A00(c4626MXa);
        }
        if (i != this.A00) {
            return false;
        }
        this.A02.A0A();
        return true;
    }
}
