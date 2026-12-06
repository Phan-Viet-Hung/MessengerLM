package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X.M3r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3901M3r extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "EmbeddedScreensFragment";
    public boolean A00;

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-567153480);
        NR7 nr7A0D = A0D();
        this.A00 = true;
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(requireContext(), mej, A0E(), AbstractC1601L6u.A0n(this), C1618L7l.A04(nr7A0D, 118)), mej);
        05s.A08(-1202351319, iA02);
        return lithoViewA01;
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        FragmentActivity activity;
        N0G n0g;
        MLF mlf;
        int iA02 = 05s.A02(1959237557);
        if (this.A00 && (((activity = getActivity()) == null || !activity.isChangingConfigurations()) && (n0g = (N0G) ((NR7) this.A08.getValue())) != null && (mlf = n0g.A00) != null)) {
            WeakReference weakReference = AbstractC5276Ml3.A02;
            if (weakReference != null && weakReference.get() == mlf) {
                AbstractC5276Ml3.A02 = null;
                AbstractC5276Ml3.A00 = null;
                AbstractC5276Ml3.A03 = false;
                AbstractC5276Ml3.A05.clear();
                AbstractC5276Ml3.A06.incrementAndGet();
            }
            mlf.A01.Fpa((Object) null);
        }
        super.onDestroy();
        05s.A08(651351640, iA02);
    }
}
