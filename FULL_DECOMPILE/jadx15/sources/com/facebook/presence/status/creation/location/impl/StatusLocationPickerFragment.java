package com.facebook.presence.status.creation.location.impl;

import X.001;
import X.05s;
import X.08j;
import X.18m;
import X.1PS;
import X.1cf;
import X.1k7;
import X.1uA;
import X.AbstractC1601L6u;
import X.C2627Lfy;
import X.C4625MWz;
import X.C5195MjX;
import X.C6559NMh;
import X.Dhh;
import X.Fv5;
import X.Fv9;
import X.HqC;
import X.MX0;
import X.WgL;
import X.Xve;
import X.Yyo;
import X.a1A;
import X.cJT;
import X.csz;
import X.eyJ;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.fds.FDSBottomSheetDialogFragment;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Deprecated;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusLocationPickerFragment extends FDSBottomSheetDialogFragment {
    public FrameLayout A01;
    public LithoView A02;
    public a1A A03;
    public C4625MWz A04;
    public MX0 A05;
    public boolean A07;
    public int A00 = -1;
    public String A06 = "";
    public final cJT A08 = new eyJ(this, 3);

    public static final Context A03(StatusLocationPickerFragment statusLocationPickerFragment) {
        MigColorScheme migColorSchemeA0H = 18m.A0H();
        1cf r1 = new 1cf();
        r1.A01 = 001.A0L();
        boolean zA1W = Fv9.A1W(r1, migColorSchemeA0H, true);
        Context contextRequireContext = statusLocationPickerFragment.requireContext();
        return zA1W ? 1k7.A02(contextRequireContext) : 1k7.A02.A06(contextRequireContext);
    }

    public static final RecyclerView A05(View view, StatusLocationPickerFragment statusLocationPickerFragment) {
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            csz.A0a(childAt);
            RecyclerView recyclerViewA05 = A05(childAt, statusLocationPickerFragment);
            if (recyclerViewA05 != null) {
                return recyclerViewA05;
            }
        }
        return null;
    }

    public static final void A06(View view) {
        Dhh.A14(view, 0);
        View viewFindViewById = view.findViewById(2131430707);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = view.findViewById(2131427516);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setPadding(0, viewFindViewById2.getPaddingTop(), viewFindViewById2.getPaddingRight(), viewFindViewById2.getPaddingBottom());
            ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.removeRule(17);
                layoutParams2.removeRule(1);
                layoutParams2.addRule(20);
                layoutParams2.addRule(9);
                viewFindViewById2.setLayoutParams(layoutParams);
            }
        }
    }

    public static final void A07(StatusLocationPickerFragment statusLocationPickerFragment) {
        08j r3;
        FrameLayout frameLayout = statusLocationPickerFragment.A01;
        if (frameLayout != null) {
            if (statusLocationPickerFragment.A07 || statusLocationPickerFragment.A06.length() != 0) {
                LithoView lithoView = statusLocationPickerFragment.A02;
                if (lithoView != null) {
                    frameLayout.removeView(lithoView);
                }
                statusLocationPickerFragment.A02 = null;
                if (statusLocationPickerFragment.A00 == -1 || statusLocationPickerFragment.getChildFragmentManager().A0a("search_results_fragment_tag") != null) {
                    return;
                }
                r3 = HqC.A0E(statusLocationPickerFragment);
                r3.A0R(new a1A(), "search_results_fragment_tag", statusLocationPickerFragment.A00);
            } else {
                if (statusLocationPickerFragment.A02 == null) {
                    1PS r2 = Fv5.A0E(A03(statusLocationPickerFragment));
                    C6559NMh c6559NMhA02 = C6559NMh.A02(statusLocationPickerFragment, 133);
                    C2627Lfy c2627Lfy = new C2627Lfy();
                    c2627Lfy.A00 = c6559NMhA02;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    LithoView lithoViewA02 = 1uA.A02(c2627Lfy, r2);
                    AbstractC1601L6u.A1H(lithoViewA02, -1);
                    statusLocationPickerFragment.A02 = lithoViewA02;
                    frameLayout.addView(lithoViewA02);
                }
                Fragment fragmentA0a = statusLocationPickerFragment.getChildFragmentManager().A0a("search_results_fragment_tag");
                if (fragmentA0a == null) {
                    return;
                }
                r3 = HqC.A0E(statusLocationPickerFragment);
                r3.A0K(fragmentA0a);
            }
            r3.A07();
        }
    }

    @Deprecated(message = "Deprecated in Java")
    public void onAttachFragment(Fragment fragment) {
        csz.A0n(fragment);
        if (fragment instanceof a1A) {
            a1A a1a = (a1A) fragment;
            this.A03 = a1a;
            ((Yyo) a1a).A03 = this.A08;
            ((Yyo) a1a).A07 = "FB_STATUS_NOTES";
            fragment.getLifecycle().addObserver(new Xve(fragment, this, 6));
        }
    }

    public void onDestroyView() {
        WgL wgL;
        int iA02 = 05s.A02(910221163);
        WgL wgLA1B = A1B();
        if ((wgLA1B instanceof WgL) && (wgL = wgLA1B) != null) {
            wgL.Ai1();
        }
        super.onDestroyView();
        this.A00 = -1;
        this.A01 = null;
        this.A02 = null;
        this.A04 = null;
        this.A03 = null;
        this.A05 = null;
        05s.A08(-378856461, iA02);
    }

    public void onStart() {
        Window window;
        int iA02 = 05s.A02(1646148581);
        super/*X.09m*/.onStart();
        Dialog dialogA1B = A1B();
        if (dialogA1B != null && (window = dialogA1B.getWindow()) != null) {
            window.setSoftInputMode(48);
            C5195MjX c5195MjX = C5195MjX.A00;
            View decorView = window.getDecorView();
            csz.A0a(decorView);
            C5195MjX.A00(decorView, c5195MjX);
        }
        05s.A08(1596751570, iA02);
    }
}
