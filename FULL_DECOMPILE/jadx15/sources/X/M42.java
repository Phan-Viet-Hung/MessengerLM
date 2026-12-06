package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.litho.LithoView;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M42 extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "TaskFragment";
    public boolean A00;
    public final 0V3 A01;

    public M42() {
        C6562NMk c6562NMkA04 = C6562NMk.A04(this, 110);
        0V3 r3 = C6562NMk.A03(0Rv.A0C, C6562NMk.A04(this, 106), 107);
        this.A01 = AbstractC1602L6v.A0R(r3, C6562NMk.A04(r3, 108), c6562NMkA04, 18k.A1D(TaskViewModel.class), 21);
    }

    public static final C6055N0d A01(M42 m42) {
        if (m42.A0E() instanceof C6055N0d) {
            return AbstractC1735LCe.A0C(m42);
        }
        NR8 nr8A0E = m42.A0E();
        if (nr8A0E != null) {
            return new C6055N0d(nr8A0E);
        }
        throw 001.A0P();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-2147431411);
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(requireContext(), mej, A01(this), C6052N0a.A00(this).A00, C6562NMk.A04(this, 104)), mej);
        05s.A08(-1786958501, iA02);
        return lithoViewA01;
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        NT8 nt8;
        Object value;
        C5308Mm6 c5308Mm6;
        QuickPerformanceLogger quickPerformanceLogger;
        int iA02 = 05s.A02(1288247985);
        if (this.A00) {
            TaskViewModel taskViewModelA0w = AbstractC1601L6u.A0w(this);
            if (taskViewModelA0w.A0B && !taskViewModelA0w.A0A && (quickPerformanceLogger = taskViewModelA0w.A05.A00) != null) {
                quickPerformanceLogger.markerEnd(476126287, (short) 4);
            }
            Yoq yoq = taskViewModelA0w.A07;
            if (((C5308Mm6) yoq.getValue()).A05 instanceof C4033M9e) {
                do {
                    value = yoq.getValue();
                    MUP mup = ((C5308Mm6) yoq.getValue()).A05;
                    C5287MlS c5287MlS = new C5287MlS(null, null, C1655L8w.A01(54), C1655L8w.A01(55));
                    c5308Mm6 = new C5308Mm6();
                    c5308Mm6.A05 = mup;
                    c5308Mm6.A02 = null;
                    c5308Mm6.A01 = null;
                    c5308Mm6.A07 = null;
                    c5308Mm6.A06 = null;
                    c5308Mm6.A03 = null;
                    c5308Mm6.A04 = null;
                    c5308Mm6.A00 = c5287MlS;
                    c5308Mm6.A09 = false;
                    c5308Mm6.A08 = false;
                } while (!AbstractC1600L6t.A1a(value, c5308Mm6, yoq));
            } else {
                C5030Mfh c5030Mfh = taskViewModelA0w.A02;
                C5030Mfh.A01(C5175MiF.A00(c5030Mfh), EnumC4232MHh.AI_TASK_BOTTOM_SHEET_CLOSED, null, c5030Mfh);
                TaskViewModel.A0D = null;
                TaskViewModel.A0C = null;
            }
        }
        C6052N0a c6052N0a = (C6052N0a) ((NR7) this.A08.getValue());
        if (c6052N0a != null && (nt8 = c6052N0a.A00.A01) != null) {
            nt8.EYu("TaskLauncher");
        }
        super.onDestroy();
        05s.A08(1781862032, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        fum nif;
        Object value;
        C5308Mm6 c5308Mm6A0q;
        M9Z m9z;
        csz.A0q(view, 0);
        NT8 nt8 = C6052N0a.A00(this).A01;
        if (nt8 != null) {
            nt8.FGN("TaskLauncher");
        }
        if (AbstractC6053N0b.A01(this).A07) {
            String str = C6052N0a.A00(this).A02.A0C;
            if (str != null) {
                TaskViewModel taskViewModelA0w = AbstractC1601L6u.A0w(this);
                if (C5308Mm6.A00(taskViewModelA0w.A07) == null) {
                    lifecycleCoroutineScope = taskViewModelA0w.A00;
                    nif = new NHX(taskViewModelA0w, str, null, 31);
                    1G9.A07(nif, lifecycleCoroutineScope);
                }
            }
        } else {
            TaskViewModel taskViewModelA0w2 = AbstractC1601L6u.A0w(this);
            String str2 = C6052N0a.A00(this).A02.A0B;
            TaskViewModel.A07(taskViewModelA0w2, null);
            if (str2 == null || str2.length() == 0) {
                Yoq yoq = taskViewModelA0w2.A07;
                do {
                } while (!yoq.AYl(yoq.getValue(), C5308Mm6.A01(null, null, C4029M9a.A00, null, null, AbstractC1600L6t.A0q(yoq), null, null, 991, false)));
                lifecycleCoroutineScope = taskViewModelA0w2.A00;
                nif = new NIF(taskViewModelA0w2, null, 71);
                1G9.A07(nif, lifecycleCoroutineScope);
            } else {
                Yoq yoq2 = taskViewModelA0w2.A07;
                do {
                    value = yoq2.getValue();
                    c5308Mm6A0q = AbstractC1600L6t.A0q(yoq2);
                    m9z = new M9Z();
                    m9z.A00 = str2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!yoq2.AYl(value, C5308Mm6.A01(null, null, m9z, null, null, c5308Mm6A0q, null, null, 991, false)));
            }
        }
        TaskViewModel taskViewModelA0w3 = AbstractC1601L6u.A0w(this);
        boolean z = AbstractC6053N0b.A01(this).A07;
        C5030Mfh c5030Mfh = taskViewModelA0w3.A02;
        C5030Mfh.A01(C5175MiF.A00(c5030Mfh), EnumC4232MHh.AI_TASK_BOTTOM_SHEET_OPENED, z ? EnumC4234MHj.EDIT : EnumC4234MHj.CREATE, c5030Mfh);
        NIF.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 68);
    }
}
