package com.facebook.presence.status.viewer;

import X.04M;
import X.1EX;
import X.1Ef;
import X.1F2;
import X.4sK;
import X.5dA;
import X.7Ce;
import X.AbstractC1602L6v;
import X.AbstractC1603L6w;
import X.C5843MwR;
import X.NIB;
import android.content.Context;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SelfStatusViewerDelegate$deleteNote$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ Context $appContext$inlined;
    public final /* synthetic */ C5843MwR this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfStatusViewerDelegate$deleteNote$$inlined$CoroutineExceptionHandler$1(7Ce r1, C5843MwR c5843MwR, Context context) {
        super(r1);
        this.this$0 = c5843MwR;
        this.$appContext$inlined = context;
    }

    public void handleException(4sK r5, Throwable th) {
        try {
            AbstractC1603L6w.A1H(AbstractC1602L6v.A0W(this.this$0.A03), "status_legacy_delete_threw", "SelfStatusViewerDelegate", th);
        } catch (Throwable th2) {
            04M.A00(th2);
        }
        1F2 r3 = 1Ef.A01(1EX.A01());
        NIB.A03(this.$appContext$inlined, this.this$0, r3, 81);
    }
}
