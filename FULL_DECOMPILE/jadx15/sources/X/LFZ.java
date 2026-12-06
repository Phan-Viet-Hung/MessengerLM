package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFZ extends 38y implements 5hY, 0I3 {
    public static final String __redex_internal_original_name = "AiBotImmersivePreviewTabFragment";
    public LithoView A00;
    public LithoView A01;
    public C3824LzM A02;
    public final 19I A03 = Fv4.A0J();
    public final 19I A04;
    public final 0V3 A05;
    public final 0V3 A06;
    public final 0V3 A07;

    public LFZ() {
        Integer num = 0Rv.A0C;
        this.A06 = C6557NMf.A01(num, this, 160);
        this.A05 = C6557NMf.A01(num, this, 159);
        C6557NMf c6557NMfA02 = C6557NMf.A02(this, 167);
        0V3 r3 = C6557NMf.A01(num, C6557NMf.A02(this, 164), 165);
        this.A07 = Fv6.A0B(r3, C6557NMf.A02(r3, 166), c6557NMfA02, 18k.A1D(AiBotImmersivePreviewTabViewModel.class), 14);
        this.A04 = AbstractC1604L6x.A0D(this.A06, 131297);
    }

    public void A1e(Bundle bundle) {
        1s7.A00(this, new Nee(this, 0));
    }

    public boolean EPP() {
        return false;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1079418305);
        csz.A0q(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(2132803673, viewGroup, false);
        viewInflate.setBackgroundColor(ANS.A0W(this.A03).DCs());
        this.A01 = viewInflate.requireViewById(2131431154);
        this.A00 = viewInflate.requireViewById(2131431152);
        05s.A08(-1295474196, iA02);
        return viewInflate;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-962407726);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A01 = null;
        this.A02 = null;
        this.A00 = null;
        05s.A08(1209130970, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        C3824LzM c3824LzM;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            this.A02 = new C3824LzM(lithoView, this);
        }
        LithoView lithoView2 = this.A01;
        if (lithoView2 != null && (c3824LzM = this.A02) != null) {
            FbUserSession fbUserSessionA0E = Fv3.A0E(this.A06);
            MigColorScheme migColorSchemeA0W = ANS.A0W(this.A03);
            AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.A07.getValue();
            18m.A1A(fbUserSessionA0E, migColorSchemeA0W, aiBotImmersivePreviewTabViewModel);
            C2843LjT c2843LjT = new C2843LjT();
            c2843LjT.A00 = fbUserSessionA0E;
            c2843LjT.A03 = migColorSchemeA0W;
            c2843LjT.A02 = aiBotImmersivePreviewTabViewModel;
            c2843LjT.A01 = c3824LzM;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView2.A12(c2843LjT);
        }
        LithoView lithoView3 = this.A00;
        if (lithoView3 != null) {
            FbUserSession fbUserSessionA0E2 = Fv3.A0E(this.A06);
            MigColorScheme migColorSchemeA0W2 = ANS.A0W(this.A03);
            AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel2 = (AiBotImmersivePreviewTabViewModel) this.A07.getValue();
            C6557NMf c6557NMfA02 = C6557NMf.A02(this, 161);
            C6557NMf c6557NMfA03 = C6557NMf.A02(this, 162);
            C6557NMf c6557NMfA04 = C6557NMf.A02(this, 163);
            18m.A1A(fbUserSessionA0E2, migColorSchemeA0W2, aiBotImmersivePreviewTabViewModel2);
            C2991Llr c2991Llr = new C2991Llr();
            c2991Llr.A00 = fbUserSessionA0E2;
            c2991Llr.A02 = migColorSchemeA0W2;
            c2991Llr.A01 = aiBotImmersivePreviewTabViewModel2;
            c2991Llr.A04 = c6557NMfA02;
            c2991Llr.A03 = c6557NMfA03;
            c2991Llr.A05 = c6557NMfA04;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView3.A12(c2991Llr);
        }
        L8I.A0T(this, Fv4.A09(this), 9);
        0V3 r1 = this.A06;
        5Mb.A00(Fv3.A0E(r1)).A01(requireContext(), 7HZ.A0W, Fv3.A0E(r1));
    }
}
