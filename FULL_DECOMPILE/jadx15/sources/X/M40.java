package X;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.litho.LithoView;
import com.meta.metaai.schedulemessage.core.viewmodel.ScheduleMessageViewModel;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M40 extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "EditScheduledMessageFragment";
    public AlertDialog A00;
    public final 0V3 A01;

    public M40() {
        C6563NMl c6563NMlA03 = C6563NMl.A03(this, 84);
        0V3 r3 = C6563NMl.A01(0Rv.A0C, C6563NMl.A03(this, 81), 82);
        this.A01 = AbstractC1602L6v.A0R(r3, C6563NMl.A03(r3, 83), c6563NMlA03, 18k.A1D(ScheduleMessageViewModel.class), 14);
    }

    public static final C6055N0d A01(M40 m40) {
        if (m40.A0E() instanceof C6055N0d) {
            return AbstractC1735LCe.A0C(m40);
        }
        NR8 nr8A0E = m40.A0E();
        if (nr8A0E != null) {
            return new C6055N0d(nr8A0E);
        }
        throw 001.A0P();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1966749117);
        N0Q n0q = (N0Q) A0D();
        C5305Mm2 c5305Mm2 = n0q.A02;
        if (c5305Mm2 != null) {
            c5305Mm2.A04(((N0Q) A0D()).A03 == null ? "compose_schedule_button" : "editor", 4NS.A0N());
        }
        C4431MPg c4431MPg = n0q.A03;
        if (c4431MPg != null) {
            AbstractC1600L6t.A0o(this.A01).A07(c4431MPg);
        }
        String str = n0q.A04;
        if (str != null) {
            AbstractC1600L6t.A0o(this.A01).A08(str);
        }
        NIF.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 48);
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(requireContext(), mej, A01(this), n0q.A01, C6571NMt.A02(c5305Mm2, n0q, this, 130)), mej);
        05s.A08(-1114554292, iA02);
        return lithoViewA01;
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-1436270811);
        AlertDialog alertDialog = this.A00;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.A00 = null;
        super.onDestroyView();
        05s.A08(-1570624811, iA02);
    }
}
