package X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlH extends Vuw implements Function1 {
    public final int $t;
    public final long A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlH(long j, int i) {
        super(1);
        this.$t = i;
        this.A00 = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.$t != 0) {
            int iA00 = 001.A00(obj);
            int iA01 = 2Zc.A00(this.A00) / 2;
            if (iA01 > ((double) iA00) * 0.95d) {
                iA00 = iA01;
            }
            return Integer.valueOf(iA00);
        }
        List list = (List) obj;
        csz.A0n(list);
        long j = this.A00;
        for (Object obj2 : list) {
            if (((IpT) obj2).A00 == j) {
                return obj2;
            }
        }
        return null;
    }
}
