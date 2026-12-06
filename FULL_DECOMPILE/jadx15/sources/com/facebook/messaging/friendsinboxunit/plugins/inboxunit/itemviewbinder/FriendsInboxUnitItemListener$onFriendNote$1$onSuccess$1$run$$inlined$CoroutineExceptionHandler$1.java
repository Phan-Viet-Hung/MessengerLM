package com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemviewbinder;

import X.0sS;
import X.18j;
import X.4sK;
import X.5dA;
import X.7Ce;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$run$$inlined$CoroutineExceptionHandler$1 extends 5dA implements CoroutineExceptionHandler {
    public FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$run$$inlined$CoroutineExceptionHandler$1(7Ce r1) {
        super(r1);
    }

    public void handleException(4sK r3, Throwable th) {
        0sS.A0H(18j.A00(13), "Failed to fetch notes for chained viewer", th);
    }
}
