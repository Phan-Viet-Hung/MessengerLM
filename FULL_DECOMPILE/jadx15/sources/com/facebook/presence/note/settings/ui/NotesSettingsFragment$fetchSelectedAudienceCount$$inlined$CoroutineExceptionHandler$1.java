package com.facebook.presence.note.settings.ui;

import X.0sS;
import X.4sK;
import X.5dA;
import X.7Ce;
import X.C1790LFh;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesSettingsFragment$fetchSelectedAudienceCount$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ C1790LFh this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesSettingsFragment$fetchSelectedAudienceCount$$inlined$CoroutineExceptionHandler$1(7Ce r1, C1790LFh c1790LFh) {
        super(r1);
        this.this$0 = c1790LFh;
    }

    public void handleException(4sK r3, Throwable th) {
        0sS.A0H("NotesPreferenceFragment", "Failed custom audience operation", th);
        C1790LFh.A03(this.this$0, 0);
    }
}
