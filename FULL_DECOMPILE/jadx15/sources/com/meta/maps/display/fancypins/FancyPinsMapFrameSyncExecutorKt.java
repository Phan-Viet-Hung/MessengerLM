package com.meta.maps.display.fancypins;

import X.0Uz;
import X.0V3;
import android.os.Handler;
import android.os.Message;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class FancyPinsMapFrameSyncExecutorKt {
    public static final boolean TRACING_ENABLED = false;
    public static final 0V3 mainThreadHandler$delegate = 0Uz.A01(FancyPinsMapFrameSyncExecutorKt$mainThreadHandler$2.INSTANCE);

    public static final Handler getMainThreadHandler() {
        return (Handler) mainThreadHandler$delegate.getValue();
    }

    public static final void postToMainThreadAsynchronously(Runnable runnable) {
        Handler mainThreadHandler = getMainThreadHandler();
        Message messageObtain = Message.obtain(getMainThreadHandler(), runnable);
        messageObtain.setAsynchronous(true);
        mainThreadHandler.sendMessage(messageObtain);
    }

    public static final Object traceSection(String str, Function0 function0) {
        return function0.invoke();
    }
}
