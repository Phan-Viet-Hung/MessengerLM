package com.facebook.presence.note.settings.audiencepicker;

import X.0sS;
import X.4sK;
import X.5dA;
import X.7Ce;
import X.C1789LFg;
import com.google.common.collect.ImmutableList;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesAudiencePickerFragment$openContactPickerFragment$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ C1789LFg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesAudiencePickerFragment$openContactPickerFragment$$inlined$CoroutineExceptionHandler$1(7Ce r1, C1789LFg c1789LFg) {
        super(r1);
        this.this$0 = c1789LFg;
    }

    public void handleException(4sK r3, Throwable th) {
        0sS.A0H(C1789LFg.__redex_internal_original_name, "Failed custom audience operation", th);
        C1789LFg.A03(this.this$0, ImmutableList.builder().build());
    }
}
