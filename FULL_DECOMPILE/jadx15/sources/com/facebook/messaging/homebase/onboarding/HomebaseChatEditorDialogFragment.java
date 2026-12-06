package com.facebook.messaging.homebase.onboarding;

import X.05s;
import X.0S4;
import X.0Up;
import X.18k;
import X.19H;
import X.19I;
import X.1DJ;
import X.1Jx;
import X.1PS;
import X.1zk;
import X.1zm;
import X.39B;
import X.5Mb;
import X.7Bs;
import X.AbstractC1600L6t;
import X.C2539LeN;
import X.C3481Ltl;
import X.GCq;
import X.Gsf;
import X.Hhd;
import X.HqQ;
import X.InterfaceC6655NQa;
import X.J4g;
import X.JxW;
import X.KLz;
import X.L7H;
import X.NIU;
import X.NQZ;
import X.Noy;
import X.OJw;
import X.QJb;
import X.VuZ;
import X.csz;
import X.fum;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class HomebaseChatEditorDialogFragment extends MigBottomSheetDialogFragment {
    public NQZ A00;
    public InterfaceC6655NQa A01;
    public InterfaceC6655NQa A02;
    public String A03 = "";
    public Function1 A04;
    public fum A05;
    public VuZ A06;
    public VuZ A07;
    public boolean A08;
    public boolean A09;
    public final 19I A0A;
    public final KLz A0B;
    public final Noy A0C;
    public final fum A0D;

    public HomebaseChatEditorDialogFragment() {
        Noy noy = new Noy(this);
        this.A0C = noy;
        this.A0D = new Hhd(noy, 12);
        this.A0A = 19H.A00(115463);
        this.A0B = new KLz(this, 2);
    }

    public Gsf A1p() {
        return new J4g();
    }

    public boolean A20() {
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public 1Jx A23(1PS r17) throws 0S4 {
        ThreadSummary threadSummary;
        GroupThreadData groupThreadDataA03;
        String str;
        ImmutableList immutableList;
        csz.A0n(r17);
        if (this.A09 || this.A00 == null || this.A07 == null || this.A06 == null) {
            return AbstractC1600L6t.A0P();
        }
        List list = C3481Ltl.A0H;
        FbUserSession fbUserSession = ((BaseMigBottomSheetDialogFragment) this).fbUserSession;
        MigColorScheme migColorSchemeA1r = A1r();
        VuZ vuZ = this.A07;
        if (vuZ == null) {
            csz.A0x("memberTile");
            throw 0S4.createAndThrow();
        }
        VuZ vuZ2 = this.A06;
        if (vuZ2 == null) {
            csz.A0x("defaultMemberTile");
            throw 0S4.createAndThrow();
        }
        String str2 = this.A03;
        InterfaceC6655NQa interfaceC6655NQa = this.A01;
        if (interfaceC6655NQa == null) {
            csz.A0x("initialIcon");
            throw 0S4.createAndThrow();
        }
        InterfaceC6655NQa interfaceC6655NQa2 = this.A02;
        if (interfaceC6655NQa2 == null) {
            csz.A0x("selectedIcon");
            throw 0S4.createAndThrow();
        }
        NQZ nqz = this.A00;
        if (nqz == null) {
            csz.A0x("confirmation");
            throw 0S4.createAndThrow();
        }
        OJw oJw = nqz instanceof OJw ? (OJw) nqz : null;
        boolean z = false;
        if (oJw != null && (threadSummary = oJw.A00) != null && (threadSummary.A0R != null || threadSummary.A1p != null || (((str = (groupThreadDataA03 = threadSummary.A03()).A0C) != null && str.length() != 0) || ((immutableList = groupThreadDataA03.A09) != null && !immutableList.isEmpty())))) {
            z = true;
        }
        boolean z2 = this.A08;
        fum fumVar = this.A0D;
        HqQ hqQ = new HqQ(this, 31);
        HqQ hqQ2 = new HqQ(this, 32);
        NIU niuA14 = AbstractC1600L6t.A14(this, 28);
        NIU niuA15 = AbstractC1600L6t.A14(this, 29);
        L7H l7hA02 = L7H.A02(this, 20);
        7Bs.A1O(fbUserSession, migColorSchemeA1r, str2);
        csz.A0m(fumVar);
        C3481Ltl c3481Ltl = new C3481Ltl();
        c3481Ltl.A00 = fbUserSession;
        c3481Ltl.A03 = migColorSchemeA1r;
        c3481Ltl.A05 = vuZ;
        c3481Ltl.A04 = vuZ2;
        c3481Ltl.A06 = str2;
        c3481Ltl.A01 = interfaceC6655NQa;
        c3481Ltl.A02 = interfaceC6655NQa2;
        c3481Ltl.A0E = z;
        c3481Ltl.A0D = z2;
        c3481Ltl.A0C = fumVar;
        c3481Ltl.A0A = hqQ;
        c3481Ltl.A09 = hqQ2;
        c3481Ltl.A08 = niuA14;
        c3481Ltl.A07 = niuA15;
        c3481Ltl.A0B = l7hA02;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3481Ltl;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    public void onCreate(Bundle bundle) throws 0Up {
        int i;
        OJw oJw;
        List list;
        boolean z;
        ThreadSummary threadSummary;
        int iA02 = 05s.A02(1412792699);
        super/*com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment*/.onCreate(bundle);
        if (this.A05 == null || (oJw = this.A00) == null || this.A01 == null || this.A02 == null) {
            this.A09 = true;
            A1P();
            i = -1449703706;
        } else {
            boolean z2 = oJw instanceof OJw;
            if (z2) {
                list = oJw.A02;
            } else {
                if (!(oJw instanceof C2539LeN)) {
                    0Up r1 = 18k.A1A();
                    05s.A08(-1142299525, iA02);
                    throw r1;
                }
                list = ((C2539LeN) oJw).A01;
            }
            1zk r7 = (1zk) 1DJ.A06(((BaseMigBottomSheetDialogFragment) this).fbUserSession, 65611);
            List listA1S = QJb.A1S(list, 2);
            ArrayList arrayListA02 = 39B.A02(listA1S);
            Iterator it = listA1S.iterator();
            while (it.hasNext()) {
                arrayListA02.add(((GCq) it.next()).A00);
            }
            VuZ vuZA0X = r7.A0X(1zm.A0V, ImmutableList.copyOf(arrayListA02));
            this.A06 = vuZA0X;
            if (z2 && (threadSummary = oJw.A00) != null) {
                vuZA0X = r7.A0b(threadSummary);
            }
            this.A07 = vuZA0X;
            if (5Mb.A01(((BaseMigBottomSheetDialogFragment) this).fbUserSession) != null) {
                19I.A0H(this.A0A);
                z = JxW.A00(requireContext(), ((BaseMigBottomSheetDialogFragment) this).fbUserSession);
            }
            this.A08 = z;
            i = 52773219;
        }
        05s.A08(i, iA02);
    }

    public void onDestroyView() {
        int iA02 = 05s.A02(-1148034673);
        this.A04 = null;
        super/*X.551*/.onDestroyView();
        05s.A08(552917341, iA02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Drawable drawableMutate;
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        Drawable background = view.getBackground();
        if (background == null || (drawableMutate = background.mutate()) == null) {
            return;
        }
        drawableMutate.setTint(A1r().DCs());
    }
}
