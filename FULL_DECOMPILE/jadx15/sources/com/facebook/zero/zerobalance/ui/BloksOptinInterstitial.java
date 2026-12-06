package com.facebook.zero.zerobalance.ui;

import X.001;
import X.05s;
import X.0MK;
import X.0S4;
import X.18k;
import X.18v;
import X.39C;
import X.4HV;
import X.4HW;
import X.4HX;
import X.4NS;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.AbstractC5532MrP;
import X.C4772MbP;
import X.C5232MkB;
import X.F3S;
import X.Fv3;
import X.HqE;
import X.L7G;
import X.SsJ;
import X.V2k;
import X.csz;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class BloksOptinInterstitial extends FbFragmentActivity {
    public FbUserSession A00;
    public int A01;
    public final 0MK A03 = 18v.A00(131371);
    public final 0MK A02 = 18v.A00(213412);
    public final 0MK A04 = AbstractC1601L6u.A0O();

    public void A2u() {
        super.A2u();
        ((C5232MkB) 18k.A0n(this.A02)).A0C.set(false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Multi-variable type inference failed */
    public void A36(Bundle bundle) throws 0S4 {
        super.A36(bundle);
        this.A01 = getIntent().getIntExtra("optin_qpl_instance_key", 0);
        this.A00 = HqE.A0C(this);
        AbstractC1602L6v.A0n(this.A04).markerPoint(238954909, this.A01, "bloks_optin_flow");
        Map mapA03 = 39C.A03(4HV.A00(13), String.valueOf(this.A01));
        csz.A0q(mapA03, 0);
        LinkedHashMap linkedHashMapA13 = 18k.A13();
        linkedHashMapA13.putAll(mapA03);
        if (Fv3.A0y(0).nextClearBit(0) < 0) {
            throw 4HW.A0h();
        }
        LinkedHashMap linkedHashMapA14 = 18k.A13();
        Iterator itA15 = 001.A15(linkedHashMapA13);
        while (itA15.hasNext()) {
            Map.Entry entryA1A = 001.A1A(itA15);
            4HX.A1U(entryA1A.getKey(), linkedHashMapA14, entryA1A, AbstractC5532MrP.A00);
        }
        V2k v2k = new V2k(true, (Integer) null, "com.bloks.www.screen_query.FBZeroOptinScreenQuery", (String) null, (String) null, 4NS.A0I(linkedHashMapA13), linkedHashMapA14, 719983200, 0L, true);
        csz.A0n(this);
        SsJ ssJA0c = AbstractC1603L6w.A0c(this);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        L7G l7gA03 = L7G.A03(this, 84);
        F3S f3s = new F3S();
        f3s.A00 = l7gA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        4HX.A12(this, v2k, f3s, ssJA0c, 1);
        ((C5232MkB) 18k.A0n(this.A02)).A0C.set(true);
        C4772MbP c4772MbP = (C4772MbP) 18k.A0n(this.A03);
        if (this.A00 == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        c4772MbP.A02("optin_dialog_rendered");
    }

    public void onResume() {
        int iA00 = 05s.A00(-1786923792);
        super.onResume();
        AbstractC1602L6v.A0n(this.A04).markerPoint(238954909, this.A01, "optin_screen_is_interactable");
        05s.A07(-465994753, iA00);
    }
}
