package com.facebook.messaging.notify.settings;

import X.001;
import X.0SF;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Target({ElementType.TYPE, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
public @interface GroupSetting$GroupSettingPreference {
    static String A00(int i) {
        if (i == 0) {
            return "ALL";
        }
        if (i == 4) {
            return "NONE";
        }
        if (i == 5) {
            return "MENTIONS_AND_REPLIES";
        }
        if (i == 6) {
            return "SUGGESTED";
        }
        throw 001.A0Q(0SF.A0V("Invalid tag: ", i));
    }
}
