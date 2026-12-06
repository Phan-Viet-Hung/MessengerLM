package com.facebook.zero.cma.errors;

import X.0I6;
import X.0sS;
import X.3dx;
import X.4sK;
import X.5dA;
import X.7Ce;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FbZeroExceptionHandlerKt$fbZeroExceptionHandler$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ String $category$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbZeroExceptionHandlerKt$fbZeroExceptionHandler$$inlined$CoroutineExceptionHandler$1(7Ce r1, String str) {
        super(r1);
        this.$category$inlined = str;
    }

    public void handleException(4sK r4, Throwable th) {
        if (th instanceof CancellationException) {
            return;
        }
        0sS.A0K("FbZeroExceptionHandler", "fbZeroExceptionHandler %s", new Object[]{this.$category$inlined});
        0sS.A0H("FbZeroExceptionHandler", "Exception:", th);
        0I6 r0 = 3dx.A00().AT6(this.$category$inlined, 238954923);
        if (r0 != null) {
            r0.Ffh(th);
            r0.report();
        }
    }
}
