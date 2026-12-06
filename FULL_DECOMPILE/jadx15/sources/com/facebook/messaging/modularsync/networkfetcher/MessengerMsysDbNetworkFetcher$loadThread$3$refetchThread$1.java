package com.facebook.messaging.modularsync.networkfetcher;

import X.04M;
import X.18k;
import X.1B2;
import X.1HI;
import X.5Bx;
import X.7Br;
import X.8UW;
import X.Vuz;
import app.hushmessenger.extension.TonePalette;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher$loadThread$3$refetchThread$1", f = "MessengerMsysDbNetworkFetcher.kt", l = {1637}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MessengerMsysDbNetworkFetcher$loadThread$3$refetchThread$1 extends Vuz implements Function1 {
    public final /* synthetic */ AtomicInteger $fetchAttempt;
    public final /* synthetic */ String $threadId;
    public int label;
    public final /* synthetic */ MessengerMsysDbNetworkFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerMsysDbNetworkFetcher$loadThread$3$refetchThread$1(MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher, String str, AtomicInteger atomicInteger, 5Bx r5) {
        super(1, r5);
        this.this$0 = messengerMsysDbNetworkFetcher;
        this.$threadId = str;
        this.$fetchAttempt = atomicInteger;
    }

    public final 5Bx create(5Bx r5) {
        return new MessengerMsysDbNetworkFetcher$loadThread$3$refetchThread$1(this.this$0, this.$threadId, this.$fetchAttempt, r5);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return create((5Bx) obj).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        1HI r6 = 1HI.A02;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
            return obj;
        }
        04M.A01(obj);
        MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = this.this$0;
        String str = this.$threadId;
        Integer numA0v = 7Br.A0v(this.$fetchAttempt.getAndIncrement());
        this.label = 1;
        8UW r0 = 8UW.A00;
        Object objA09 = MessengerMsysDbNetworkFetcher.A09(messengerMsysDbNetworkFetcher, numA0v, str, this, 18k.A1Y(1B2.A09(), 36320584218853396L));
        return objA09 == r6 ? r6 : objA09;
    }
}
