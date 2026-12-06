package com.facebook.messaging.msys.thread.admin.plugins.actiongetter.task;

import X.0Rv;
import X.0V3;
import X.18l;
import X.Avf;
import X.C2551Lea;
import X.L75;
import android.content.res.Resources;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAITaskViewAction {
    public final 0V3 A00 = L75.A03(0Rv.A0C, 52);

    public final C2551Lea A00(Long l, Long l2, String str) {
        Avf avf = Avf.A2N;
        if (str == null) {
            str = 18l.A0i((Resources) this.A00.getValue(), 2132040795);
        }
        C2551Lea c2551Lea = new C2551Lea();
        c2551Lea.A02 = l2;
        c2551Lea.A01 = l;
        c2551Lea.A00 = avf;
        c2551Lea.A03 = str;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2551Lea;
    }
}
