package X;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8S extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "StudyQuizLauncherFragment";
    public InterfaceC6672NQs A00;
    public N5W A01;
    public final String A02 = "StudyQuiz";
    public final 0V3 A03;

    public M8S() {
        L7G l7gA03 = L7G.A03(this, 77);
        0V3 r3 = L7G.A02(0Rv.A0C, L7G.A03(this, 74), 75);
        this.A03 = HqM.A00(r3, L7G.A03(r3, 76), l7gA03, 18k.A1D(LDU.class), 151);
    }

    @Override // X.AbstractC3907M3x, X.AbstractC1735LCe
    public boolean A0I() {
        LDU.A05((LDU) this.A03.getValue(), 0Rv.A00, null);
        return true;
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            AbstractC5296Mlq.A02(null, this, M8D.class, false);
        }
        NIE.A07(this, Fv4.A09(this), 5);
    }
}
