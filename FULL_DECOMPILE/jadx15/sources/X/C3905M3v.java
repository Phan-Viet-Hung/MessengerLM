package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;

/* JADX INFO: renamed from: X.M3v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3905M3v extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "TaskLongPressFragment";
    public final 0V3 A00;

    public C3905M3v() {
        C6562NMk c6562NMkA04 = C6562NMk.A04(this, 118);
        0V3 r3 = C6562NMk.A03(0Rv.A0C, C6562NMk.A04(this, 112), 113);
        this.A00 = AbstractC1602L6v.A0R(r3, C6562NMk.A04(r3, 114), c6562NMkA04, 18k.A1D(TaskViewModel.class), 22);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C6055N0d c6055N0d;
        int iA02 = 05s.A02(-1016832318);
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        Context contextRequireContext2 = requireContext();
        InterfaceC6707NSb interfaceC6707NSb = C6052N0a.A00(this).A00;
        if (A0E() instanceof C6055N0d) {
            c6055N0d = AbstractC1735LCe.A0C(this);
        } else {
            NR8 nr8A0E = A0E();
            if (nr8A0E == null) {
                throw 001.A0P();
            }
            c6055N0d = new C6055N0d(nr8A0E);
        }
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(contextRequireContext2, mej, c6055N0d, interfaceC6707NSb, C6562NMk.A04(this, 111)), mej);
        05s.A08(-2142387709, iA02);
        return lithoViewA01;
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        int iA02 = 05s.A02(1321616619);
        NT8 nt8 = C6052N0a.A00(this).A01;
        if (nt8 != null) {
            nt8.EYu("TaskLongPressLauncher");
        }
        super.onDestroy();
        05s.A08(416478222, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        NT8 nt8 = C6052N0a.A00(this).A01;
        if (nt8 != null) {
            nt8.FGN("TaskLongPressLauncher");
        }
    }
}
