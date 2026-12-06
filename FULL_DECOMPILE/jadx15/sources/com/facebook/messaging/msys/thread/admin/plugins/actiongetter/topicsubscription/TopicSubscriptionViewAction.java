package com.facebook.messaging.msys.thread.admin.plugins.actiongetter.topicsubscription;

import X.0Rv;
import X.0V3;
import X.18l;
import X.Avf;
import X.C2552Leb;
import X.L75;
import android.content.res.Resources;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class TopicSubscriptionViewAction {
    public final 0V3 A00 = L75.A03(0Rv.A0C, 53);

    public final C2552Leb A00(Long l, Long l2, String str) {
        Avf avf = Avf.A2R;
        if (str == null) {
            str = 18l.A0i((Resources) this.A00.getValue(), 2132040795);
        }
        C2552Leb c2552Leb = new C2552Leb();
        c2552Leb.A02 = l2;
        c2552Leb.A01 = l;
        c2552Leb.A00 = avf;
        c2552Leb.A03 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2552Leb;
    }
}
