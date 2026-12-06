package com.facebook.zero.zerobalance.ui;

import X.05s;
import X.0Hn;
import X.0Jy;
import X.18l;
import X.18m;
import X.18v;
import X.195;
import X.1PS;
import X.1uA;
import X.3DF;
import X.ANS;
import X.C2586LfJ;
import X.C3768LyR;
import X.C4772MbP;
import X.C5232MkB;
import X.Fv3;
import X.NST;
import X.a7X;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.ComponentTree;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class AutoflexOptinInterstitial extends FbFragmentActivity implements NST {
    public final 0Jy A01 = 18v.A00(131371);
    public final 0Jy A00 = 18v.A00(213412);

    public void A2u() {
        super.A2u();
        C5232MkB.A00(this.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) {
        super.A36(bundle);
        1PS r2 = new 1PS(this);
        a7X a7xA00 = a7X.A00(this, 18m.A0K());
        C3768LyR c3768LyR = new C3768LyR();
        C2586LfJ c2586LfJ = new C2586LfJ(c3768LyR, r2, 0);
        c2586LfJ.A03 = new String[]{"dismissListener", "fbUserSession", "optinQplInstanceKey", "optinStore", "orientation"};
        BitSet bitSetA0y = Fv3.A0y(5);
        c2586LfJ.A02 = bitSetA0y;
        c2586LfJ.A01 = c3768LyR;
        c2586LfJ.A00 = r2;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSessionA2m = A2m();
        C3768LyR c3768LyR2 = c2586LfJ.A01;
        c3768LyR2.A02 = fbUserSessionA2m;
        BitSet bitSet = c2586LfJ.A02;
        bitSet.set(1);
        c3768LyR2.A04 = this;
        bitSet.set(0);
        c3768LyR2.A03 = a7xA00;
        bitSet.set(3);
        c2586LfJ.A01.A01 = 18l.A09(this).orientation;
        c2586LfJ.A02.set(4);
        c2586LfJ.A01.A00 = getIntent().getIntExtra("optin_qpl_instance_key", 0);
        BitSet bitSet2 = c2586LfJ.A02;
        bitSet2.set(2);
        3DF.A05(bitSet2, c2586LfJ.A03, 5);
        c2586LfJ.A0B();
        setContentView(1uA.A03(r2, ComponentTree.A04(c2586LfJ.A01, r2).A00()));
        C4772MbP c4772MbP = (C4772MbP) this.A01.get();
        A2m();
        c4772MbP.A02("optin_dialog_rendered");
        ((C5232MkB) this.A00.get()).A0C.set(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        0Hn.A00(this);
    }

    @Override // X.NST
    public void onDismiss() {
        18m.A0v(ANS.A0K(), 18m.A0K().edit(), 18m.A0L(18m.A0N().A04));
        C4772MbP c4772MbP = (C4772MbP) this.A01.get();
        A2m();
        c4772MbP.A02("optin_dialog_dismissed");
        C5232MkB.A00(this.A00);
        finish();
    }

    public void onResume() {
        int iA00 = 05s.A00(1041553479);
        super.onResume();
        ((QuickPerformanceLogger) 195.A02(16479)).markerPoint(238954909, getIntent().getIntExtra("optin_qpl_instance_key", 0), "optin_screen_is_interactable");
        05s.A07(1634414095, iA00);
    }
}
