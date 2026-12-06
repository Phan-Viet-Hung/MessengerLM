package X;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.litho.LithoView;
import com.meta.metaai.task.service.TaskNetworkService;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M44 extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "ReviewTopicsFragment";
    public AlertDialog A00;
    public C5227Mk6 A01;
    public LDB A02;

    public static final C6055N0d A01(M44 m44) {
        if (m44.A0E() instanceof C6055N0d) {
            return AbstractC1735LCe.A0C(m44);
        }
        NR8 nr8A0E = m44.A0E();
        if (nr8A0E != null) {
            return new C6055N0d(nr8A0E);
        }
        throw 001.A0P();
    }

    @Override // X.AbstractC1735LCe
    public void onCreate(Bundle bundle) {
        MDR mdrValueOf;
        int iA02 = 05s.A02(-1336240924);
        super.onCreate(bundle);
        N0S n0s = (N0S) A0D();
        InterfaceC6707NSb interfaceC6707NSb = n0s.A01;
        TopicSubscriptionsNetworkService topicSubscriptionsNetworkService = new TopicSubscriptionsNetworkService(1dJ.A00(interfaceC6707NSb), new TaskNetworkService(interfaceC6707NSb));
        QJa<C4821McD> qJa = MJT.A00;
        if (qJa == null) {
            qJa = QJa.A00;
        }
        String str = n0s.A02;
        C5227Mk6 c5227Mk6 = new C5227Mk6(n0s.A00, interfaceC6707NSb, str, n0s.A03);
        this.A01 = c5227Mk6;
        csz.A0o(str);
        LDB ldb = new LDB();
        ldb.A01 = topicSubscriptionsNetworkService;
        ldb.A02 = str;
        ldb.A00 = c5227Mk6;
        ArrayList arrayListA02 = 39B.A02(qJa);
        for (C4821McD c4821McD : qJa) {
            String str2 = c4821McD.A04;
            if (str2 == null) {
                mdrValueOf = MDR.DAILY;
            } else {
                try {
                    mdrValueOf = MDR.valueOf(Dhg.A0i(str2));
                } catch (IllegalArgumentException unused) {
                    mdrValueOf = MDR.DAILY;
                }
            }
            C5132MhW c5132MhW = new C5132MhW(mdrValueOf, null, null, QJZ.A00);
            MO0 mo0 = new MO0();
            mo0.A00 = c4821McD;
            mo0.A01 = c5132MhW;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA02.add(mo0);
        }
        C4765MbI c4765MbI = new C4765MbI();
        c4765MbI.A00 = arrayListA02;
        c4765MbI.A01 = false;
        3Bf r0 = Dhh.A0y(c4765MbI);
        ldb.A05 = r0;
        ldb.A07 = Dhg.A10((5Jf) null, r0);
        3Bf r1 = 3Bd.A00(N7W.A00);
        ldb.A04 = r1;
        ldb.A06 = Dhg.A10((5Jf) null, r1);
        ldb.A03 = 4HW.A18();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = ldb;
        05s.A08(-1179099771, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        int iA02 = 05s.A02(938173878);
        C5227Mk6 c5227Mk6 = this.A01;
        if (c5227Mk6 == null) {
            csz.A0x("logger");
        } else {
            LDB ldb = this.A02;
            if (ldb != null) {
                C5227Mk6.A01(c5227Mk6, 7Bs.A0i(((C4765MbI) ldb.A07.getValue()).A00), null, null, null, 127, 1);
                LifecycleCoroutineScope lifecycleCoroutineScopeA09 = Fv4.A09(this);
                NIF nif = new NIF(this, null, 80);
                1Eu r2 = 1Eu.A00;
                1G9.A06(r2, nif, lifecycleCoroutineScopeA09);
                NIF.A06(this, r2, Fv4.A09(this), 78);
                AbstractC1601L6u.A0H(this).A1P(new C5478MqX(this, 17), getViewLifecycleOwner(), "schedule_result");
                Context contextRequireContext = requireContext();
                MEJ mej = MEJ.Default;
                LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(requireContext(), mej, A01(this), ((N0S) A0D()).A01, C6562NMk.A04(this, 141)), mej);
                05s.A08(-2116541558, iA02);
                return lithoViewA01;
            }
            AbstractC1600L6t.A1B();
        }
        throw 0S4.createAndThrow();
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(2014705319);
        AlertDialog alertDialog = this.A00;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.A00 = null;
        super.onDestroyView();
        05s.A08(2134933740, iA02);
    }
}
