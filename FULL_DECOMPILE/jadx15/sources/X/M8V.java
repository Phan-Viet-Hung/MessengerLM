package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.meta.foa.linklauncher.FoaLinkLauncher;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8V extends AbstractC3907M3x {
    public static final String __redex_internal_original_name = "AiPlannerFragment";
    public final String A00 = __redex_internal_original_name;
    public final 0V3 A01 = C1618L7l.A03(this, 4);
    public final 0V3 A02;

    public M8V() {
        C1618L7l c1618L7lA04 = C1618L7l.A04(this, 5);
        0V3 r3 = C1618L7l.A02(0Rv.A0C, C1618L7l.A04(this, 6), 7);
        this.A02 = HqM.A00(r3, C1618L7l.A04(r3, 8), c1618L7lA04, 18k.A1D(LD6.class), 160);
    }

    public final C5341Mml A0Q() {
        String string;
        Resources resources;
        C5341Mml c5341MmlA0p = AbstractC1600L6t.A0p(((AbstractC3907M3x) this).A02);
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || (string = resources.getString(2132029702)) == null) {
            string = "";
        }
        return C5341Mml.A00(null, null, null, null, c5341MmlA0p, null, null, MGV.A0h, string, null, null, null, 1069416420, 0L, true, false, false, !((M93) A0D()).A01.A05, false, true, false);
    }

    public final void A0R(String str) {
        if (str.length() <= 0 || str.equals(18j.A00(646))) {
            return;
        }
        FoaLinkLauncher.A00.A00(requireContext(), A0F(), 0Rv.A03, 0Rv.A00, str);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A04(this, C3999M7w.class);
        A0N(A0Q());
    }
}
