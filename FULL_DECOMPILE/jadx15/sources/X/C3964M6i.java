package X;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.M6i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3964M6i extends M8N {
    public static final String __redex_internal_original_name = "FeedbackBadResultsLauncherFragment";
    public Function0 A00;
    public NTR A01;
    public final 0V3 A03 = C6558NMg.A01(this, 36);
    public final 0V3 A02 = C6558NMg.A01(this, 35);

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        C6024MzY c6024MzYA0J;
        int iA02 = 05s.A02(137715524);
        super.onDestroy();
        NTR ntr = this.A01;
        if (ntr != null && (c6024MzYA0J = A0J()) != null) {
            c6024MzYA0J.FVu(ntr);
        }
        05s.A08(-745280774, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A04(this, M87.class);
        C6024MzY c6024MzYA0J = A0J();
        if (c6024MzYA0J != null) {
            L9A l9a = new L9A(view, 4);
            this.A01 = l9a;
            c6024MzYA0J.AAK(l9a);
        }
    }
}
