package X;

import android.view.animation.Interpolator;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: renamed from: X.N8a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6247N8a implements Runnable {
    public static final String __redex_internal_original_name = "AiBotNullStateView$startAnimatingPrompts$1$1";
    public final /* synthetic */ C1731LCa A00;

    public RunnableC6247N8a(C1731LCa c1731LCa) {
        this.A00 = c1731LCa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1731LCa c1731LCa = this.A00;
        float f = NestedScrollView.A0T;
        c1731LCa.A0L.A18((Interpolator) null, 20000, 0, ((int) c1731LCa.A03) * 20000);
    }
}
