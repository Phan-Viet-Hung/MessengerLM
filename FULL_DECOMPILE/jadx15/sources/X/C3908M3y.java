package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* JADX INFO: renamed from: X.M3y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3908M3y extends AbstractC1735LCe {
    public static final String __redex_internal_original_name = "EmojiPickerFragment";
    public String A00 = "";

    public static final C6055N0d A01(C3908M3y c3908M3y) {
        if (c3908M3y.A0E() instanceof C6055N0d) {
            return AbstractC1735LCe.A0C(c3908M3y);
        }
        NR8 nr8A0E = c3908M3y.A0E();
        if (nr8A0E != null) {
            return new C6055N0d(nr8A0E);
        }
        throw 001.A0P();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(-1754198707);
        this.A00 = ((N0R) A0D()).A01;
        Context contextRequireContext = requireContext();
        MEJ mej = MEJ.Default;
        LithoView lithoViewA01 = AbstractC5257Mkj.A01(contextRequireContext, this, AbstractC5257Mkj.A03(requireContext(), mej, A01(this), ((N0R) A0D()).A00, C6562NMk.A04(this, 140)), mej);
        05s.A08(1378910114, iA02);
        return lithoViewA01;
    }
}
