package com.facebook.messaging.msys.thread.admin.plugins.actiongetter.arenamarket;

import X.Avf;
import X.Bwn;
import X.C2550LeZ;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ArenaMarketDetailsAction {
    public static final Bwn A00(Long l, String str) {
        if (str != null && str.length() != 0 && l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                C2550LeZ c2550LeZ = new C2550LeZ();
                c2550LeZ.A02 = str;
                c2550LeZ.A00 = jLongValue;
                c2550LeZ.A01 = Avf.A0O;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2550LeZ;
            }
        }
        return Avf.A1Y;
    }
}
