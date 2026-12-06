package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.io.Serializable;

/* JADX INFO: renamed from: X.LFl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1793LFl extends 38y implements 0I3 {
    public static final String __redex_internal_original_name = "UGCAiSearchFragment";
    public LithoView A00;
    public C3822LzK A01;
    public final 19I A04;
    public final NTE A05;
    public final 0V3 A06;
    public final 0V3 A07;
    public final 19I A03 = Fv4.A0J();
    public final 19I A02 = Fv4.A0G();

    public C1793LFl() {
        Integer num = 0Rv.A0C;
        this.A06 = C6557NMf.A01(num, this, 127);
        C6557NMf c6557NMfA02 = C6557NMf.A02(this, 131);
        0V3 r3 = C6557NMf.A01(num, C6557NMf.A02(this, 128), 129);
        this.A07 = Fv6.A0B(r3, C6557NMf.A02(r3, 130), c6557NMfA02, 18k.A1D(C1741LCm.class), 7);
        this.A04 = 19h.A00(100295);
        this.A05 = new KO4(this, 0);
    }

    public static final 7HZ A01(C1793LFl c1793LFl) {
        Bundle bundle = ((Fragment) c1793LFl).mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable(4HV.A00(1090)) : null;
        if (serializable instanceof 7HZ) {
            return (7HZ) serializable;
        }
        return null;
    }

    public static final void A02(C1793LFl c1793LFl) {
        View view = ((Fragment) c1793LFl).mView;
        if (view != null) {
            Fv7.A19(view, AbstractC1603L6w.A0B(view.getContext()));
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1717923763);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        frameLayout.setClickable(true);
        LithoView lithoViewA0G = Fv5.A0G(contextRequireContext);
        this.A00 = lithoViewA0G;
        frameLayout.addView(lithoViewA0G);
        05s.A08(56441047, iA02);
        return frameLayout;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(938698547);
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        this.A00 = null;
        05s.A08(-672895405, iA02);
    }

    public void onResume() {
        int iA02 = 05s.A02(1935538595);
        super/*androidx.fragment.app.Fragment*/.onResume();
        View view = ((Fragment) this).mView;
        if (view != null) {
            view.requestFocus();
        }
        05s.A08(-985757023, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        A02(this);
        5KX r5 = 2C2.A00(view);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0E = Fv3.A0E(this.A06);
        0YG r2 = ((Fragment) this).mFragmentManager;
        csz.A0a(r2);
        this.A01 = new C3822LzK(contextRequireContext, r2, A01(this), fbUserSessionA0E, r5, (InterfaceC6723NSr) null, (C5334Mme) 19I.A0F(this.A04), "UGCAiSearchFragment.listener_key", __redex_internal_original_name);
        ((C1741LCm) this.A07.getValue()).A01(getViewLifecycleOwner());
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        L8I l8iA0R = L8I.A0R(this, null, 4);
        1Eu r3 = 1Eu.A00;
        L8I.A0S(this, r3, Fv9.A0H(this, r3, l8iA0R, lifecycleScope), 5);
    }
}
