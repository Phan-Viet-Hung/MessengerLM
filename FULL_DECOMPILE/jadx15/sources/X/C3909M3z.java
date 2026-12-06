package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelKt;
import com.facebook.litho.LithoView;
import com.meta.metaai.task.service.TaskNetworkService;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import com.meta.metaai.task.topicsubscriptions.viewmodel.TopicSubscriptionsViewModel;

/* JADX INFO: renamed from: X.M3z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3909M3z extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "SelectTopicsFragment";
    public TopicSubscriptionsViewModel A00;

    public static final C6055N0d A01(C3909M3z c3909M3z) {
        if (c3909M3z.A0E() instanceof C6055N0d) {
            return AbstractC1735LCe.A0C(c3909M3z);
        }
        NR8 nr8A0E = c3909M3z.A0E();
        if (nr8A0E != null) {
            return new C6055N0d(nr8A0E);
        }
        throw 001.A0P();
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(2013871737);
        super.onCreate(bundle);
        InterfaceC6707NSb interfaceC6707NSb = ((N0Y) A0D()).A01;
        this.A00 = new TopicSubscriptionsViewModel(new TopicSubscriptionsNetworkService(1dJ.A00(interfaceC6707NSb), new TaskNetworkService(interfaceC6707NSb)), ((N0Y) A0D()).A02);
        05s.A08(-536863777, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        Object value;
        int iA02 = 05s.A02(-258911329);
        TopicSubscriptionsViewModel topicSubscriptionsViewModel = this.A00;
        if (topicSubscriptionsViewModel == null) {
            AbstractC1600L6t.A1B();
            throw 0S4.createAndThrow();
        }
        Yoq yoq = topicSubscriptionsViewModel.A05;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5247MkX.A00((C5247MkX) value, null, null, null, 523839, true, true, true)));
        5zU viewModelScope = ViewModelKt.getViewModelScope(topicSubscriptionsViewModel);
        NIF nif = new NIF(topicSubscriptionsViewModel, null, 88);
        1Eu r2 = 1Eu.A00;
        1G9.A06(r2, nif, viewModelScope);
        NIF.A06(topicSubscriptionsViewModel, r2, ViewModelKt.getViewModelScope(topicSubscriptionsViewModel), 89);
        NIF.A06(topicSubscriptionsViewModel, r2, ViewModelKt.getViewModelScope(topicSubscriptionsViewModel), 86);
        C5227Mk6.A01(N0Y.A00(this), null, null, null, null, 126, 1);
        NIF.A06(this, r2, Fv4.A09(this), 82);
        AbstractC1601L6u.A0H(this).A1P(new C5478MqX(this, 18), getViewLifecycleOwner(), "subscriptions_created");
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(requireContext(), mej, A01(this), ((N0Y) A0D()).A01, C6562NMk.A04(this, 145)), mej);
        05s.A08(768972135, iA02);
        return lithoViewA01;
    }
}
