package com.facebook.rtc.notification.metaai;

import X.002;
import X.0Md;
import X.0SF;
import X.141;
import X.18n;
import X.4KQ;
import X.4de;
import X.ANQ;
import X.C4342MLn;
import X.JuX;
import X.MSL;
import X.NIE;
import X.NTG;
import X.csz;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAiVoiceBroadcastReceiver extends 141 {
    public void A06(Context context, Intent intent, 0Md r10) {
        FbUserSession fbUserSessionA00;
        csz.A0o(intent);
        4de r5 = 4de.A00;
        r5.A03("MetaAiVoiceBroadcastReceiver", 002.A0N("onReceive intent: ", intent.getExtras()), (Throwable) null);
        Bundle bundleExtra = intent.getBundleExtra(ANQ.A00(787));
        if (bundleExtra == null || (fbUserSessionA00 = JuX.A00(bundleExtra)) == null) {
            r5.A04("MetaAiVoiceBroadcastReceiver", "No FOA user session found in intent", (Throwable) null);
            return;
        }
        NTG ntgA00 = MSL.A00(fbUserSessionA00);
        csz.A0a(ntgA00);
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionBS0 = ntgA00.BS0();
        if (metaAiRsysSdkRealTimeSessionBS0 == null) {
            r5.A04("MetaAiVoiceBroadcastReceiver", "No current session found", (Throwable) null);
            return;
        }
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -832170377) {
                if (iHashCode == 1565025257 && action.equals(ANQ.A00(744))) {
                    NIE.A07(metaAiRsysSdkRealTimeSessionBS0, 4KQ.A00, 3);
                    return;
                }
            } else if (action.equals(ANQ.A00(745))) {
                metaAiRsysSdkRealTimeSessionBS0.FkM(!18n.A1X(((C4342MLn) metaAiRsysSdkRealTimeSessionBS0.A0U.getValue()).A08));
                return;
            }
        }
        r5.A03("MetaAiVoiceBroadcastReceiver", 0SF.A0b("Unhandled intent action: ", intent.getAction()), (Throwable) null);
    }
}
