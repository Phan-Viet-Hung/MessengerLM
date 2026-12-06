package com.facebook.presence.note.ui.creation;

import X.4sK;
import X.5dA;
import X.7Ce;
import X.C2461LcT;
import X.C5218Mjw;
import androidx.fragment.app.FragmentActivity;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesCreationFragment$createPrompt$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ FragmentActivity $activity$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesCreationFragment$createPrompt$$inlined$CoroutineExceptionHandler$1(7Ce r1, FragmentActivity fragmentActivity) {
        super(r1);
        this.$activity$inlined = fragmentActivity;
    }

    public void handleException(4sK r4, Throwable th) {
        C5218Mjw.A00.A01(this.$activity$inlined, C2461LcT.A00(th));
    }
}
