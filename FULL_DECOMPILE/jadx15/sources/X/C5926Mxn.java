package X;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mxn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5926Mxn implements 52v {
    public final /* synthetic */ Integer A00;
    public final /* synthetic */ Function1 A01;
    public final /* synthetic */ Function1 A02;

    public C5926Mxn(Integer num, Function1 function1, Function1 function2) {
        this.A01 = function1;
        this.A00 = num;
        this.A02 = function2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.063 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* synthetic */ 2bA ARi(1RF r5, Object obj, Object obj2) throws 0Up, 063 {
        TextView textView;
        ViewOnLayoutChangeListenerC5448Mq3 viewOnLayoutChangeListenerC5448Mq3;
        csz.A0o(r5);
        View view = (View) obj;
        csz.A0n(r5);
        csz.A0o(view);
        C5413MpU c5413MpU = null;
        if (view instanceof EditText) {
            textView = (TextView) view;
            L7M l7mA00 = L7M.A00(textView, this.A02, this.A01, this.A00, 24);
            viewOnLayoutChangeListenerC5448Mq3 = new ViewOnLayoutChangeListenerC5448Mq3(l7mA00, 3);
            textView.addOnLayoutChangeListener(viewOnLayoutChangeListenerC5448Mq3);
            l7mA00.invoke();
            c5413MpU = new C5413MpU(textView, 4);
            textView.addTextChangedListener(c5413MpU);
        } else {
            textView = null;
            viewOnLayoutChangeListenerC5448Mq3 = null;
        }
        return AbstractC1600L6t.A0a(C6571NMt.A02(c5413MpU, textView, viewOnLayoutChangeListenerC5448Mq3, 56));
    }

    public /* synthetic */ boolean FsX(Object obj, Object obj2, Object obj3, Object obj4) {
        return Fv3.A1b(obj, obj2);
    }
}
