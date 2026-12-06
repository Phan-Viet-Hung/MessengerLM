package com.facebook.messaging.modularsync.networkfetcher;

import X.002;
import X.04M;
import X.18k;
import X.18m;
import X.19I;
import X.1G5;
import X.1HI;
import X.1HN;
import X.20L;
import X.269;
import X.37V;
import X.390;
import X.4HW;
import X.5Bx;
import X.5He;
import X.5Jf;
import X.5Oq;
import X.7Br;
import X.C0134KSk;
import X.HqT;
import X.J6a;
import X.Vuz;
import X.fum;
import app.hushmessenger.extension.TonePalette;
import com.facebook.msys.mca.MailboxObservable;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@DebugMetadata(c = "com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher$hydrateMessageListPage$2", f = "MessengerMsysDbNetworkFetcher.kt", l = {2010, 2022}, m = "invokeSuspend", v = TonePalette.NEUTRAL_VARIANT)
public final class MessengerMsysDbNetworkFetcher$hydrateMessageListPage$2 extends Vuz implements fum {
    public final /* synthetic */ int $direction;
    public final /* synthetic */ long $fetchAnchor;
    public final /* synthetic */ long $observeAnchor;
    public final /* synthetic */ 1G5 $observer;
    public final /* synthetic */ long $threadKeyLong;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ MessengerMsysDbNetworkFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessengerMsysDbNetworkFetcher$hydrateMessageListPage$2(MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher, 5Bx r3, 1G5 r4, int i, long j, long j2, long j3) {
        super(2, r3);
        this.this$0 = messengerMsysDbNetworkFetcher;
        this.$threadKeyLong = j;
        this.$fetchAnchor = j2;
        this.$direction = i;
        this.$observeAnchor = j3;
        this.$observer = r4;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = this.this$0;
        long j = this.$threadKeyLong;
        long j2 = this.$fetchAnchor;
        return new MessengerMsysDbNetworkFetcher$hydrateMessageListPage$2(messengerMsysDbNetworkFetcher, r13, this.$observer, this.$direction, j, j2, this.$observeAnchor);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        5Oq r3;
        Object objA1B;
        Object objAQi = obj;
        1HI r7 = 1HI.A02;
        int i = this.label;
        if (i == 0) {
            04M.A01(objAQi);
            r3 = new 1HN((5Jf) null);
            objA1B = 4HW.A1B(false);
            ((20L) 19I.A0F(this.this$0.A07)).A04(HqT.A01(objA1B, r3, 70), 7Br.A0w(this.$threadKeyLong), 7Br.A0w(this.$fetchAnchor), 7Br.A0v(this.$direction));
            1HN r11 = new 1HN((5Jf) null);
            269 r10 = MessengerMsysDbNetworkFetcher.A00(this.this$0);
            long j = this.$threadKeyLong;
            long j2 = this.$observeAnchor;
            boolean zA0q = 002.A0q(this.$direction, 1);
            5He r13 = 18k.A0a(r10, 0);
            37V r12 = 390.A06(r13);
            int iA02 = 390.A02(r12, "mdcoreMessageListRangeLoadingObserverCreate");
            18k.A1T(18m.A1L(r12, r13, new C0134KSk(r12, new J6a(r13, r10), r10, iA02, j, j2, zA0q)), iA02);
            HqT.A03(r12, this.$observer, r11, 71);
            this.L$0 = r3;
            this.L$1 = objA1B;
            this.L$2 = null;
            this.label = 1;
            objAQi = r11.AQi(this);
            if (objAQi != r7) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw 18k.A0i();
            }
            04M.A01(objAQi);
            return obj;
        }
        objA1B = this.L$1;
        r3 = (5Oq) this.L$0;
        04M.A01(objAQi);
        ((MailboxObservable) objAQi).addResultCallback(HqT.A01(objA1B, r3, 72));
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.label = 2;
        Object objAQi2 = r3.AQi(this);
        return objAQi2 != r7 ? objAQi2 : r7;
    }
}
