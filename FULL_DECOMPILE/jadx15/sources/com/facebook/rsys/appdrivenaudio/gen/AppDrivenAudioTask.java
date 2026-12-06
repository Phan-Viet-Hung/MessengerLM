package com.facebook.rsys.appdrivenaudio.gen;

import X.656;
import X.C5556Mro;
import X.hKP;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AppDrivenAudioTask {
    public static 656 CONVERTER = C5556Mro.A00(2);

    public final class CProxy extends AppDrivenAudioTask {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            hKP.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native AppDrivenAudioTask createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof AppDrivenAudioTask)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.appdrivenaudio.gen.AppDrivenAudioTask
        public native void run();
    }

    public abstract void run();
}
