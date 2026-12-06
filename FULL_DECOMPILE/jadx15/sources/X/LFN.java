package X;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFN extends 38y {
    public static final String __redex_internal_original_name = "AudioMessageStatusBarFragment";
    public FbUserSession A00;
    public LithoView A01;
    public final 19I A04 = Fv4.A0J();
    public final 19I A03 = 19H.A00(165068);
    public final Handler A02 = (Handler) 190.A03(16394);
    public final 8D9 A05 = (8D9) 195.A02(165346);
    public final 5y8 A06 = new 1ON(0Rv.A00);

    public void A1e(Bundle bundle) {
        this.A00 = Fv8.A0E(this);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-94405011);
        csz.A0n(layoutInflater);
        02k.A05("AudioMessageStatusBarFragment.onCreateView", -1791314866);
        try {
            super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
            LithoView lithoViewA05 = LithoView.A0F.A05(requireContext(), (LifecycleOwner) null, (1Jx) null, this.A06);
            18l.A11(lithoViewA05, -1);
            this.A01 = lithoViewA05;
            02k.A00(1393089258);
            int i = 1578287465;
            return lithoViewA05;
        } finally {
            02k.A00(-260165114);
            05s.A08(-1188098869, iA02);
        }
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(18101691);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A06.EJN(0Rv.A0C);
        this.A01 = null;
        05s.A08(854809544, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        LithoView lithoView;
        csz.A0n(view);
        02k.A05("AudioMessageStatusBarFragment.onViewCreated", 1011408386);
        try {
            super.onViewCreated(view, bundle);
            0MK r1 = this.A03.A00;
            if (((8C4) r1.get()).A02() != null && (lithoView = this.A01) != null) {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    18k.A1I();
                    throw 0S4.createAndThrow();
                }
                MigColorScheme migColorSchemeA0W = ANS.A0W(this.A04);
                8C4 r5 = (8C4) r1.get();
                NIU niuA14 = AbstractC1600L6t.A14(this, 18);
                NIU niuA15 = AbstractC1600L6t.A14(this, 19);
                NIU niuA16 = AbstractC1600L6t.A14(this, 20);
                Handler handler = this.A02;
                csz.A0o(migColorSchemeA0W);
                csz.A0f(r5);
                csz.A0j(handler);
                C3394LsM c3394LsM = new C3394LsM();
                c3394LsM.A01 = fbUserSession;
                c3394LsM.A03 = migColorSchemeA0W;
                c3394LsM.A02 = r5;
                c3394LsM.A06 = niuA14;
                c3394LsM.A05 = niuA15;
                c3394LsM.A04 = niuA16;
                c3394LsM.A00 = handler;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A12(c3394LsM);
            }
            02k.A00(-46601709);
        } catch (Throwable th) {
            02k.A00(1416111670);
            throw th;
        }
    }
}
