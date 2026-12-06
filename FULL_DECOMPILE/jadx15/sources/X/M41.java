package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M41 extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "ArtifactFragment";

    public static final C6055N0d A01(M41 m41) {
        if (m41.A0E() instanceof C6055N0d) {
            return AbstractC1735LCe.A0C(m41);
        }
        NR8 nr8A0E = m41.A0E();
        if (nr8A0E != null) {
            return new C6055N0d(nr8A0E);
        }
        throw 001.A0P();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1701893726);
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(requireContext(), mej, A01(this), A0D().A00.A00, C1618L7l.A04(this, 92)), mej);
        05s.A08(2039359475, iA02);
        return lithoViewA01;
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        int iA02 = 05s.A02(723616659);
        NT8 nt8 = A0D().A00.A02;
        if (nt8 != null) {
            nt8.EYu("ArtifactLauncher");
        }
        super.onDestroy();
        05s.A08(1256617987, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        NT8 nt8 = A0D().A00.A02;
        if (nt8 != null) {
            nt8.FGN("ArtifactLauncher");
        }
    }
}
