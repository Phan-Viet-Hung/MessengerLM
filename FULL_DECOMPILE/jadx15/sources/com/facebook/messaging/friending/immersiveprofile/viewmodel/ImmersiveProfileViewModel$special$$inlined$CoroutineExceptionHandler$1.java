package com.facebook.messaging.friending.immersiveprofile.viewmodel;

import X.0sS;
import X.4sK;
import X.5dA;
import X.7Ce;
import X.Dhh;
import X.J13;
import X.Yoq;
import X.csz;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImmersiveProfileViewModel$special$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ ImmersiveProfileViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImmersiveProfileViewModel$special$$inlined$CoroutineExceptionHandler$1(7Ce r1, ImmersiveProfileViewModel immersiveProfileViewModel) {
        super(r1);
        this.this$0 = immersiveProfileViewModel;
    }

    public void handleException(4sK r4, Throwable th) {
        0sS.A0H("ImmersiveProfileViewModel", "Failed to load immersive profile", th);
        Yoq yoq = this.this$0.A01;
        csz.A0n(th);
        J13 j13 = new J13();
        j13.A00 = th;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Dhh.A1I(yoq, j13);
    }
}
