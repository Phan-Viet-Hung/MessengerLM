package X;

import android.text.Layout;
import com.facebook.rendercore.text.RCTextView;

/* JADX INFO: renamed from: X.Mxl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5924Mxl implements 52v {
    public final /* synthetic */ CharSequence A00;
    public final /* synthetic */ Hq6 A01;

    public C5924Mxl(CharSequence charSequence, Hq6 hq6) {
        this.A00 = charSequence;
        this.A01 = hq6;
    }

    public /* synthetic */ 2bA ARi(1RF r5, Object obj, Object obj2) {
        Layout layout;
        csz.A0o(r5);
        boolean zA1S = 18m.A1S(r5, obj);
        if ((obj instanceof RCTextView) && (layout = ((RCTextView) obj).A0C) != null) {
            CharSequence charSequence = this.A00;
            Hq6 hq6 = this.A01;
            CharSequence text = layout.getText();
            csz.A0a(text);
            if (QJX.A1G(text, charSequence) && hq6 != null) {
                hq6.Epg(zA1S);
            }
        }
        return AbstractC1600L6t.A0a(C1655L8w.A01(13));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
