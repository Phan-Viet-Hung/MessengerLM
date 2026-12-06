package com.facebook.messaging.modularsync.networkfetcher;

import X.18k;
import X.1G5;
import X.5Bx;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher$hydrateMessageIsland$2", f = "MessengerMsysDbNetworkFetcher.kt", l = {2222, 2231, 2232}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MessengerMsysDbNetworkFetcher$hydrateMessageIsland$2 extends Vuz implements fum {
    public final /* synthetic */ String $anchoredMessageId;
    public final /* synthetic */ int $count;
    public final /* synthetic */ 1G5 $observer;
    public final /* synthetic */ long $threadKeyLong;
    public final /* synthetic */ int $threadType;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ MessengerMsysDbNetworkFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerMsysDbNetworkFetcher$hydrateMessageIsland$2(MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher, String str, 5Bx r4, 1G5 r5, int i, int i2, long j) {
        super(2, r4);
        this.this$0 = messengerMsysDbNetworkFetcher;
        this.$threadKeyLong = j;
        this.$anchoredMessageId = str;
        this.$threadType = i;
        this.$count = i2;
        this.$observer = r5;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = this.this$0;
        long j = this.$threadKeyLong;
        return new MessengerMsysDbNetworkFetcher$hydrateMessageIsland$2(messengerMsysDbNetworkFetcher, this.$anchoredMessageId, r11, this.$observer, this.$threadType, this.$count, j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00e9 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00a1, code lost:
    
        if (r1 == r6) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher$hydrateMessageIsland$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
