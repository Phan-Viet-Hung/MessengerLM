package com.meta.metaai.shared.litho.ui.coreux.imagine;

import X.0sS;
import X.4sK;
import X.5dA;
import X.7Ce;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAIImagineResultComponent$createImage$1$1$onFailure$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public MetaAIImagineResultComponent$createImage$1$1$onFailure$$inlined$CoroutineExceptionHandler$1(7Ce r1) {
        super(r1);
    }

    public void handleException(4sK r3, Throwable th) {
        0sS.A0H("MetaAIImagineResult", "Coroutine failed in image fallback", th);
    }
}
