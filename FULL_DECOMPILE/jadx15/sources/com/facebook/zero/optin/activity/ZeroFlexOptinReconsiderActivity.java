package com.facebook.zero.optin.activity;

import X.0Hn;
import X.0Jy;
import X.0e7;
import X.18j;
import X.18k;
import X.18v;
import X.18w;
import X.190;
import X.1PS;
import X.1ow;
import X.1uA;
import X.3DF;
import X.4HV;
import X.61U;
import X.ANR;
import X.C2583LfG;
import X.C3759LyI;
import X.Fv3;
import X.HqE;
import X.InterfaceC6730NSy;
import X.Se4;
import X.a7W;
import X.bEv;
import X.bKb;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class ZeroFlexOptinReconsiderActivity extends ZeroOptinInterstitialActivityBase implements InterfaceC6730NSy {
    public static final CallerContext A05 = CallerContext.A0A("ZeroFlexOptinReconsiderActivity");
    public FbUserSession A00;
    public 0Jy A01;
    public 0Jy A02;
    public final 0Jy A04 = 18v.A00(131411);
    public final 0Jy A03 = 18v.A00(131372);

    /* JADX WARN: Multi-variable type inference failed */
    private void A1H() {
        Intent intentBzu;
        ((bEv) this.A03.get()).A02("optin_interstitial_initiated");
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null || (intentBzu = ((Se4) this.A04.get()).Bzu(this, fbUserSession, 4HV.A00(290))) == null) {
            return;
        }
        intentBzu.putExtra("location", A3O());
        0e7.A09(this, intentBzu);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) {
        super.A36(bundle);
        this.A00 = HqE.A0C(this);
        this.A01 = ANR.A0P();
        this.A02 = 18w.A00(81934);
        1PS r5 = new 1PS(this);
        C3759LyI c3759LyI = new C3759LyI();
        C2583LfG c2583LfG = new C2583LfG(c3759LyI, r5, 0);
        c2583LfG.A03 = new String[]{"carrierName", "fbUserSession", "listener"};
        BitSet bitSetA0y = Fv3.A0y(3);
        c2583LfG.A02 = bitSetA0y;
        c2583LfG.A01 = c3759LyI;
        c2583LfG.A00 = r5;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3759LyI.A00 = this.A00;
        bitSetA0y.set(1);
        0Jy r0 = this.A02;
        r0.getClass();
        61U r3 = (61U) r0.get();
        FbUserSession fbUserSession = this.A00;
        fbUserSession.getClass();
        String strBF6 = r3.BF6(fbUserSession, 1ow.A01((String) 190.A03(147568)), "");
        C3759LyI c3759LyI2 = c2583LfG.A01;
        c3759LyI2.A02 = strBF6;
        BitSet bitSet = c2583LfG.A02;
        bitSet.set(0);
        c3759LyI2.A01 = this;
        bitSet.set(2);
        3DF.A05(bitSet, c2583LfG.A03, 3);
        c2583LfG.A0B();
        setContentView(1uA.A02(c2583LfG.A01, r5));
        ((bEv) this.A03.get()).A02("optin_reconsider_rendered");
    }

    public CallerContext A3L() {
        return A05;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bKb A3M() {
        this.A00.getClass();
        0Jy r0 = this.A01;
        r0.getClass();
        return a7W.A00(this, 18k.A0d(r0));
    }

    public String A3N() {
        return "free_facebook";
    }

    public void A3P() {
        ExU();
    }

    public void A3Q() {
        A1H();
    }

    public void A3V(FbUserSession fbUserSession) {
        ((bEv) this.A03.get()).A01("optout_initiated");
        super.A3X(fbUserSession, 18j.A00(175), A3O());
    }

    @Override // X.InterfaceC6730NSy
    public void ExU() {
        FbUserSession fbUserSession = this.A00;
        fbUserSession.getClass();
        A3V(fbUserSession);
    }

    @Override // X.InterfaceC6730NSy
    public void F44() {
        A1H();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        0Hn.A00(this);
        ((bEv) this.A03.get()).A02("optin_reconsider_back_pressed");
        1PS r1 = new 1PS(this);
        setContentView(1uA.A02(C3759LyI.A04(r1), r1));
        A1H();
    }
}
