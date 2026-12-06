package com.facebook.presence.note.ui.consumption.prompts;

import X.4sK;
import X.5dA;
import X.7Ce;
import X.C4703MaF;
import android.app.Dialog;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotePromptResponseSelfConsumptionController$deletePromptResponse$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ C4703MaF this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotePromptResponseSelfConsumptionController$deletePromptResponse$$inlined$CoroutineExceptionHandler$1(7Ce r1, C4703MaF c4703MaF) {
        super(r1);
        this.this$0 = c4703MaF;
    }

    public void handleException(4sK r2, Throwable th) {
        ((Dialog) this.this$0.A0E.getValue()).dismiss();
    }
}
