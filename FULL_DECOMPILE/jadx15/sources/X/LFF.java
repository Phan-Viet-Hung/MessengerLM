package X;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFF extends 38y {
    public static final String __redex_internal_original_name = "BugReporterDescriptionFragment";
    public FbUserSession A00;
    public final 0MK A01 = 18v.A00(98856);
    public final 0V3 A02;
    public final MWD A03;

    public LFF() {
        C6557NMf c6557NMfA02 = C6557NMf.A02(this, 52);
        C6557NMf c6557NMfA03 = C6557NMf.A02(this, 53);
        0V3 r3 = C6557NMf.A01(0Rv.A0C, c6557NMfA02, 54);
        this.A02 = Fv6.A0B(r3, C6557NMf.A02(r3, 55), c6557NMfA03, 18k.A1D(LD4.class), 1);
        this.A03 = new MWD(this);
    }

    public void A1e(Bundle bundle) {
        this.A00 = Fv8.A0E(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws 0S4 {
        int iA02 = 05s.A02(801296506);
        0V3 r1 = this.A02;
        String str = (String) ((LD4) r1.getValue()).A00.getValue();
        if (str == null) {
            str = "";
        }
        String str2 = ((LD4) r1.getValue()).A02;
        1PS r4 = Fv5.A0E(requireContext());
        RectF rectF = C3519LuO.A09;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        MWD mwd = this.A03;
        csz.A0f(str2);
        csz.A0g(mwd);
        C3519LuO c3519LuO = new C3519LuO();
        c3519LuO.A00 = fbUserSession;
        c3519LuO.A03 = str;
        c3519LuO.A02 = str2;
        c3519LuO.A01 = mwd;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        20b r2 = new 20b(r4);
        r2.A04 = c3519LuO;
        r2.A02(false);
        ComponentTree componentTreeA00 = r2.A00();
        1uA r3 = LithoView.A0F;
        Context context = getContext();
        if (context != null) {
            LithoView lithoViewA06 = r3.A06(context, componentTreeA00);
            05s.A08(-1171293066, iA02);
            return lithoViewA06;
        }
        IllegalArgumentException illegalArgumentExceptionA0W = 18l.A0W();
        05s.A08(-1298110694, iA02);
        throw illegalArgumentExceptionA0W;
    }
}
