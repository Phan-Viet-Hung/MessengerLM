package com.facebook.presence.note.ui.creation;

import X.4sK;
import X.5dA;
import X.7Ce;
import android.app.Dialog;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesCreationFragment$replacePrompt$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ NotesCreationFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesCreationFragment$replacePrompt$$inlined$CoroutineExceptionHandler$1(7Ce r1, NotesCreationFragment notesCreationFragment) {
        super(r1);
        this.this$0 = notesCreationFragment;
    }

    public void handleException(4sK r2, Throwable th) {
        ((Dialog) this.this$0.A1F.getValue()).dismiss();
    }
}
