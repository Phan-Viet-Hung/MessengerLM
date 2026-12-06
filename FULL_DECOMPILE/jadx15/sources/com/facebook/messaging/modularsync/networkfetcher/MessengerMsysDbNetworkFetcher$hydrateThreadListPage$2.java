package com.facebook.messaging.modularsync.networkfetcher;

import X.18k;
import X.1G5;
import X.5Bx;
import X.9op;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher$hydrateThreadListPage$2", f = "MessengerMsysDbNetworkFetcher.kt", l = {1263, 1271, 1273}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MessengerMsysDbNetworkFetcher$hydrateThreadListPage$2 extends Vuz implements fum {
    public final /* synthetic */ 9op $cursor;
    public final /* synthetic */ 1G5 $observer;
    public final /* synthetic */ long $parentThreadKey;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ MessengerMsysDbNetworkFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerMsysDbNetworkFetcher$hydrateThreadListPage$2(MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher, 9op r3, 5Bx r4, 1G5 r5, long j) {
        super(2, r4);
        this.this$0 = messengerMsysDbNetworkFetcher;
        this.$parentThreadKey = j;
        this.$cursor = r3;
        this.$observer = r5;
    }

    public final 5Bx create(Object obj, 5Bx r9) {
        return new MessengerMsysDbNetworkFetcher$hydrateThreadListPage$2(this.this$0, this.$cursor, r9, this.$observer, this.$parentThreadKey);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00e0 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004a, code lost:
    
        if (r11 == r7) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher$hydrateThreadListPage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
