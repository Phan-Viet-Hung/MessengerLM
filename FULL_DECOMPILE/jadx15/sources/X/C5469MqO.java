package X;

import android.view.KeyEvent;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MqO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5469MqO implements TextView.OnEditorActionListener {
    public final /* synthetic */ 2Vu A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ C3176Loq A02;

    public C5469MqO(2Vu r1, 2Vu r2, C3176Loq c3176Loq) {
        this.A02 = c3176Loq;
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        Function0 function0;
        C3176Loq c3176Loq = this.A02;
        L9P l9p = c3176Loq.A03;
        CharSequence charSequenceA04 = l9p.A04();
        if (!QJX.A19(charSequenceA04)) {
            l9p.A06();
            C6607NOe.A03(this.A00, 5);
            if (!3C9.A0J(charSequenceA04, (CharSequence) this.A01.getValue()) && (function0 = c3176Loq.A06) != null) {
                function0.invoke();
            }
            c3176Loq.A0D.invoke(charSequenceA04);
        }
        return true;
    }
}
