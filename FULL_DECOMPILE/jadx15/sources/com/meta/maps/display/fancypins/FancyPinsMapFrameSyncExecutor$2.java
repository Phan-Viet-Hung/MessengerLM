package com.meta.maps.display.fancypins;

import X.csz;
import X.ct3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final /* synthetic */ class FancyPinsMapFrameSyncExecutor$2 extends ct3 implements Function1 {
    public static final FancyPinsMapFrameSyncExecutor$2 INSTANCE = new FancyPinsMapFrameSyncExecutor$2();

    public FancyPinsMapFrameSyncExecutor$2() {
        super(1, FancyPinsMapFrameSyncExecutorKt.class, "postToMainThreadAsynchronously", "postToMainThreadAsynchronously(Ljava/lang/Runnable;)V", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Runnable runnable = (Runnable) obj;
        csz.A0n(runnable);
        FancyPinsMapFrameSyncExecutorKt.postToMainThreadAsynchronously(runnable);
        return Unit.INSTANCE;
    }

    public final void invoke(Runnable runnable) {
        csz.A0n(runnable);
        FancyPinsMapFrameSyncExecutorKt.postToMainThreadAsynchronously(runnable);
    }
}
