package com.meta.foa.hostapp.bottomsheet;

import X.001;
import X.05s;
import X.0S4;
import X.0Up;
import X.18k;
import X.18l;
import X.1PS;
import X.AbstractC4513MSq;
import X.C6022MzW;
import X.Gsf;
import X.HAu;
import X.HL3;
import X.Hlz;
import X.InterfaceC6707NSb;
import X.M3f;
import X.MND;
import X.MO7;
import X.QNo;
import X.T0J;
import X.csz;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FoaNativeMigBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public View A00;
    public LithoView A01;
    public MND A02;
    public C6022MzW A03;

    public View A1n() {
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(requireContext());
        coordinatorLayout.setId(2131429306);
        18l.A11(coordinatorLayout, -1);
        this.A00 = coordinatorLayout;
        return coordinatorLayout;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public Gsf A1p() throws 0S4, 0Up {
        MND mnd = this.A02;
        if (mnd == null) {
            csz.A0x("mdsConfig");
            throw 0S4.createAndThrow();
        }
        AbstractC4513MSq abstractC4513MSq = mnd.A00;
        if (abstractC4513MSq instanceof M3f) {
            return new QNo(((M3f) abstractC4513MSq).A00);
        }
        throw 18k.A1A();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public Hlz A1q(1PS r4) throws 0S4 {
        MND mnd = this.A02;
        if (mnd == null) {
            csz.A0x("mdsConfig");
            throw 0S4.createAndThrow();
        }
        HAu hAu = mnd.A01;
        if (hAu != null) {
            return new HL3(hAu, 12);
        }
        return null;
    }

    public void A1t() {
        if (getChildFragmentManager().A0T() > 1) {
            getChildFragmentManager().A0v();
        } else {
            A1O();
        }
    }

    public void onCreate(Bundle bundle) {
        MND mnd;
        int iA02 = 05s.A02(-1900994822);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Bundle bundle2 = bundleRequireArguments.getBundle("sheet_config");
        if (bundle2 != null) {
            AbstractC4513MSq abstractC4513MSq = (AbstractC4513MSq) T0J.A01(bundle2, AbstractC4513MSq.class, "expand_behavior");
            AbstractC4513MSq abstractC4513MSq2 = abstractC4513MSq;
            if (abstractC4513MSq == null) {
                M3f m3f = new M3f();
                m3f.A00 = 70;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC4513MSq2 = m3f;
            }
            HAu hAu = (HAu) T0J.A01(bundle2, HAu.class, "header_data");
            mnd = new MND();
            mnd.A00 = abstractC4513MSq2;
            mnd.A01 = hAu;
        } else {
            M3f m3f2 = new M3f();
            m3f2.A00 = 70;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            mnd = new MND();
            mnd.A00 = m3f2;
            mnd.A01 = null;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = mnd;
        Object objA01 = T0J.A01(bundleRequireArguments, MO7.class, "container_args");
        csz.A0t(objA01, "null cannot be cast to non-null type com.meta.foa.hostapp.bottomsheet.MigBottomSheetOpenContainerArgs<com.meta.foa.screens.Args>");
        MO7 mo7 = (MO7) objA01;
        A1I(false);
        Context contextRequireContext = requireContext();
        InterfaceC6707NSb interfaceC6707NSb = mo7.A01;
        csz.A0o(interfaceC6707NSb);
        C6022MzW c6022MzW = new C6022MzW();
        c6022MzW.A00 = contextRequireContext;
        c6022MzW.A02 = interfaceC6707NSb;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c6022MzW;
        c6022MzW.AQT(this);
        c6022MzW.FOa(mo7.A00, mo7.A02);
        05s.A08(-1642027712, iA02);
    }

    public void onDestroy() {
        int iA02 = 05s.A02(723105309);
        super/*X.551*/.onDestroy();
        C6022MzW c6022MzW = this.A03;
        if (c6022MzW != null) {
            c6022MzW.A01 = null;
        }
        05s.A08(-656193809, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onSaveInstanceState(Bundle bundle) throws 0S4 {
        csz.A0n(bundle);
        super.onSaveInstanceState(bundle);
        MND mnd = this.A02;
        if (mnd == null) {
            csz.A0x("mdsConfig");
            throw 0S4.createAndThrow();
        }
        Bundle bundleA06 = 001.A06();
        T0J.A00(bundleA06, mnd.A00, "expand_behavior");
        T0J.A00(bundleA06, mnd.A01, "header_data");
        bundle.putBundle("sheet_config", bundleA06);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        LithoView lithoViewFindViewById = view.findViewById(2131429575);
        csz.A0a(lithoViewFindViewById);
        this.A01 = lithoViewFindViewById;
    }
}
