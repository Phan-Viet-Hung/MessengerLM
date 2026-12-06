package com.facebook.fds.splitscreenbottomsheet;

import X.195;
import X.LFa;
import X.NS0;
import X.Riv;
import X.Skh;
import X.csz;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SplitScreenSheetContainerFragmentFactory implements NS0 {
    @Override // X.NS0
    public Fragment Acm(Intent intent, FbUserSession fbUserSession) {
        Integer numA1Q;
        Fragment fragmentAcm;
        csz.A0n(fbUserSession);
        String stringExtra = intent.getStringExtra("split_screen_content_fragment_type");
        if (stringExtra != null && (numA1Q = Skh.A1Q(stringExtra)) != null) {
            NS0 ns0A01 = ((Riv) 195.A02(165961)).A01(numA1Q.intValue());
            if (ns0A01 != null && (fragmentAcm = ns0A01.Acm(intent, fbUserSession)) != null) {
                LFa lFa = new LFa();
                lFa.A00 = fragmentAcm;
                return lFa;
            }
        }
        return null;
    }
}
