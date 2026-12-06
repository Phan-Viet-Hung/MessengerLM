package com.facebook.zero.zerobalance.ui;

import X.0Hn;
import X.0Jy;
import X.18m;
import X.18v;
import X.1PS;
import X.1uA;
import X.392;
import X.3DF;
import X.C2585LfI;
import X.C3725Lxk;
import X.C5232MkB;
import X.Fv5;
import X.InterfaceC6674NQu;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.ComponentTree;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class AutoflexDataAvailableScreen extends FbFragmentActivity implements InterfaceC6674NQu {
    public final 0Jy A00 = 18v.A00(213412);

    public void A2u() {
        super.A2u();
        C5232MkB.A00(this.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) {
        super.A36(bundle);
        1PS r8 = new 1PS(this);
        FbUserSession fbUserSessionA08 = 392.A08(this, 18m.A0F());
        C3725Lxk c3725Lxk = new C3725Lxk();
        C2585LfI c2585LfI = new C2585LfI(c3725Lxk, r8, 0);
        String[] strArr = {"fbUserSession", "listener"};
        c2585LfI.A03 = strArr;
        BitSet bitSetA12 = Fv5.A12();
        c2585LfI.A02 = bitSetA12;
        c2585LfI.A01 = c3725Lxk;
        c2585LfI.A00 = r8;
        bitSetA12.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3725Lxk.A00 = fbUserSessionA08;
        bitSetA12.set(0);
        c3725Lxk.A01 = this;
        bitSetA12.set(1);
        3DF.A03(bitSetA12, strArr);
        c2585LfI.A0B();
        setContentView(1uA.A03(r8, ComponentTree.A04(c2585LfI.A01, r8).A00()));
        ((C5232MkB) this.A00.get()).A0C.set(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        0Hn.A00(this);
    }
}
