package com.facebook.presence.note.ui.consumption.common;

import X.0V3;
import X.4sK;
import X.5dA;
import X.7Ce;
import X.C2461LcT;
import X.C5218Mjw;
import android.app.Dialog;
import android.content.Context;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotePromptDeletionConfirmationDialog$showDialog$2$onClick$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ Context $context$inlined;
    public final /* synthetic */ 0V3 $progressDialog$delegate$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotePromptDeletionConfirmationDialog$showDialog$2$onClick$$inlined$CoroutineExceptionHandler$1(7Ce r1, Context context, 0V3 r3) {
        super(r1);
        this.$context$inlined = context;
        this.$progressDialog$delegate$inlined = r3;
    }

    public void handleException(4sK r3, Throwable th) {
        ((Dialog) this.$progressDialog$delegate$inlined.getValue()).dismiss();
        C5218Mjw.A00(this.$context$inlined, C2461LcT.A00(th));
    }
}
