package X;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8U extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "ModelSelectionLauncherFragment";
    public final String A00 = __redex_internal_original_name;
    public final 0V3 A01;

    public M8U() {
        C6562NMk c6562NMkA04 = C6562NMk.A04(this, 79);
        0V3 r3 = C6562NMk.A03(0Rv.A0C, C6562NMk.A04(this, 76), 77);
        this.A01 = AbstractC1602L6v.A0R(r3, C6562NMk.A04(r3, 78), c6562NMkA04, 18k.A1D(LD7.class), 17);
    }

    public final C5341Mml A0Q() {
        return C5341Mml.A00(null, null, null, null, AbstractC1600L6t.A0p(((AbstractC3907M3x) this).A02), null, null, MGV.A0h, null, null, null, null, 1069416437, 0L, true, false, false, false, false, true, false);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1632434840);
        super.onDestroyView();
        iPV.A00.set(false);
        05s.A08(-1198021447, iA02);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        A0N(A0Q());
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A04(this, M81.class);
    }
}
