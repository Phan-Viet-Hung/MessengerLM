package X;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7N implements 52v {
    public final /* synthetic */ int A00;

    public L7N(int i) {
        this.A00 = i;
    }

    public /* synthetic */ 2bA ARi(1RF r3, Object obj, Object obj2) {
        csz.A0o(r3);
        View view = (View) obj;
        csz.A0n(r3);
        csz.A0o(view);
        TextView textView = (TextView) view;
        int maxLines = textView.getMaxLines();
        textView.setMaxLines(this.A00);
        return AbstractC1600L6t.A0a(L7X.A00(textView, maxLines, 24));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
