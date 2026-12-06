package X;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel$startDismissibleTimer$2;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M8m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4015M8m extends AbstractC3907M3x implements NTX {
    public static final String __redex_internal_original_name = "DeterministicThreadFragment";
    public AlertDialog A00;
    public LDQ A01;
    public boolean A02;
    public C4667MYp A03;
    public final 0V3 A04;
    public final 0V3 A05;

    public C4015M8m() {
        C6563NMl c6563NMlA03 = C6563NMl.A03(this, 59);
        C6563NMl c6563NMlA04 = C6563NMl.A03(this, 56);
        Integer num = 0Rv.A0C;
        0V3 r3 = C6563NMl.A01(num, c6563NMlA04, 57);
        this.A05 = AbstractC1602L6v.A0R(r3, C6563NMl.A03(r3, 58), c6563NMlA03, 18k.A1D(DeterministicThreadAIViewModel.class), 11);
        this.A04 = C6563NMl.A01(num, this, 45);
    }

    public static final C5341Mml A01(C4015M8m c4015M8m) {
        C5161Mi0 c5161Mi0;
        InterfaceC6707NSb interfaceC6707NSbA00 = AbstractC6053N0b.A00(c4015M8m);
        boolean zA1Y = 18k.A1Y(AbstractC1600L6t.A0V(interfaceC6707NSbA00), 72340898677988737L);
        boolean zA1Y2 = 18k.A1Y(AbstractC1600L6t.A0V(interfaceC6707NSbA00), 72340898677857663L);
        C3916M4g c3916M4g = C3916M4g.A00;
        String strA0k = 18m.A0k(1B2.A06(), 72903848631861590L);
        C5341Mml c5341MmlA0p = AbstractC1600L6t.A0p(((AbstractC3907M3x) c4015M8m).A02);
        MGY mgy = MGY.A19;
        MGV mgv = MGV.A0Z;
        C2807Lit c2807Lit = null;
        if (strA0k.length() == 0) {
            strA0k = null;
        }
        boolean z = !zA1Y2;
        if (zA1Y) {
            c5161Mi0 = null;
        } else {
            c5161Mi0 = new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C6612NOj.A03(c4015M8m, 36), 2132029181);
        }
        QJa qJa = QJa.A00;
        if (zA1Y) {
            7HS r3 = 7HS.A1O;
            String string = c4015M8m.requireContext().getString(2132029221);
            C6563NMl c6563NMlA03 = C6563NMl.A03(c4015M8m, 47);
            c2807Lit = new C2807Lit();
            c2807Lit.A00 = r3;
            c2807Lit.A01 = string;
            c2807Lit.A02 = c6563NMlA03;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return C5341Mml.A00(c2807Lit, null, null, null, c5341MmlA0p, c5161Mi0, mgy, mgv, null, strA0k, qJa, null, 1072936493, 0L, false, z, true, false, zA1Y2, false, false);
    }

    public static final void A02(Fragment fragment, C4015M8m c4015M8m) {
        if (!c4015M8m.isAdded() || AbstractC1601L6u.A1Y(c4015M8m)) {
            return;
        }
        InterfaceC6707NSb interfaceC6707NSbA00 = AbstractC6053N0b.A00(c4015M8m);
        boolean zA1Y = 18k.A1Y(AbstractC1600L6t.A0V(interfaceC6707NSbA00), 72340898677988737L);
        08j r5 = HqC.A0E(c4015M8m);
        int i = 2132279389;
        int i2 = 2132279390;
        if (zA1Y) {
            i = 2132279347;
            i2 = 2132279348;
        }
        r5.A0F(i, 0, 0, i2);
        if (fragment.isAdded()) {
            r5.A0M(fragment);
        } else {
            r5.A0R(fragment, "SideChatFragment", 2131430311);
            r5.A0G = true;
        }
        r5.A0X("SideChatFragment");
        r5.A07();
        c4015M8m.A0N(A01(c4015M8m));
        if (18k.A1Y(AbstractC1600L6t.A0V(interfaceC6707NSbA00), 72340898677988737L)) {
            C5328MmY c5328MmY = AbstractC1601L6u.A0t(c4015M8m).A03;
            C5328MmY.A05(c5328MmY, C5328MmY.A00(c5328MmY), "sidechat_nav_dep_grid_icon");
        }
    }

    public static final void A03(C4015M8m c4015M8m) {
        View view;
        InputMethodManager inputMethodManagerA05 = HqF.A05(c4015M8m);
        C6024MzY c6024MzYA0J = c4015M8m.A0J();
        inputMethodManagerA05.hideSoftInputFromWindow((c6024MzYA0J == null || (view = c6024MzYA0J.getView()) == null) ? null : view.getWindowToken(), 0);
    }

    public static final void A04(C4015M8m c4015M8m) {
        if (c4015M8m.getChildFragmentManager().A0a("SideChatFragment") != null) {
            c4015M8m.getChildFragmentManager().A1S("SideChatFragment", 1);
        }
        c4015M8m.A0N(c4015M8m.A0Q());
        InterfaceC6707NSb interfaceC6707NSbA00 = AbstractC6053N0b.A00(c4015M8m);
        if (((N0N) c4015M8m.A0D()).A01 == null || !18k.A1Y(AbstractC1600L6t.A0V(interfaceC6707NSbA00), 72340898677988737L)) {
            return;
        }
        C5328MmY c5328MmY = AbstractC1601L6u.A0t(c4015M8m).A03;
        C5328MmY.A05(c5328MmY, C5328MmY.A00(c5328MmY), "dep_nav_sidechat_icon");
    }

    public static final void A05(C4015M8m c4015M8m, String str, boolean z) {
        if (!c4015M8m.isAdded() || AbstractC1601L6u.A1Y(c4015M8m)) {
            return;
        }
        A03(c4015M8m);
        if (z) {
            C5328MmY c5328MmY = AbstractC1601L6u.A0t(c4015M8m).A03;
            C5328MmY.A05(c5328MmY, C5328MmY.A01(c5328MmY), "sidechat_composer_tap");
        }
        6KS r1 = c4015M8m.getChildFragmentManager().A0a("SideChatFragment");
        if (r1 == null) {
            Function1 function1 = ((N0N) c4015M8m.A0D()).A01;
            if (function1 != null) {
                function1.invoke(new NOZ(str, c4015M8m, 25));
                return;
            }
            return;
        }
        if (r1.isHidden()) {
            A02(r1, c4015M8m);
            if (str == null || !(r1 instanceof 6KS)) {
                return;
            }
            r1.A1j(str);
        }
    }

    public static final void A06(C4015M8m c4015M8m, boolean z) {
        U9o u9o;
        T1n t1n;
        C6024MzY c6024MzYA0J = c4015M8m.A0J();
        if (c6024MzYA0J != null) {
            if (z) {
                u9o = U9o.A05;
                t1n = T1n.A05;
            } else {
                u9o = U9o.A04;
                t1n = T1n.A04;
            }
            c6024MzYA0J.A02.G2q(AbstractC1648L8p.A00(null, null, null, t1n, u9o, null, new C6026Mza(z), null, null, null, null));
        }
    }

    @Override // X.AbstractC3907M3x, X.AbstractC1735LCe
    public boolean A0I() {
        if (DeterministicThreadAIViewModel.A01(this.A05).A03) {
            Fragment fragmentA0a = getChildFragmentManager().A0a("SideChatFragment");
            if (fragmentA0a == null || fragmentA0a.isHidden()) {
                return super.A0I();
            }
            A04(this);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0020  */
    public final C5341Mml A0Q() {
        boolean z;
        List listSingletonList;
        InterfaceC6707NSb interfaceC6707NSbA00 = AbstractC6053N0b.A00(this);
        if (((N0N) A0D()).A01 != null) {
            z = 18k.A1Y(AbstractC1600L6t.A0V(interfaceC6707NSbA00), 72340898677988737L);
        }
        boolean zA1Y = 18k.A1Y(AbstractC1600L6t.A0V(interfaceC6707NSbA00), 72340898677857663L);
        C3916M4g c3916M4g = C3916M4g.A00;
        String strA0k = 18m.A0k(1B2.A06(), 72903848631861590L);
        C5341Mml c5341MmlA0p = AbstractC1600L6t.A0p(((AbstractC3907M3x) this).A02);
        MGY mgy = MGY.A19;
        MGV mgv = MGV.A0Z;
        C2807Lit c2807Lit = null;
        if (strA0k.length() == 0) {
            strA0k = null;
        }
        boolean z2 = !zA1Y;
        if (z || 18k.A1Y(18l.A0M(interfaceC6707NSbA00), 72340898678054274L)) {
            listSingletonList = QJa.A00;
            if (z) {
                7HS r3 = 7HS.A0r;
                String string = requireContext().getString(2132029233);
                C6563NMl c6563NMlA03 = C6563NMl.A03(this, 46);
                c2807Lit = new C2807Lit();
                c2807Lit.A00 = r3;
                c2807Lit.A01 = string;
                c2807Lit.A02 = c6563NMlA03;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        } else {
            listSingletonList = Collections.singletonList(new C4838McU(7HS.A1x, MGY.A02, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, null, 0Rv.A00, requireContext().getString(2132029220), new NKM(this, 31), true));
        }
        return C5341Mml.A00(c2807Lit, null, null, null, c5341MmlA0p, null, mgy, mgv, null, strA0k, listSingletonList, null, 1072936813, 0L, false, z2, false, false, zA1Y, false, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NTX
    public void EOM() throws 0S4 {
        LDQ ldq = this.A01;
        if (ldq == null) {
            csz.A0x("feedbackViewModel");
            throw 0S4.createAndThrow();
        }
        0V3 r3 = this.A05;
        String str = DeterministicThreadAIViewModel.A01(r3).A02;
        if (str == null) {
            str = "";
        }
        String str2 = DeterministicThreadAIViewModel.A01(r3).A01;
        ldq.A07(str2 != null ? str2 : "", str);
    }

    @Override // X.NTX
    public void ETw() {
    }

    @Override // X.NTX
    public void ETz() {
    }

    @Override // X.NTX
    public void ElR() {
        ((C5088Mgn) this.A04.getValue()).A02("https://www.facebook.com/privacy/genai");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NTX
    public void Erd(MCP mcp) throws 0S4 {
        csz.A0n(mcp);
        LDQ ldq = this.A01;
        if (ldq == null) {
            csz.A0x("feedbackViewModel");
            throw 0S4.createAndThrow();
        }
        0V3 r1 = this.A05;
        String str = DeterministicThreadAIViewModel.A01(r1).A02;
        if (str == null) {
            str = "";
        }
        String str2 = DeterministicThreadAIViewModel.A01(r1).A01;
        if (str2 == null) {
            str2 = "";
        }
        ldq.A05(mcp, str2, str, null);
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        int iA02 = 05s.A02(-1247567605);
        if (this.A02) {
            0V3 r3 = this.A05;
            C5328MmY c5328MmY = ((DeterministicThreadAIViewModel) r3.getValue()).A03;
            C5328MmY.A05(c5328MmY, C5328MmY.A01(c5328MmY), "bottom_sheet_closed");
            C5279Ml6.A02(((DeterministicThreadAIViewModel) r3.getValue()).A04, (short) 4);
        }
        super.onDestroy();
        05s.A08(967631178, iA02);
    }

    public void onStop() {
        int iA02 = 05s.A02(1057452589);
        AlertDialog alertDialog = this.A00;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.A00 = null;
        super.onStop();
        05s.A08(1401465466, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:24:0x00da  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f4  */
    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) throws 0S4 {
        int iA00;
        QuickPerformanceLogger quickPerformanceLogger;
        Object value;
        C5142Mhh c5142Mhh;
        csz.A0q(view, 0);
        super.onViewCreated(view, bundle);
        0V3 r4 = this.A05;
        String str = DeterministicThreadAIViewModel.A01(r4).A02;
        if (str == null) {
            str = "";
        }
        String str2 = DeterministicThreadAIViewModel.A01(r4).A01;
        if (str2 == null) {
            str2 = "";
        }
        Integer num = 0Rv.A0Y;
        MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC4229MHe.MISC, null, null, ((N0N) A0D()).A00.A03, null, null, null, null, null, null, null, null, null, null);
        Integer num2 = ((N0N) A0D()).A00.A02;
        csz.A0q(num2, 0);
        C3986M7j c3986M7j = new C3986M7j();
        c3986M7j.A00 = num2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = new C4667MYp(null, c3986M7j, metaAILoggingParams, null, num, str2, str, null);
        C5088Mgn c5088Mgn = (C5088Mgn) this.A04.getValue();
        C4667MYp c4667MYp = this.A03;
        if (c4667MYp == null) {
            csz.A0x("feedbackParams");
            throw 0S4.createAndThrow();
        }
        this.A01 = c5088Mgn.A01(this, c4667MYp, true);
        AbstractC5296Mlq.A02(null, this, C3994M7r.class, true);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        NIF nif = new NIF(this, null, 36);
        1Eu r6 = 1Eu.A00;
        NIF.A06(this, r6, Fv9.A0H(this, r6, nif, lifecycleScope), 38);
        DeterministicThreadAIViewModel deterministicThreadAIViewModel = (DeterministicThreadAIViewModel) r4.getValue();
        C5142Mhh c5142Mhh2 = (C5142Mhh) deterministicThreadAIViewModel.A09.getValue();
        if (c5142Mhh2.A05) {
            MJ3 mj3 = c5142Mhh2.A00;
            if (mj3 instanceof M79) {
                C5143Mhi c5143Mhi = ((M79) mj3).A00;
                if (c5143Mhi.A03 == null && c5143Mhi.A04 == null && c5143Mhi.A05 == null && c5143Mhi.A00 == null) {
                    C5279Ml6 c5279Ml6 = deterministicThreadAIViewModel.A04;
                    M9B m9b = deterministicThreadAIViewModel.A06;
                    boolean z = m9b.A08;
                    String str3 = m9b.A03;
                    String str4 = m9b.A04;
                    csz.A0q(str3, 1);
                    csz.A0f(str4);
                    iA00 = 0QM.A00();
                    c5279Ml6.A00 = iA00;
                    quickPerformanceLogger = c5279Ml6.A03;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerStart(814287459, iA00);
                    }
                    c5279Ml6.A02 = true;
                    c5279Ml6.A01 = false;
                    C5279Ml6.A01(c5279Ml6, "total_chunk_received", String.valueOf(0));
                    C5279Ml6.A01(c5279Ml6, "is_e2ee", String.valueOf(z));
                    C5279Ml6.A01(c5279Ml6, "thread_session_id", str3);
                    C5279Ml6.A01(c5279Ml6, "creation_session_id", str4);
                    NIF.A06(deterministicThreadAIViewModel, r6, ViewModelKt.getViewModelScope(deterministicThreadAIViewModel), 44);
                }
            } else {
                C5279Ml6 c5279Ml7 = deterministicThreadAIViewModel.A04;
                M9B m9b2 = deterministicThreadAIViewModel.A06;
                boolean z2 = m9b2.A08;
                String str5 = m9b2.A03;
                String str6 = m9b2.A04;
                csz.A0q(str5, 1);
                csz.A0f(str6);
                iA00 = 0QM.A00();
                c5279Ml7.A00 = iA00;
                quickPerformanceLogger = c5279Ml7.A03;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerStart(814287459, iA00);
                }
                c5279Ml7.A02 = true;
                c5279Ml7.A01 = false;
                C5279Ml6.A01(c5279Ml7, "total_chunk_received", String.valueOf(0));
                C5279Ml6.A01(c5279Ml7, "is_e2ee", String.valueOf(z2));
                C5279Ml6.A01(c5279Ml7, "thread_session_id", str5);
                C5279Ml6.A01(c5279Ml7, "creation_session_id", str6);
                NIF.A06(deterministicThreadAIViewModel, r6, ViewModelKt.getViewModelScope(deterministicThreadAIViewModel), 44);
            }
        } else {
            C5279Ml6 c5279Ml8 = deterministicThreadAIViewModel.A04;
            M9B m9b3 = deterministicThreadAIViewModel.A06;
            boolean z3 = m9b3.A08;
            String str7 = m9b3.A03;
            String str8 = m9b3.A04;
            csz.A0q(str7, 1);
            csz.A0f(str8);
            iA00 = 0QM.A00();
            c5279Ml8.A00 = iA00;
            quickPerformanceLogger = c5279Ml8.A03;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerStart(814287459, iA00);
            }
            c5279Ml8.A02 = true;
            c5279Ml8.A01 = false;
            C5279Ml6.A01(c5279Ml8, "total_chunk_received", String.valueOf(0));
            C5279Ml6.A01(c5279Ml8, "is_e2ee", String.valueOf(z3));
            C5279Ml6.A01(c5279Ml8, "thread_session_id", str7);
            C5279Ml6.A01(c5279Ml8, "creation_session_id", str8);
            NIF.A06(deterministicThreadAIViewModel, r6, ViewModelKt.getViewModelScope(deterministicThreadAIViewModel), 44);
        }
        DeterministicThreadAIViewModel deterministicThreadAIViewModel2 = (DeterministicThreadAIViewModel) r4.getValue();
        if (!deterministicThreadAIViewModel2.A0I) {
            deterministicThreadAIViewModel2.A0I = true;
            double dBXy = AbstractC1603L6w.A0T(deterministicThreadAIViewModel2.A02).BXy(73185323602084038L);
            if (dBXy <= 0.0d) {
                Yoq yoq = deterministicThreadAIViewModel2.A09;
                do {
                    value = yoq.getValue();
                    c5142Mhh = (C5142Mhh) value;
                } while (!yoq.AYl(value, C5142Mhh.A00(c5142Mhh.A00, c5142Mhh.A01, c5142Mhh.A02, c5142Mhh.A05, true, c5142Mhh.A04)));
            } else {
                1G9.A06(r6, new DeterministicThreadAIViewModel$startDismissibleTimer$2(deterministicThreadAIViewModel2, null, dBXy), ViewModelKt.getViewModelScope(deterministicThreadAIViewModel2));
            }
        }
        view.post(new N9Z(this));
        NIF.A06(this, r6, LifecycleOwnerKt.getLifecycleScope(this), 40);
        NIF.A06(this, r6, LifecycleOwnerKt.getLifecycleScope(this), 42);
        if (((N0N) A0D()).A01 != null) {
            view.post(new RunnableC6273N9a(this));
            if (18k.A1Y(AbstractC1600L6t.A0V(AbstractC6053N0b.A00(this)), 72340898677988737L)) {
                C5328MmY c5328MmY = ((DeterministicThreadAIViewModel) r4.getValue()).A03;
                AoM aoMA05 = AoL.A05(c5328MmY.A01, true);
                aoMA05.A07("101");
                C5328MmY.A05(c5328MmY, aoMA05, "dep_nav_sidechat_icon");
            }
        }
    }
}
