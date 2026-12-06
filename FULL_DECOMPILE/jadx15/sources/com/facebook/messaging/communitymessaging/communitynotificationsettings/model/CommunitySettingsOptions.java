package com.facebook.messaging.communitymessaging.communitynotificationsettings.model;

import X.001;
import X.0SF;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface CommunitySettingsOptions {
    static String A00(int i) {
        if (i == 0) {
            return "ALL";
        }
        if (i == 1) {
            return "MENTIONS_AND_REPLIES";
        }
        if (i == 2) {
            return "NONE";
        }
        if (i == 3) {
            return "SUGGESTED";
        }
        throw 001.A0Q(0SF.A0V("Invalid tag: ", i));
    }
}
