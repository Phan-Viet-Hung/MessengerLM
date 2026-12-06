package com.facebook.presence.note.ui.shared;

import X.0sS;
import X.4sK;
import X.5dA;
import X.7Ce;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesCreationScreenInfoManager$fetch$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ Function0 $onFailure$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesCreationScreenInfoManager$fetch$$inlined$CoroutineExceptionHandler$1(7Ce r1, Function0 function0) {
        super(r1);
        this.$onFailure$inlined = function0;
    }

    public void handleException(4sK r3, Throwable th) {
        0sS.A0H("NotesCreationScreenInfoManager", "Failed to fetch creation screen info", th);
        this.$onFailure$inlined.invoke();
    }
}
