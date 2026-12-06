package com.facebook.messaging.neue.nux.messenger;

import X.001;
import X.18k;
import X.18m;
import X.190;
import X.195;
import X.1Dr;
import X.1Mb;
import X.3eF;
import X.6C1;
import X.7Bs;
import X.AbstractC4555MUg;
import X.L74;
import X.MWE;
import X.QJC;
import X.QML;
import X.QOK;
import X.Skk;
import X.Srx;
import X.T1m;
import X.T1n;
import X.T1o;
import X.U9o;
import X.U9p;
import X.UvK;
import X.ViJ;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.bloks.messenger.hosting.screens.MSGAppScreenConfig;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NeuNuxLoggedInPasswordResetFragment extends NuxFragment implements CallerContextable, INeueNuxMilestoneFragment {
    public String A1p() {
        return "logged_in_password_reset";
    }

    public void A1q(Bundle bundle) {
        Context context = getContext();
        if (context == null) {
            throw 001.A0P();
        }
        QML.A00(context);
        String str = 1Mb.A00((1Mb) 195.A02(164762)).A01;
        int iC7j = (int) ((6C1) ((MWE) 190.A03(131407)).A00.DRE()).C7j(AbstractC4555MUg.A00, 1Dr.A07);
        FbSharedPreferences fbSharedPreferencesA0K = 18m.A0K();
        String strA0s = 7Bs.A0s(fbSharedPreferencesA0K, 3eF.A00);
        String strA02 = L74.A00.A02();
        HashMap mapA12 = 001.A12();
        mapA12.put("is_open_through_router", "false");
        mapA12.put("device_id", str);
        001.A1H("offline_experiment_group", mapA12, iC7j);
        mapA12.put("event_request_id", strA0s);
        mapA12.put("waterfall_id", strA02);
        mapA12.put("is_from_qp", 001.A0M());
        String strA0w = 18k.A0w(new JSONObject(mapA12));
        HashMap mapA13 = 001.A12();
        mapA13.put(QJC.A00(2), strA0w);
        navigateToResetPasswordScreen.dismissCallback.1 r4 = new navigateToResetPasswordScreen.dismissCallback.1(this, fbSharedPreferencesA0K);
        U9p u9p = T1o.A0b;
        T1n t1n = T1o.A0d;
        U9o u9o = U9o.A04;
        T1o t1oA03 = UvK.A03(u9p, t1n, T1m.A05, r4);
        QOK qok = new QOK();
        qok.A0A = t1oA03;
        Skk.A00(context, (SparseArray) null, new MSGAppScreenConfig(qok), (Srx) null, (ViJ) null, "com.bloks.www.caa.ar.reset_password", (String) null, 001.A0z(), 001.A12(), 001.A12(), mapA13, 0, 32);
    }
}
