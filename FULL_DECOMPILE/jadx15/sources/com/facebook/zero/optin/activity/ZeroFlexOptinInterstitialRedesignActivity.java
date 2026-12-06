package com.facebook.zero.optin.activity;

import X.0Hn;
import X.0Jy;
import X.0e7;
import X.18k;
import X.18v;
import X.1B2;
import X.1Jx;
import X.1PS;
import X.1uA;
import X.3DF;
import X.4HV;
import X.ANR;
import X.C2581LfE;
import X.C2582LfF;
import X.C3729Lxo;
import X.C3761LyK;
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
public class ZeroFlexOptinInterstitialRedesignActivity extends ZeroOptinInterstitialActivityBase implements InterfaceC6730NSy {
    public static final CallerContext A04 = CallerContext.A0A("ZeroFlexOptinInterstitialRedesignActivity");
    public FbUserSession A00;
    public 0Jy A01;
    public final 0Jy A02 = 18v.A00(131372);
    public final 0Jy A03 = 18v.A00(131411);

    /* JADX WARN: Multi-variable type inference failed */
    private void A1H() {
        Intent intentBzu;
        ((bEv) this.A02.get()).A02("optin_reconsider_initiated");
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null || (intentBzu = ((Se4) this.A03.get()).Bzu(this, fbUserSession, 4HV.A00(1444))) == null) {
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
        1PS r4 = new 1PS(this);
        C3761LyK c3761LyK = new C3761LyK();
        C2582LfF c2582LfF = new C2582LfF(c3761LyK, r4, 0);
        c2582LfF.A03 = new String[]{"fbUserSession", "listener", "optinStore"};
        BitSet bitSetA0y = Fv3.A0y(3);
        c2582LfF.A02 = bitSetA0y;
        c2582LfF.A01 = c3761LyK;
        c2582LfF.A00 = r4;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3761LyK.A00 = this.A00;
        bitSetA0y.set(0);
        a7W a7wA3M = A3M();
        C3761LyK c3761LyK2 = c2582LfF.A01;
        c3761LyK2.A02 = a7wA3M;
        BitSet bitSet = c2582LfF.A02;
        bitSet.set(2);
        c3761LyK2.A01 = this;
        bitSet.set(1);
        3DF.A04(bitSet, c2582LfF.A03);
        c2582LfF.A0B();
        1Jx r3 = c2582LfF.A01;
        if (18k.A1Y(1B2.A09(), 36310503930725273L)) {
            C3729Lxo c3729Lxo = new C3729Lxo();
            C2581LfE c2581LfE = new C2581LfE(c3729Lxo, r4, 0);
            c2581LfE.A03 = new String[]{"fbUserSession", "listener", "optinStore"};
            BitSet bitSetA0y2 = Fv3.A0y(3);
            c2581LfE.A02 = bitSetA0y2;
            c2581LfE.A01 = c3729Lxo;
            c2581LfE.A00 = r4;
            bitSetA0y2.clear();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c3729Lxo.A00 = this.A00;
            bitSetA0y2.set(0);
            a7W a7wA3M2 = A3M();
            C3729Lxo c3729Lxo2 = c2581LfE.A01;
            c3729Lxo2.A02 = a7wA3M2;
            BitSet bitSet2 = c2581LfE.A02;
            bitSet2.set(2);
            c3729Lxo2.A01 = this;
            bitSet2.set(1);
            3DF.A04(bitSet2, c2581LfE.A03);
            c2581LfE.A0B();
            r3 = c2581LfE.A01;
        }
        setContentView(1uA.A02(r3, r4));
        ((bEv) this.A02.get()).A02("optin_interstitial_rendered");
    }

    public CallerContext A3L() {
        return A04;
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

    public void A3W(FbUserSession fbUserSession, String str) {
        ((bEv) this.A02.get()).A01("optin_initiated");
        super.A3W(fbUserSession, str);
    }

    @Override // X.InterfaceC6730NSy
    public void ExU() {
        FbUserSession fbUserSession = this.A00;
        fbUserSession.getClass();
        A3W(fbUserSession, A3O());
    }

    @Override // X.InterfaceC6730NSy
    public void F44() {
        A1H();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        0Hn.A00(this);
        ((bEv) this.A02.get()).A02("optin_back_pressed");
        1PS r1 = new 1PS(this);
        setContentView(1uA.A02(C3761LyK.A04(r1), r1));
        A1H();
    }
}
