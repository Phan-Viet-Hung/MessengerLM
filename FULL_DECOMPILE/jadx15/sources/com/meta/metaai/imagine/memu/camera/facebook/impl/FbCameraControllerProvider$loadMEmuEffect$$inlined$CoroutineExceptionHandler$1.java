package com.meta.metaai.imagine.memu.camera.facebook.impl;

import X.4sK;
import X.5dA;
import X.7Ce;
import X.iHc;
import X.iHd;
import com.facebook.tigon.TigonErrorException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FbCameraControllerProvider$loadMEmuEffect$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ Function1 $onResult$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbCameraControllerProvider$loadMEmuEffect$$inlined$CoroutineExceptionHandler$1(7Ce r1, Function1 function1) {
        super(r1);
        this.$onResult$inlined = function1;
    }

    public void handleException(4sK r3, Throwable th) {
        this.$onResult$inlined.invoke(th instanceof TigonErrorException ? iHd.A00 : iHc.A00);
    }
}
