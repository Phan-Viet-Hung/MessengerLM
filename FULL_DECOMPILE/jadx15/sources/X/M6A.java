package X;

import java.util.Collections;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M6A extends M89 {
    public static final String __redex_internal_original_name = "MEmuExtendedCaptureFragment";
    public 1Jx A00;
    public final C4688MZu A01;

    public M6A() {
        C4688MZu c4688MZu = new C4688MZu();
        c4688MZu.A03 = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c4688MZu;
    }

    @Override // X.M89, X.AbstractC1734LCd
    public C5341Mml A0C() {
        0V3 r1 = this.A05;
        Integer num = AbstractC1603L6w.A0f(r1).A04;
        Integer num2 = 0Rv.A01;
        if (num == num2) {
            return C5341Mml.A00(null, null, null, null, AbstractC1601L6u.A0v(this), C6613NOk.A01(7HS.A0v, this, 88), null, null, requireContext().getString(2132026283), null, QJa.A00, null, 1073741358, 0L, false, false, true, false, false, false, false);
        }
        C4838McU c4838McUA00 = !AbstractC1603L6w.A0f(r1).A0K ? L7H.A00(requireContext().getString(2132028358), num2, this, requireContext().getString(2132028358), 103) : null;
        return C5341Mml.A00(null, null, null, null, AbstractC1601L6u.A0v(this), C6613NOk.A01(7HS.A0v, this, 89), null, null, null, null, c4838McUA00 != null ? Collections.singletonList(c4838McUA00) : QJa.A00, null, 1073741375, 0L, false, false, true, false, false, false, false);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-948148437);
        super.onDestroyView();
        this.A00 = null;
        05s.A08(1385989441, iA02);
    }
}
