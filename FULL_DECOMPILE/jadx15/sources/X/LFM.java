package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.text.BetterTextView;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFM extends 38y {
    public static final String __redex_internal_original_name = "PhotoPickerTitleFragment";
    public FbUserSession A00;
    public LithoView A01;
    public InterfaceC6662NQh A02;
    public BetterTextView A03;
    public BetterTextView A04;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void A1Y(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) throws 0S4 {
        csz.A0n(layoutInflater);
        super.A1Y(bundle, layoutInflater, view, viewGroup);
        if (view != null) {
            19I r1 = Fv4.A0J();
            this.A01 = view.findViewById(2131428360);
            this.A04 = view.findViewById(2131431050);
            this.A03 = view.findViewById(2131431043);
            0MK r5 = r1.A00;
            MigColorScheme migColorSchemeA0V = HqA.A0V(r5);
            LithoView lithoView = this.A01;
            if (lithoView != null) {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                ViewOnClickListenerC5443Mpy viewOnClickListenerC5443Mpy = new ViewOnClickListenerC5443Mpy(this, 25);
                csz.A0o(migColorSchemeA0V);
                C2773LiL c2773LiL = new C2773LiL();
                c2773LiL.A01 = fbUserSession;
                c2773LiL.A02 = migColorSchemeA0V;
                c2773LiL.A00 = viewOnClickListenerC5443Mpy;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A12(c2773LiL);
            }
            MigColorScheme migColorSchemeA0V2 = HqA.A0V(r5);
            BetterTextView betterTextView = this.A03;
            if (betterTextView == null || this.A01 == null) {
                return;
            }
            ViewOnClickListenerC5443Mpy.A00(betterTextView, this, 26);
            BetterTextView betterTextView2 = this.A03;
            if (betterTextView2 != null) {
                AbstractC1601L6u.A1L(betterTextView2, migColorSchemeA0V2);
            }
            BetterTextView betterTextView3 = this.A04;
            if (betterTextView3 != null) {
                AbstractC1601L6u.A1L(betterTextView3, migColorSchemeA0V2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        csz.A0n(context);
        super.onAttach(context);
        this.A00 = Fv8.A0E(this);
        this.A02 = (InterfaceC6662NQh) context;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1927217714);
        csz.A0q(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(2132804895, viewGroup, false);
        05s.A08(259262570, iA02);
        return viewInflate;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1515984093);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A01 = null;
        this.A04 = null;
        this.A03 = null;
        05s.A08(1300298395, iA02);
    }
}
