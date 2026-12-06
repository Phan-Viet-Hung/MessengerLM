package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;

/* JADX INFO: renamed from: X.M3t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3903M3t extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "TopicSubscriptionsFragment";
    public final 0V3 A00 = C6562NMk.A03(0Rv.A0C, this, 149);

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-187104227);
        ViewModel viewModel = (ViewModel) this.A00.getValue();
        5zU viewModelScope = ViewModelKt.getViewModelScope(viewModel);
        NIF nif = new NIF(viewModel, null, 87);
        1Eu r5 = 1Eu.A00;
        1G9.A06(r5, nif, viewModelScope);
        C5227Mk6.A01(new C5227Mk6(((N0T) A0D()).A00, ((N0T) A0D()).A01, ((N0T) A0D()).A02, ((N0T) A0D()).A03), null, null, null, null, 129, 1);
        NIF.A06(this, r5, Fv4.A09(this), 84);
        AbstractC1601L6u.A0H(this).A1P(new C5478MqX(this, 20), getViewLifecycleOwner(), "subscriptions_list_refresh");
        AbstractC1601L6u.A0H(this).A1P(new C5478MqX(this, 19), getViewLifecycleOwner(), "subscription_edited");
        FrameLayout frameLayoutA0A = Fv6.A0A(this);
        frameLayoutA0A.setClickable(true);
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        AbstractC1601L6u.A1K(frameLayoutA0A, AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(requireContext(), mej, A0E(), ((N0T) A0D()).A01, C6562NMk.A04(this, 148)), mej), -1);
        05s.A08(1509403470, iA02);
        return frameLayoutA0A;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(703398858);
        new C4856Mcn().A00();
        super.onDestroyView();
        05s.A08(426158839, iA02);
    }
}
