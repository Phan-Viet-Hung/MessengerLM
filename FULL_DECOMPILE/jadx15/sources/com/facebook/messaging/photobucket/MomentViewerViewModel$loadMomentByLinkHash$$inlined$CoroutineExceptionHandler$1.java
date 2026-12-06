package com.facebook.messaging.photobucket;

import X.0sS;
import X.4sK;
import X.5dA;
import X.7Ce;
import X.Hw7;
import X.Iqm;
import X.Yoq;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MomentViewerViewModel$loadMomentByLinkHash$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ Hw7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentViewerViewModel$loadMomentByLinkHash$$inlined$CoroutineExceptionHandler$1(7Ce r1, Hw7 hw7) {
        super(r1);
        this.this$0 = hw7;
    }

    public void handleException(4sK r4, Throwable th) {
        Object value;
        0sS.A0H("MomentViewerVM", "Unexpected error loading moment by link hash", th);
        Yoq yoq = this.this$0.A0B;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, Iqm.A04((Iqm) value)));
    }
}
