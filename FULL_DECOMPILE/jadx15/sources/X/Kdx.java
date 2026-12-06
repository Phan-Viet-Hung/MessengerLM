package X;

import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kdx extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kdx(MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A05 = messengerMsysDbNetworkFetcher;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A04 = obj;
        this.A01 |= Integer.MIN_VALUE;
        MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = (MessengerMsysDbNetworkFetcher) this.A05;
        return i != 0 ? MessengerMsysDbNetworkFetcher.A0G(messengerMsysDbNetworkFetcher, this, 0, 0L, 0L) : MessengerMsysDbNetworkFetcher.A0F(messengerMsysDbNetworkFetcher, this, 0, 0L, 0L);
    }
}
