package X;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.litho.LithoView;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M45 extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "FutureMomentsFragment";
    public AlertDialog A00;
    public Dialog A01;
    public final 0V3 A02 = 0Uz.A01(C6563NMl.A03(this, 85));
    public final 0V3 A03;

    public M45() {
        C6563NMl c6563NMlA03 = C6563NMl.A03(this, 90);
        0V3 r3 = C6563NMl.A01(0Rv.A0C, C6563NMl.A03(this, 87), 88);
        this.A03 = AbstractC1602L6v.A0R(r3, C6563NMl.A03(r3, 89), c6563NMlA03, 18k.A1D(ScheduleMessageViewModel.class), 15);
    }

    public static final void A01(M45 m45, InterfaceC6683NRd interfaceC6683NRd) {
        C6055N0d c6055N0d;
        AbstractC1601L6u.A1X(((N0W) m45.A0D()).A03, interfaceC6683NRd);
        if (m45.A0E() instanceof C6055N0d) {
            c6055N0d = AbstractC1735LCe.A0C(m45);
        } else {
            NR8 nr8A0E = m45.A0E();
            if (nr8A0E == null) {
                throw 001.A0P();
            }
            c6055N0d = new C6055N0d(nr8A0E);
        }
        c6055N0d.A00(null);
    }

    @Override // X.AbstractC1735LCe
    public boolean A0I() {
        if (N0W.A00(this).A05.A01) {
            0V3 r3 = this.A03;
            C5331Mmb c5331Mmb = (C5331Mmb) AbstractC1600L6t.A0o(r3).A0A.getValue();
            if (c5331Mmb.A0F) {
                AbstractC1600L6t.A0o(r3).A04();
                return true;
            }
            if (c5331Mmb.A03 != null) {
                AbstractC1600L6t.A0o(r3).A03();
                return true;
            }
        }
        return false;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Object value;
        C5331Mmb c5331Mmb;
        C5130MhU c5130MhU;
        C6055N0d c6055N0d;
        Function1 function1;
        int iA02 = 05s.A02(1345151457);
        N0W.A00(this).A04.A04("sheet", 4NS.A0N());
        ScheduleMessageViewModel scheduleMessageViewModelA0o = AbstractC1600L6t.A0o(this.A03);
        String strDQF = N0W.A00(this).A03.DQF();
        A0D();
        C4358MMi c4358MMi = scheduleMessageViewModelA0o.A06;
        if (c4358MMi != null && !c4358MMi.A07) {
            c4358MMi.A07 = true;
            QuickPerformanceLogger quickPerformanceLogger = c4358MMi.A01;
            quickPerformanceLogger.markerStart(814298918);
            quickPerformanceLogger.markerAnnotate(814298918, "entry_point", c4358MMi.A02);
            quickPerformanceLogger.markerAnnotate(814298918, "thread_id", c4358MMi.A04);
            quickPerformanceLogger.markerAnnotate(814298918, "session_id", c4358MMi.A03);
        }
        Yoq yoq = scheduleMessageViewModelA0o.A08;
        do {
            value = yoq.getValue();
            c5331Mmb = (C5331Mmb) value;
            c5130MhU = c5331Mmb.A04;
        } while (!yoq.AYl(value, C5331Mmb.A00(null, C5130MhU.A00(c5130MhU.A00, c5130MhU.A01, true, c5130MhU.A02), c5331Mmb, null, null, null, null, null, 0, 0, 0, 523839, false, true, true, false, false, false, false)));
        LifecycleCoroutineScope lifecycleCoroutineScope = scheduleMessageViewModelA0o.A00;
        C6451NHy c6451NHy = new C6451NHy(null, scheduleMessageViewModelA0o, strDQF, null, 6);
        1Eu r6 = 1Eu.A00;
        NIF.A06(this, r6, Fv9.A0H(this, r6, c6451NHy, lifecycleCoroutineScope), 49);
        boolean z = N0W.A00(this).A05.A01;
        if (z && (function1 = N0W.A00(this).A06) != null) {
            1G9.A06(r6, new NHo(function1, this, null, 16), LifecycleOwnerKt.getLifecycleScope(this));
        }
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        Context contextRequireContext2 = requireContext();
        InterfaceC6707NSb interfaceC6707NSb = N0W.A00(this).A03;
        if (A0E() instanceof C6055N0d) {
            c6055N0d = AbstractC1735LCe.A0C(this);
        } else {
            NR8 nr8A0E = A0E();
            if (nr8A0E == null) {
                throw 001.A0P();
            }
            c6055N0d = new C6055N0d(nr8A0E);
        }
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(contextRequireContext2, mej, c6055N0d, interfaceC6707NSb, C6565NMn.A00(this, 43, z)), mej);
        05s.A08(1838960399, iA02);
        return lithoViewA01;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-1387949442);
        C4358MMi c4358MMi = (C4358MMi) this.A02.getValue();
        if (c4358MMi != null && c4358MMi.A07 && !c4358MMi.A06) {
            c4358MMi.A06 = true;
            c4358MMi.A01.markerEnd(814298918, (short) 4);
        }
        C5305Mm2.A01(N0W.A00(this).A04, "sheet", 4NS.A0N());
        AlertDialog alertDialog = this.A00;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.A00 = null;
        Dialog dialog = this.A01;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.A01 = null;
        super.onDestroyView();
        05s.A08(198085476, iA02);
    }
}
