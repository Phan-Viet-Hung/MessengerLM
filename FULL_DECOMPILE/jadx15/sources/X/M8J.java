package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M8J extends AbstractC1734LCd {
    public static final String __redex_internal_original_name = "EditCanvasLandingPageFragment";
    public boolean A00;
    public final 0V3 A01 = C6556NMe.A01(this, 146);
    public final 0V3 A02 = C6556NMe.A01(this, 147);
    public final 0V3 A03;

    public M8J() {
        C6556NMe c6556NMeA02 = C6556NMe.A02(this, 151);
        0V3 r3 = 0Uz.A00(0Rv.A0C, C6556NMe.A02(C6556NMe.A02(this, 148), 149));
        this.A03 = AbstractC1602L6v.A0R(r3, C6556NMe.A02(r3, 150), c6556NMeA02, 18k.A1D(C1744LCw.class), 1);
    }

    public static final C4838McU A02(M8J m8j, boolean z) {
        if (!AbstractC1604L6x.A0V(m8j).A0Q) {
            return null;
        }
        Integer num = 0Rv.A01;
        String string = m8j.requireContext().getString(2132029423);
        String string2 = m8j.requireContext().getString(2132029423);
        MGY mgy = z ? MGY.A2C : MGY.A1M;
        L7H l7hA02 = L7H.A02(m8j, 100);
        return new C4838McU(null, mgy, z ? MGY.A2U : MGY.A1M, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, string2, num, string, l7hA02, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.MGX] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.CharSequence] */
    public static final void A03(M8J m8j, C5317MmK c5317MmK) {
        7HS r3;
        MGY mgy;
        MGY mgy2;
        int i;
        C6613NOk c6613NOkA04;
        MGW mgw;
        C5341Mml c5341MmlA0p = AbstractC1600L6t.A0p(m8j.A02);
        List listA0E = 3Bc.A0E(A02(m8j, c5317MmK.A0A));
        if (m8j.A00) {
            r3 = 7HS.A0v;
            mgy = MGY.A1a;
            mgy2 = MGY.A3a;
            c6613NOkA04 = C6613NOk.A04(m8j, 58);
            mgw = null;
            i = 2132029181;
        } else {
            r3 = (AbstractC1604L6x.A0V(m8j).A0K || !AbstractC1604L6x.A0V(m8j).A0Q) ? 7HS.A0v : 7HS.A11;
            mgy = MGY.A1a;
            mgy2 = MGY.A3a;
            i = AbstractC1604L6x.A0V(m8j).A0K ? 2132029181 : 2132029188;
            c6613NOkA04 = C6613NOk.A04(m8j, 59);
            mgw = null;
        }
        m8j.A0A(C5341Mml.A00(null, null, null, null, c5341MmlA0p, new C5161Mi0(r3, mgy, mgy2, mgw, mgw, MGV.A02, mgw, 0Rv.A00, c6613NOkA04, i), null, null, null, null, listA0E, null, 1073741375, 0L, false, false, true, false, false, false, false));
    }

    @Override // X.AbstractC1734LCd
    public C5341Mml A0C() {
        return AbstractC1600L6t.A0p(this.A02);
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        3CK r0 = 1GE.A00;
        4Di r3 = 1vc.A00;
        NIE.A06(this, null, r3, lifecycleScope, 60);
        NIE.A06(this, null, r3, LifecycleOwnerKt.getLifecycleScope(this), 61);
        NIE.A06(this, null, r3, LifecycleOwnerKt.getLifecycleScope(this), 62);
    }
}
