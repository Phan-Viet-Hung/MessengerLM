package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M3p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3899M3p extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "LoginFragment";

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NR7 nr7A0D;
        int i;
        int iA02 = 05s.A02(263635224);
        try {
            nr7A0D = A0D();
        } catch (IllegalStateException e) {
            0sS.A0H(AbstractC1735LCe.__redex_internal_original_name, "Props: null. Finishing all activities with the same affinity to avoid crash.", e);
            requireActivity().finishAffinity();
            nr7A0D = null;
        }
        View viewA00 = null;
        if (nr7A0D == null) {
            i = -1898317725;
        } else if (A0E() instanceof C6025MzZ) {
            String str = (String) this.A07.getValue();
            if (str == null) {
                IllegalStateException illegalStateExceptionA0P = 001.A0P();
                05s.A08(1470827814, iA02);
                throw illegalStateExceptionA0P;
            }
            C4364MMq c4364MMq = new C4364MMq();
            c4364MMq.A00 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            viewA00 = AbstractC4510MSl.A00(this, C1664L9f.A03(nr7A0D, c4364MMq, 127));
            i = 489426903;
        } else {
            requireActivity().finishAffinity();
            i = 1611499715;
        }
        05s.A08(i, iA02);
        return viewA00;
    }
}
