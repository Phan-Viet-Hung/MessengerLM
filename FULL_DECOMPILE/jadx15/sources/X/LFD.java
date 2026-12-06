package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFD extends 38y {
    public static final String __redex_internal_original_name = "BugReporterAssignToMeFragment";
    public boolean A00;

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1330929121);
        C6610NOh c6610NOhA03 = C6610NOh.A03(this, 76);
        1PS r2 = Fv5.A0E(requireContext());
        C2611Lfi c2611Lfi = new C2611Lfi();
        c2611Lfi.A00 = c6610NOhA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        20b r0 = new 20b(r2);
        r0.A04 = c2611Lfi;
        ComponentTree componentTreeA00 = r0.A00();
        1uA r1 = LithoView.A0F;
        Context context = getContext();
        if (context != null) {
            LithoView lithoViewA06 = r1.A06(context, componentTreeA00);
            05s.A08(1123596379, iA02);
            return lithoViewA06;
        }
        IllegalArgumentException illegalArgumentExceptionA0W = 18l.A0W();
        05s.A08(1717249517, iA02);
        throw illegalArgumentExceptionA0W;
    }
}
