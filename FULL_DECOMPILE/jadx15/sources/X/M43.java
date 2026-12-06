package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.dsp.core.ColorData;
import com.facebook.litho.LithoView;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M43 extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "TaskManagementFragment";
    public boolean A00;
    public final 0V3 A01;

    public M43() {
        C6562NMk c6562NMkA04 = C6562NMk.A04(this, 124);
        0V3 r3 = C6562NMk.A03(0Rv.A0C, C6562NMk.A04(this, 120), 121);
        this.A01 = AbstractC1602L6v.A0R(r3, C6562NMk.A04(r3, 122), c6562NMkA04, 18k.A1D(TaskViewModel.class), 23);
    }

    public static final void A01(M43 m43, Integer num, boolean z) {
        M9G m9gA00 = C6052N0a.A00(m43);
        0V3 r3 = m43.A01;
        TaskViewModel.A07((TaskViewModel) r3.getValue(), num);
        C5175MiF c5175MiF = m9gA00.A02;
        M9J m9j = M9J.A00;
        7HS r8 = 7HS.A0k;
        Integer num2 = 0Rv.A00;
        String string = m43.requireContext().getString(z ? 2132029271 : 2132029213);
        C4802Mbt c4802Mbt = ((TaskViewModel) r3.getValue()).A04.A03.A03;
        csz.A0d(c4802Mbt);
        C5164Mi3 c5164Mi3 = new C5164Mi3();
        c5164Mi3.A00 = 100.0f;
        c5164Mi3.A02 = m9j;
        c5164Mi3.A0A = false;
        c5164Mi3.A04 = num2;
        c5164Mi3.A01 = r8;
        c5164Mi3.A05 = string;
        c5164Mi3.A07 = z;
        c5164Mi3.A06 = true;
        c5164Mi3.A09 = true;
        c5164Mi3.A08 = false;
        c5164Mi3.A03 = c4802Mbt;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = c5175MiF.A05;
        String str2 = c5175MiF.A04;
        String str3 = c5175MiF.A0C;
        String str4 = c5175MiF.A0A;
        boolean z2 = c5175MiF.A0F;
        String str5 = c5175MiF.A07;
        String str6 = c5175MiF.A06;
        String str7 = c5175MiF.A09;
        4So r2 = c5175MiF.A00;
        String str8 = c5175MiF.A0B;
        boolean z3 = c5175MiF.A0I;
        boolean z4 = c5175MiF.A0G;
        MCN mcn = c5175MiF.A02;
        MetaAILoggingParams metaAILoggingParams = c5175MiF.A01;
        Function1 function1 = c5175MiF.A0E;
        Function0 function0 = c5175MiF.A0D;
        boolean z5 = c5175MiF.A0J;
        String str9 = c5175MiF.A08;
        boolean z6 = c5175MiF.A0H;
        csz.A0q(str, 0);
        csz.A0o(str2);
        csz.A0k(str7);
        Dhi.A19(mcn, metaAILoggingParams);
        C5175MiF c5175MiF2 = new C5175MiF();
        c5175MiF2.A05 = str;
        c5175MiF2.A04 = str2;
        c5175MiF2.A0C = str3;
        c5175MiF2.A0A = str4;
        c5175MiF2.A0F = z2;
        c5175MiF2.A07 = str5;
        c5175MiF2.A06 = str6;
        c5175MiF2.A09 = str7;
        c5175MiF2.A00 = r2;
        c5175MiF2.A0B = str8;
        c5175MiF2.A03 = c5164Mi3;
        c5175MiF2.A0I = z3;
        c5175MiF2.A0G = z4;
        c5175MiF2.A02 = mcn;
        c5175MiF2.A01 = metaAILoggingParams;
        c5175MiF2.A0E = function1;
        c5175MiF2.A0D = function0;
        c5175MiF2.A0J = z5;
        c5175MiF2.A08 = str9;
        c5175MiF2.A0H = z6;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context contextRequireContext = m43.requireContext();
        InterfaceC6707NSb interfaceC6707NSbA0F = m43.A0F();
        T0C t0c = T0C.A00;
        CdsOpenScreenConfig.BottomSheetMargins bottomSheetMargins = new CdsOpenScreenConfig.BottomSheetMargins(0, 0, 0, 0);
        ColorData colorDataA00 = MUT.A00(m43.requireContext(), MGY.A1t);
        MEJ mej = MEJ.Default;
        U9o u9o = T1o.A0e;
        AbstractC4944MeE.A00(contextRequireContext, new C6052N0a(new M9G(m9gA00.A00, m9gA00.A01, c5175MiF2), ((C6052N0a) m43.A0D()).A01), AbstractC5336Mmg.A03(colorDataA00, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, bottomSheetMargins, T0l.A03, T1o.A0d, u9o, t0c, mej, null, null, null, false, true), interfaceC6707NSbA0F, C1655L8w.A01(53));
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C6055N0d c6055N0d;
        int iA02 = 05s.A02(1714039924);
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        Context contextRequireContext2 = requireContext();
        InterfaceC6707NSb interfaceC6707NSbA0n = AbstractC1601L6u.A0n(this);
        if (A0E() instanceof C6055N0d) {
            c6055N0d = AbstractC1735LCe.A0C(this);
        } else {
            NR8 nr8A0E = A0E();
            if (nr8A0E == null) {
                throw 001.A0P();
            }
            c6055N0d = new C6055N0d(nr8A0E);
        }
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(contextRequireContext2, mej, c6055N0d, interfaceC6707NSbA0n, C6562NMk.A04(this, 119)), mej);
        lithoViewA01.setOnClickListener(ViewOnClickListenerC5442Mpx.A00);
        05s.A08(-75199152, iA02);
        return lithoViewA01;
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        NT8 nt8;
        int iA02 = 05s.A02(475266476);
        if (this.A00) {
            this.A01.getValue();
            TaskViewModel.A0D = null;
            TaskViewModel.A0C = null;
        }
        C6052N0a c6052N0a = (C6052N0a) ((NR7) this.A08.getValue());
        if (c6052N0a != null && (nt8 = c6052N0a.A00.A01) != null) {
            nt8.EYu("TaskManagementLauncher");
        }
        super.onDestroy();
        05s.A08(1446096591, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Object value;
        C5308Mm6 c5308Mm6A0q;
        ArrayList arrayListA10;
        csz.A0q(view, 0);
        NT8 nt8 = C6052N0a.A00(this).A01;
        if (nt8 != null) {
            nt8.FGN("TaskManagementLauncher");
        }
        TaskViewModel taskViewModel = (TaskViewModel) this.A01.getValue();
        Yoq yoq = taskViewModel.A07;
        do {
            value = yoq.getValue();
            c5308Mm6A0q = AbstractC1600L6t.A0q(yoq);
            arrayListA10 = 001.A10(10);
            int iA05 = 0;
            do {
                N7B n7b = new N7B();
                n7b.A00 = iA05;
                iA05 = 7Bs.A05(n7b, arrayListA10, iA05);
            } while (iA05 < 10);
        } while (!yoq.AYl(value, C5308Mm6.A01(null, null, null, null, new C4033M9e(arrayListA10), c5308Mm6A0q, null, null, 1022, false)));
        LifecycleCoroutineScope lifecycleCoroutineScope = taskViewModel.A00;
        NIF nif = new NIF(taskViewModel, null, 72);
        1Eu r2 = 1Eu.A00;
        NIF.A06(this, r2, Fv9.A0H(this, r2, nif, lifecycleCoroutineScope), 70);
    }
}
