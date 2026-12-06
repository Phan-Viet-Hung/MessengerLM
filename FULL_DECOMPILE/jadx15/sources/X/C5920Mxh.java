package X;

import android.text.Layout;
import com.facebook.rendercore.text.RCTextView;

/* JADX INFO: renamed from: X.Mxh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5920Mxh implements 52v {
    public final /* synthetic */ 2Vu A00;

    public C5920Mxh(2Vu r1) {
        this.A00 = r1;
    }

    public /* synthetic */ 2bA ARi(1RF r5, Object obj, Object obj2) {
        Layout layout;
        csz.A0o(r5);
        csz.A0n(r5);
        csz.A0o(obj);
        if ((obj instanceof RCTextView) && (layout = ((RCTextView) obj).A0C) != null) {
            2Vu r3 = this.A00;
            if (r3.getValue() == null) {
                CharSequence text = layout.getText();
                csz.A0a(text);
                Fv4.A1H(r3, QJX.A1G(text, "…") || QJX.A1G(text, "..."));
            }
        }
        return AbstractC1600L6t.A0a(C6564NMm.A05(114));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
