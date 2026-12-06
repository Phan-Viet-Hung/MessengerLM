package X;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModelKt;
import com.facebook.litho.LithoView;
import com.meta.metaai.task.service.TaskNetworkService;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M46 extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "EditTopicFragment";
    public AlertDialog A00;
    public AlertDialog A01;
    public C5227Mk6 A02;
    public LDC A03;

    public static final int A01(M46 m46, int i) {
        return (int) (i * 18m.A00(m46.requireContext()));
    }

    public static final C6055N0d A02(M46 m46) {
        if (m46.A0E() instanceof C6055N0d) {
            return AbstractC1735LCe.A0C(m46);
        }
        NR8 nr8A0E = m46.A0E();
        if (nr8A0E != null) {
            return new C6055N0d(nr8A0E);
        }
        throw 001.A0P();
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        int iA02 = 05s.A02(-209391108);
        super.onCreate(bundle);
        N0Z n0z = (N0Z) A0D();
        InterfaceC6707NSb interfaceC6707NSb = n0z.A01;
        TaskNetworkService taskNetworkService = new TaskNetworkService(interfaceC6707NSb);
        Integer num = 0Rv.A0C;
        TopicSubscriptionsNetworkService topicSubscriptionsNetworkService = new TopicSubscriptionsNetworkService(1dJ.A00(interfaceC6707NSb), taskNetworkService);
        String str = n0z.A06;
        C5227Mk6 c5227Mk6 = new C5227Mk6(n0z.A00, interfaceC6707NSb, str, n0z.A0A);
        this.A02 = c5227Mk6;
        Integer num2 = n0z.A03;
        String str2 = n0z.A08;
        String str3 = n0z.A09;
        String str4 = n0z.A07;
        MDR mdr = n0z.A02;
        Long l = n0z.A04;
        Long l2 = n0z.A05;
        LDC ldc = new LDC();
        ldc.A01 = topicSubscriptionsNetworkService;
        ldc.A04 = str;
        ldc.A00 = c5227Mk6;
        ldc.A02 = num2;
        ldc.A03 = str2;
        if (str3 == null) {
            str3 = "";
        }
        if (str4 == null) {
            str4 = "📣";
        }
        MDR mdr2 = mdr == null ? MDR.DAILY : mdr;
        C5290Mle c5290Mle = new C5290Mle();
        c5290Mle.A05 = str3;
        c5290Mle.A04 = str4;
        c5290Mle.A01 = mdr2;
        c5290Mle.A02 = l;
        c5290Mle.A03 = l2;
        c5290Mle.A06 = false;
        c5290Mle.A00 = 2132039769;
        3Bf r0 = Dhh.A0y(c5290Mle);
        ldc.A06 = r0;
        ldc.A08 = Dhg.A10((5Jf) null, r0);
        3Bf r1 = 3Bd.A00(N7R.A00);
        ldc.A05 = r1;
        ldc.A07 = Dhg.A10((5Jf) null, r1);
        if (num2 == num && str2 != null && mdr == null && l == null && l2 == null) {
            NIF.A07(ldc, ViewModelKt.getViewModelScope(ldc), 85);
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = ldc;
        05s.A08(589327190, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        int iA02 = 05s.A02(1744025179);
        C5227Mk6 c5227Mk6 = this.A02;
        if (c5227Mk6 == null) {
            csz.A0x("logger");
            throw 0S4.createAndThrow();
        }
        C5227Mk6.A01(c5227Mk6, null, ((N0Z) A0D()).A08, null, null, 128, 1);
        LifecycleCoroutineScope lifecycleCoroutineScopeA09 = Fv4.A09(this);
        NIF nif = new NIF(this, null, 76);
        1Eu r2 = 1Eu.A00;
        1G9.A06(r2, nif, lifecycleCoroutineScopeA09);
        NIF.A06(this, r2, Fv4.A09(this), 74);
        AbstractC1601L6u.A0H(this).A1P(new C5478MqX(this, 16), getViewLifecycleOwner(), "emoji_picker_result");
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(requireContext(), mej, A02(this), ((N0Z) A0D()).A01, C6562NMk.A04(this, 139)), mej);
        05s.A08(384588878, iA02);
        return lithoViewA01;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(1200557523);
        AlertDialog alertDialog = this.A01;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.A01 = null;
        AlertDialog alertDialog2 = this.A00;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
        this.A00 = null;
        super.onDestroyView();
        05s.A08(-1489016894, iA02);
    }
}
