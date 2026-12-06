package X;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: X.Myo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5987Myo implements fko {
    public final int $t;
    public final Object A00;

    public C5987Myo(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ void Es8(Object obj) {
        if (this.$t == 0) {
            5Vl r4 = (5Vl) obj;
            csz.A0n(r4);
            C1796LFo c1796LFo = (C1796LFo) this.A00;
            ((Executor) c1796LFo.A0F.get()).execute(new NA3(c1796LFo, r4));
            return;
        }
        4xa r5 = (4xa) obj;
        csz.A0n(r5);
        LDU ldu = (LDU) this.A00;
        Yoq yoq = ldu.A0D;
        Object obj2 = r5.A00;
        if (obj2 == null) {
            obj2 = 5Bo.A06;
        }
        yoq.Fpa(obj2);
        LDU.A04(ldu);
    }
}
