package com.facebook.presence.status.creation.closefriends.api;

import X.18k;
import X.1B2;
import X.5Bx;
import X.csz;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface CloseFriendsConsumptionHelper {
    static boolean A00(FbUserSession fbUserSession) {
        csz.A0q(fbUserSession, 0);
        try {
            return 18k.A1Y(1B2.A06(), 72342079789738149L);
        } catch (Exception unused) {
            return false;
        }
    }

    Object A8j(FbUserSession fbUserSession, String str, String str2, String str3, String str4, 5Bx r6);

    Object BHX(FbUserSession fbUserSession, 5Bx r2);
}
