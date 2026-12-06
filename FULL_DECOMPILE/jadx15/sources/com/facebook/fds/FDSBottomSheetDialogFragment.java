package com.facebook.fds;

import X.05s;
import X.07q;
import X.0S4;
import X.1PS;
import X.1js;
import X.1uA;
import X.551;
import X.AbstractC1601L6u;
import X.C2865Ljp;
import X.C5125MhP;
import X.C5170Mi9;
import X.C5590MsM;
import X.C6559NMh;
import X.C6611NOi;
import X.Dhh;
import X.DialogInterfaceOnShowListenerC5394Mne;
import X.EnumC4123MCs;
import X.Fv4;
import X.Fv5;
import X.WgL;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.presence.status.creation.location.impl.StatusLocationPickerFragment;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class FDSBottomSheetDialogFragment extends 551 {
    public C5125MhP A00;

    public final Dialog A1B() {
        C5125MhP c5125MhP = this.A00;
        if (c5125MhP != null) {
            return c5125MhP.A01;
        }
        return null;
    }

    public final void A1E() {
        WgL wgL;
        C5125MhP c5125MhP = this.A00;
        if (c5125MhP != null && (wgL = c5125MhP.A01) != null) {
            wgL.Ai1();
        }
        super/*X.09m*/.A1E();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public final Dialog A1N(Bundle bundle) throws 0S4 {
        StatusLocationPickerFragment statusLocationPickerFragment = (StatusLocationPickerFragment) this;
        FragmentActivity fragmentActivityRequireActivity = statusLocationPickerFragment.requireActivity();
        1PS r8 = Fv5.A0E(StatusLocationPickerFragment.A03(statusLocationPickerFragment));
        Context context = r8.A0B;
        int iA01 = Fv5.A01(1js.A0K, r8);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        Dhh.A14(linearLayout, iA01);
        Context context2 = statusLocationPickerFragment.getContext();
        boolean z = false;
        if (context2 != null && (07q.A00(context2, "android.permission.ACCESS_FINE_LOCATION") == 0 || 07q.A00(context2, "android.permission.ACCESS_COARSE_LOCATION") == 0)) {
            z = true;
        }
        boolean z2 = !z;
        C6559NMh c6559NMhA02 = C6559NMh.A02(statusLocationPickerFragment, 132);
        C6611NOi c6611NOiA03 = C6611NOi.A03(statusLocationPickerFragment, 91);
        String strA0m = Fv4.A0m(statusLocationPickerFragment, 2132038419);
        C2865Ljp c2865Ljp = new C2865Ljp();
        c2865Ljp.A01 = c6559NMhA02;
        c2865Ljp.A02 = c6611NOiA03;
        c2865Ljp.A00 = strA0m;
        c2865Ljp.A03 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        View viewA02 = 1uA.A02(c2865Ljp, r8);
        AbstractC1601L6u.A1I(viewA02, -1, -2);
        linearLayout.addView(viewA02);
        statusLocationPickerFragment.A00 = View.generateViewId();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(statusLocationPickerFragment.A00);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        frameLayout.setLayoutParams(layoutParams);
        Dhh.A14(frameLayout, iA01);
        statusLocationPickerFragment.A01 = frameLayout;
        linearLayout.addView(frameLayout);
        C5170Mi9 c5170Mi9A00 = C5125MhP.A00(r8);
        c5170Mi9A00.A02 = fragmentActivityRequireActivity;
        c5170Mi9A00.A04 = linearLayout;
        int iA00 = C5170Mi9.A00(fragmentActivityRequireActivity) - c5170Mi9A00.A0N;
        C5590MsM c5590MsM = new C5590MsM();
        c5590MsM.A00 = iA00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c5170Mi9A00.A08 = c5590MsM;
        c5170Mi9A00.A01 = iA00;
        c5170Mi9A00.A0A = EnumC4123MCs.A02;
        c5170Mi9A00.A0H = statusLocationPickerFragment.getString(2132038419);
        c5170Mi9A00.A03 = new DialogInterfaceOnShowListenerC5394Mne(statusLocationPickerFragment, 5);
        C5125MhP c5125MhPA02 = c5170Mi9A00.A02(CallerContext.A0A("StatusLocationPickerFragment"));
        this.A00 = c5125MhPA02;
        WgL wgLA02 = c5125MhPA02.A02();
        c5125MhPA02.A01 = wgLA02;
        return wgLA02;
    }

    public final void A1O() {
        C5125MhP c5125MhP = this.A00;
        if (c5125MhP != null) {
            c5125MhP.A03();
        }
        super/*X.09m*/.A1O();
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        05s.A08(133647950, 05s.A02(1350058364));
        return null;
    }
}
