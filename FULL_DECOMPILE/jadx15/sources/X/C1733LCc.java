package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;

/* JADX INFO: renamed from: X.LCc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1733LCc extends Fragment {
    public static final String __redex_internal_original_name = "LithoLinkFrictionWarningFragment";
    public final 0V3 A01 = XcY.A02(this, (04s) null, "link_friction_warning");
    public final LCP A00 = new LCP(this, 0);

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(364228583);
        super.onCreate(bundle);
        ((WDr) this.A01.getValue()).A07(C6557NMf.A02(this, 51));
        05s.A08(-1103343198, iA02);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(2132634473);
        LithoView lithoViewA06 = ((WDr) this.A01.getValue()).A06();
        05s.A08(-401804613, iA02);
        return lithoViewA06;
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        064.A0J(view, getString(2132017359));
        requireActivity().CSy().A04(this.A00, getViewLifecycleOwner());
    }
}
