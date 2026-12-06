package X;

import android.os.Handler;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NL6 extends Vuw implements Function0 {
    public final /* synthetic */ List $contentUnitTimestampsMs;
    public final /* synthetic */ Function0 $currentTimeMs;
    public final /* synthetic */ boolean $isFeedVisible;
    public final /* synthetic */ 2Vu $lowInventoryRefreshGeneration;
    public final /* synthetic */ Handler $lowInventoryRefreshHandler;
    public final /* synthetic */ long $lowInventoryWindowMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NL6(Handler handler, 2Vu r3, List list, Function0 function0, long j, boolean z) {
        super(0);
        this.$currentTimeMs = function0;
        this.$contentUnitTimestampsMs = list;
        this.$isFeedVisible = z;
        this.$lowInventoryWindowMs = j;
        this.$lowInventoryRefreshHandler = handler;
        this.$lowInventoryRefreshGeneration = r3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        long jA06 = 18n.A06(this.$currentTimeMs);
        List list = this.$contentUnitTimestampsMs;
        boolean z = this.$isFeedVisible;
        long j = this.$lowInventoryWindowMs;
        Yoq yoq = AbstractC5193MjV.A00;
        csz.A0n(list);
        if (!z) {
            return null;
        }
        long j2 = jA06 - j;
        Iterator it = list.iterator();
        Long lValueOf = null;
        while (it.hasNext()) {
            long jA09 = 002.A09(it);
            if (jA09 > 0 && jA09 <= Long.MAX_VALUE - j) {
                if (jA09 <= jA06) {
                    if (jA09 > j2) {
                        jA09 += j;
                    }
                }
                if (lValueOf == null || jA09 < lValueOf.longValue()) {
                    lValueOf = Long.valueOf(jA09);
                }
            }
        }
        if (lValueOf == null) {
            return null;
        }
        long jLongValue = lValueOf.longValue() - jA06;
        N8P n8p = new N8P(this.$lowInventoryRefreshGeneration);
        this.$lowInventoryRefreshHandler.postDelayed(n8p, jLongValue);
        return Fv3.A0K(new C6569NMr(this.$lowInventoryRefreshHandler, (Runnable) n8p, 52));
    }
}
