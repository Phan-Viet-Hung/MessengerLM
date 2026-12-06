package X;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7T implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ C1623L7q A00;

    public L7T(C1623L7q c1623L7q) {
        this.A00 = c1623L7q;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        C1623L7q c1623L7q = this.A00;
        View view = (View) c1623L7q.A02.get();
        if (view != null) {
            0MK r3 = c1623L7q.A01;
            ((5m0) r3.DRE()).A02(view, 1073741824, true);
            boolean z = ((5m0) r3.DRE()).A04;
            if (c1623L7q.A00 != z) {
                c1623L7q.A00 = z;
                Function1 function1 = c1623L7q.A03;
                Boolean boolValueOf = Boolean.valueOf(z);
                function1.invoke(boolValueOf);
                Dhg.A1N(boolValueOf, c1623L7q.A04, ((5m0) r3.DRE()).A00);
            }
        }
    }
}
