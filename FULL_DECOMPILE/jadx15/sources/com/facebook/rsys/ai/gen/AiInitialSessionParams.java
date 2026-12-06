package com.facebook.rsys.ai.gen;

import X.hKO;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.outgoingcallconfig.gen.StateSyncMessage;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AiInitialSessionParams {

    public final class CProxy extends AiInitialSessionParams {
        static {
            hKO.A00();
        }

        public static native StateSyncMessage create(String str, int i, String str2, OptionalParams optionalParams);

        public static native AiInitialSessionParams createFromMcfType(McfReference mcfReference);

        public static native AiSessionCreateResult createWithSessionParams(String str, int i, String str2, OptionalParams optionalParams);

        public static native long nativeGetMcfTypeId();
    }
}
