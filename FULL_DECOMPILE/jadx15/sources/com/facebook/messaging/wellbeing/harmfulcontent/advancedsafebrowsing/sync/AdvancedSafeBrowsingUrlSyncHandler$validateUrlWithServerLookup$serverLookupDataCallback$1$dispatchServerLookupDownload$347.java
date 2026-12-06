package com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync;

import X.4sK;
import X.5dA;
import X.7Ce;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class AdvancedSafeBrowsingUrlSyncHandler$validateUrlWithServerLookup$serverLookupDataCallback$1$dispatchServerLookupDownload$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ Function1 $exceptionCallback$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedSafeBrowsingUrlSyncHandler$validateUrlWithServerLookup$serverLookupDataCallback$1$dispatchServerLookupDownload$$inlined$CoroutineExceptionHandler$1(7Ce r1, Function1 function1) {
        super(r1);
        this.$exceptionCallback$inlined = function1;
    }

    public void handleException(4sK r2, Throwable th) {
        this.$exceptionCallback$inlined.invoke(th);
    }
}
