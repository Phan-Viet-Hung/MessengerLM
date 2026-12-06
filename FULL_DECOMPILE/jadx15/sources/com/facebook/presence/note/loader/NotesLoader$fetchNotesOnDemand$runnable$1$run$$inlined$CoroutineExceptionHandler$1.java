package com.facebook.presence.note.loader;

import X.18j;
import X.1DJ;
import X.2DB;
import X.4sK;
import X.5dA;
import X.7Ce;
import com.facebook.auth.usersession.FbUserSession;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NotesLoader$fetchNotesOnDemand$runnable$1$run$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public final /* synthetic */ FbUserSession $fbUserSession$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesLoader$fetchNotesOnDemand$runnable$1$run$$inlined$CoroutineExceptionHandler$1(7Ce r1, FbUserSession fbUserSession) {
        super(r1);
        this.$fbUserSession$inlined = fbUserSession;
    }

    public void handleException(4sK r4, Throwable th) {
        ((2DB) 1DJ.A06(this.$fbUserSession$inlined, 114803)).A02(18j.A00(594), "error fetching notes on demand", th);
    }
}
