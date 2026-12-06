package X;

import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.meta.hatch.discovery.HatchVmWakeClient;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NGR extends 5zr {
    public final int $t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public final Object A0D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NGR(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A0D = obj;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        this.A04 = obj;
        this.A01 |= Integer.MIN_VALUE;
        return i != 0 ? ((HatchVmWakeClient) this.A0D).G72((Integer) null, (String) null, (String) null, this, 0) : ((MetaAiRsysSdk) this.A0D).A02(null, null, null, null, this);
    }
}
