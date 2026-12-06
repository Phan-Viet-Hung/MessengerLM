package com.facebook.xapp.messaging.contextmenu.fragment;

import X.05s;
import X.0MK;
import X.0S4;
import X.0YG;
import X.18k;
import X.18w;
import X.19I;
import X.19h;
import X.1PS;
import X.1uA;
import X.1xt;
import X.551;
import X.5W3;
import X.C2389LbC;
import X.C3049Lmn;
import X.C3417Lsj;
import X.Fv5;
import X.Fv8;
import X.ViewOnClickListenerC5443Mpy;
import X.csz;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.navigation.statusbar.StatusBarUtil;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractContextMenuFragment extends 551 {
    public FbUserSession A00;
    public final 19I A01 = 19h.A00(98445);

    public boolean A1l() {
        return true;
    }

    public boolean A1m() {
        return true;
    }

    public int A1n() {
        return 8;
    }

    public C2389LbC A1o() {
        return null;
    }

    public Integer A1p() {
        return null;
    }

    public Integer A1q() {
        return null;
    }

    public abstract List A1r();

    public void A1s(0YG r4, Integer num, String str, int i) {
        csz.A0f(r4);
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle == null) {
            bundle = new Bundle(0);
        }
        if (num != null) {
            bundle.putInt("AbstractContextMenuFragment.arg_view_x_position_px", num.intValue());
        }
        bundle.putInt("AbstractContextMenuFragment.arg_view_y_position_px", i);
        setArguments(bundle);
        A1L(r4, str);
    }

    public void A1t(0YG r4, Integer num, String str, int i, int i2) {
        Bundle bundle = ((Fragment) this).mArguments;
        if (bundle == null) {
            bundle = new Bundle(0);
        }
        if (num != null) {
            bundle.putInt("AbstractContextMenuFragment.arg_view_x_position_px", num.intValue());
        }
        bundle.putInt("AbstractContextMenuFragment.arg_view_y_position_px", i);
        bundle.putInt("AbstractContextMenuFragment.arg_view_height_px", i2);
        setArguments(bundle);
        A1L(r4, str);
    }

    public boolean A1u() {
        return false;
    }

    public boolean A1v() {
        return true;
    }

    public boolean A1w() {
        return false;
    }

    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(1020064702);
        super.onCreate(bundle);
        this.A00 = Fv8.A0E(this);
        A1F(2, 2132869120);
        05s.A08(529082166, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        View view;
        View rootView;
        Window window;
        int iA02 = 05s.A02(-353247637);
        Context contextRequireContext = requireContext();
        A1I(true);
        Dialog dialogA1B = A1B();
        if (dialogA1B != null && (window = dialogA1B.getWindow()) != null) {
            0MK r1 = this.A01.A00;
            r1.get();
            requireContext();
            StatusBarUtil.A05(window, 5W3.A00().DwQ());
            r1.get();
            1xt.A02(window, 5W3.A00().DwQ());
        }
        Rect rect = new Rect();
        Fragment fragment = ((Fragment) this).mParentFragment;
        if (fragment != null && (view = fragment.mView) != null && (rootView = view.getRootView()) != null) {
            rootView.getWindowVisibleDisplayFrame(rect);
        }
        int i = requireArguments().getInt("AbstractContextMenuFragment.arg_view_y_position_px");
        if (Build.VERSION.SDK_INT < 35) {
            i -= rect.top;
        }
        1PS r5 = Fv5.A0E(contextRequireContext);
        List listA1r = A1r();
        C2389LbC c2389LbCA1o = A1o();
        Integer numA1p = A1p();
        Integer numA1q = A1q();
        boolean zA1w = A1w();
        csz.A0q(listA1r, 1);
        18w r0 = 18w.A00(114706);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        C3417Lsj c3417Lsj = new C3417Lsj(fbUserSession, (MigColorScheme) r0.get(), c2389LbCA1o, numA1p, numA1q, listA1r, listA1r.size(), zA1w);
        Integer numValueOf = requireArguments().containsKey("AbstractContextMenuFragment.arg_view_x_position_px") ? Integer.valueOf(requireArguments().getInt("AbstractContextMenuFragment.arg_view_x_position_px")) : null;
        int i2 = requireArguments().getInt("AbstractContextMenuFragment.arg_view_height_px", 0);
        int iA1n = A1n();
        boolean zA1u = A1u();
        C3049Lmn c3049Lmn = new C3049Lmn();
        c3049Lmn.A03 = c3417Lsj;
        c3049Lmn.A05 = numValueOf;
        c3049Lmn.A02 = i;
        c3049Lmn.A01 = i2;
        c3049Lmn.A00 = iA1n;
        c3049Lmn.A06 = zA1u;
        c3049Lmn.A04 = numA1q;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA02 = 1uA.A02(c3049Lmn, r5);
        ViewOnClickListenerC5443Mpy.A00(lithoViewA02, this, 33);
        05s.A08(-143621378, iA02);
        return lithoViewA02;
    }

    public void onStart() {
        FragmentActivity activity;
        Dialog dialogA1B;
        Window window;
        int iA02 = 05s.A02(-1265169430);
        super/*X.09m*/.onStart();
        if (!A1v() && (((activity = getActivity()) == null || !activity.isInMultiWindowMode()) && (dialogA1B = A1B()) != null && (window = dialogA1B.getWindow()) != null)) {
            window.setFlags(131072, 131072);
        }
        05s.A08(1350695359, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Dialog dialogA1B;
        Window window;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        if (Build.VERSION.SDK_INT < 29 || (dialogA1B = A1B()) == null || (window = dialogA1B.getWindow()) == null) {
            return;
        }
        window.setNavigationBarContrastEnforced(false);
    }
}
