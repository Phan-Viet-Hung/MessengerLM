package com.facebook.rsys.appdrivenaudio.gen;

import X.hKP;
import com.facebook.djinni.msys.infra.McfReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class NativeAppDrivenAudioDevice {

    public final class CProxy extends NativeAppDrivenAudioDevice {
        static {
            hKP.A00();
        }

        public static native AppDrivenAudioDevice create();

        public static native NativeAppDrivenAudioDevice createFromMcfType(McfReference mcfReference);

        public static native long nativeGetMcfTypeId();
    }
}
