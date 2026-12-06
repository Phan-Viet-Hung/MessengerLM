package X;

import com.facebook.messaging.quicksnap.creation.audiencedial.listeditor.data.MsgrQuicksnapCandidateOrder;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGU extends 5zr {
    public final int $t = 1;
    public int A00;
    public int A01;
    public int A02;
    public Object A03;
    public Object A04;

    public NGU(5Bx r2) {
        super(r2);
    }

    public final Object invokeSuspend(Object obj) {
        if (this.$t != 0) {
            this.A04 = obj;
            this.A02 |= Integer.MIN_VALUE;
            return NIC.A02(null, this);
        }
        this.A03 = obj;
        this.A02 |= Integer.MIN_VALUE;
        return ((MsgrQuicksnapCandidateOrder) this.A04).A07(0, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGU(MsgrQuicksnapCandidateOrder msgrQuicksnapCandidateOrder, 5Bx r3) {
        super(r3);
        this.A04 = msgrQuicksnapCandidateOrder;
    }
}
