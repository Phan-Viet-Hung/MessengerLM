package X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.nux.P2mNuxFragment;
import com.facebook.payments.p2m.nux.model.P2mNuxModel;
import com.facebook.payments.p2m.nux.model.P2mNuxValuePropModel;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LaW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2347LaW extends KII implements ACg {
    public String C00() {
        return "7987";
    }

    public Integer D6q(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, String str) {
        return 0Rv.A00;
    }

    public ImmutableList DM6() {
        return ImmutableList.of(new InterstitialTrigger(543, (String) null));
    }

    public void FKi(Context context, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, Object obj) {
        if (obj != null) {
            C4661MYj c4661MYj = (C4661MYj) obj;
            Context context2 = c4661MYj.A00;
            Bi5 bi5 = c4661MYj.A05;
            MigColorScheme migColorSchemeA0W = ANS.A0W(bi5.A00);
            csz.A0o(migColorSchemeA0W);
            ArrayList arrayListA0z = 001.A0z();
            int iCmN = migColorSchemeA0W.CmN();
            arrayListA0z.add(new P2mNuxValuePropModel(1i4.A21, context2.getString(2132019718), context2.getString(2132019719), iCmN));
            int iB9f = migColorSchemeA0W.B9f();
            arrayListA0z.add(new P2mNuxValuePropModel(1i4.A4O, context2.getString(2132019720), context2.getString(2132019721), iB9f));
            int iBpM = migColorSchemeA0W.BpM();
            arrayListA0z.add(new P2mNuxValuePropModel(1i4.A2s, context2.getString(2132019722), context2.getString(2132019723), iBpM));
            ImmutableList.of();
            String string = context2.getString(2132019717);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf(arrayListA0z);
            String string2 = context2.getString(2132022449);
            P2mNuxModel p2mNuxModel = new P2mNuxModel();
            p2mNuxModel.A02 = "";
            p2mNuxModel.A03 = string;
            p2mNuxModel.A00 = 2132607122;
            p2mNuxModel.A04 = string2;
            p2mNuxModel.A05 = "";
            p2mNuxModel.A01 = immutableListCopyOf;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Bundle bundleA06 = 001.A06();
            bundleA06.putParcelable("nux_data", p2mNuxModel);
            P2mNuxFragment p2mNuxFragment = new P2mNuxFragment();
            p2mNuxFragment.setArguments(bundleA06);
            p2mNuxFragment.A01 = new DBk(c4661MYj.A02, c4661MYj.A03, c4661MYj.A04, bi5, p2mNuxFragment);
            p2mNuxFragment.A1L(c4661MYj.A01.DCY(), "P2mNuxFragment");
        }
    }
}
