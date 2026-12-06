package com.facebook.dialtone.switcher;

import X.05s;
import X.0Jy;
import X.18m;
import X.18n;
import X.18v;
import X.1PS;
import X.1uA;
import X.3DF;
import X.4HX;
import X.4NZ;
import X.7Br;
import X.ANR;
import X.C2561Lek;
import X.C3727Lxm;
import X.Fv3;
import X.NQG;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class DialtoneManualSwitcherNuxRedesignActivity extends FbFragmentActivity implements NQG {
    public FbUserSession A00;
    public 0Jy A01;
    public 0Jy A02;

    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) {
        super.A36(bundle);
        this.A00 = 4HX.A0G().A0I(this);
        this.A02 = ANR.A0P();
        this.A01 = 18v.A00(164770);
        1PS r4 = new 1PS(this);
        C3727Lxm c3727Lxm = new C3727Lxm();
        C2561Lek c2561Lek = new C2561Lek(c3727Lxm, r4, 0);
        c2561Lek.A03 = new String[]{"fbUserSession", "flexPlusEnabled", "listener"};
        BitSet bitSetA0y = Fv3.A0y(3);
        c2561Lek.A02 = bitSetA0y;
        c2561Lek.A00 = c3727Lxm;
        c2561Lek.A01 = r4;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3727Lxm.A00 = this.A00;
        bitSetA0y.set(0);
        0Jy r0 = this.A01;
        r0.getClass();
        boolean zA0N = 7Br.A0L(r0).A0N();
        C3727Lxm c3727Lxm2 = c2561Lek.A00;
        c3727Lxm2.A02 = zA0N;
        BitSet bitSet = c2561Lek.A02;
        bitSet.set(1);
        c3727Lxm2.A01 = this;
        bitSet.set(2);
        3DF.A05(bitSet, c2561Lek.A03, 3);
        c2561Lek.A0B();
        setContentView(1uA.A02(c2561Lek.A00, r4));
    }

    public void onResume() {
        int iA00 = 05s.A00(2095388072);
        super.onResume();
        0Jy r0 = this.A02;
        r0.getClass();
        18n.A0E(r0).putBoolean(18m.A0L(new 4NZ().A07), true).commit();
        05s.A07(1425777825, iA00);
    }
}
