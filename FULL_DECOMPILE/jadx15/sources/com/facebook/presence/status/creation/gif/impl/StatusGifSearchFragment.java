package com.facebook.presence.status.creation.gif.impl;

import X.0YG;
import X.190;
import X.1K0;
import X.1K1;
import X.1PS;
import X.1Pk;
import X.1Rt;
import X.1S9;
import X.1cg;
import X.1uA;
import X.1uG;
import X.2H1;
import X.2QL;
import X.5W3;
import X.5io;
import X.5tx;
import X.5xw;
import X.6BK;
import X.77w;
import X.AbstractC1601L6u;
import X.AbstractC1817LGj;
import X.C2601LfY;
import X.C6611NOi;
import X.Gbi;
import X.Gsf;
import X.HQa;
import X.HQd;
import X.LGE;
import X.LGG;
import X.LI5;
import X.MXP;
import X.QNo;
import X.ady;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusGifSearchFragment extends BaseMigBottomSheetDialogFragment {
    public Function1 A00;

    public View A1n() {
        Context contextRequireContext = requireContext();
        1PS r0 = new 1PS(contextRequireContext, (1uG) null, (1Pk) null);
        View lithoView = new LithoView(contextRequireContext, (AttributeSet) null);
        5tx r18 = ((6BK) 190.A03(32891)).A03(contextRequireContext, ((BaseMigBottomSheetDialogFragment) this).fbUserSession, contextRequireContext.getResources().getDimensionPixelOffset(2132410627));
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
        1cg r6 = 5W3.A01;
        5W3 r14 = 5W3.A01(A1r());
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(R.attr.state_enabled, A1r().Ccl());
        ColorStateList colorStateListA00 = 5xw.A00(sparseIntArray);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(R.attr.state_enabled, A1r().ChL());
        ColorStateList colorStateListA01 = 5xw.A00(sparseIntArray2);
        0YG r11 = ((Fragment) this).mFragmentManager;
        1Rt r13 = 2QL.A0Q(2H1.A00(1Rt.A02), (1S9) null, Float.valueOf(1.0f), (Float) null, (Float) null);
        C6611NOi c6611NOiA03 = C6611NOi.A03(this, 89);
        lithoView.A12(new Gbi(colorStateListA00, colorStateListA01, r11, fbUserSession, r13, r14, (77w) null, new HQa(), new HQd(), r18, (List) null, c6611NOiA03, 2132024489, true, true, true, false, false));
        C2601LfY c2601LfY = new C2601LfY(new 1K1((1PS) null, (5io) null), 1K0.A02, this);
        LGE lge = new LGE(r0);
        ((AbstractC1817LGj) lge).A01 = new LI5();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lge.A0V(2132021380);
        LGG lgg = new LGG(r0);
        lgg.A0V(ady.AEP);
        lgg.A0P(contextRequireContext.getString(2132022447));
        lgg.A06 = c2601LfY;
        ((AbstractC1817LGj) lge).A00 = MXP.A00(lgg);
        ((AbstractC1817LGj) lge).A02 = true;
        View viewA02 = 1uA.A02(lge.A0D(CallerContext.A0A("StatusGifSearchFragment")), r0);
        LinearLayout linearLayoutA0G = AbstractC1601L6u.A0G(contextRequireContext, 1);
        linearLayoutA0G.setBaselineAligned(false);
        linearLayoutA0G.addView(viewA02, new LinearLayout.LayoutParams(-1, -2));
        linearLayoutA0G.addView(lithoView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        return linearLayoutA0G;
    }

    public Gsf A1p() {
        return new QNo(100);
    }
}
