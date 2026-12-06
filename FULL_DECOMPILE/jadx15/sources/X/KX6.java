package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.Function;
import java.util.Collection;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KX6 implements Function {
    public final int $t;
    public final long A00;

    public KX6(long j, int i) {
        this.$t = i;
        this.A00 = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws 0Up {
        ThreadKey threadKey;
        boolean z;
        switch (this.$t) {
            case 0:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                long j = this.A00;
                if (threadSummary == null || (threadKey = threadSummary.A0e) == null || j <= 0 || threadKey.A07 != 2Mq.A0E || threadKey.A06 != 2Ms.A03 || threadKey.A04 != j) {
                    return null;
                }
                JLi jLi = new JLi();
                jLi.A00 = threadKey;
                jLi.A01 = threadSummary;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jLi;
            case TonePalette.NEUTRAL /* 1 */:
                Zzn zzn = (cI0) obj;
                z = true;
                if (!csz.areEqual(zzn, bi5.A00)) {
                    if (zzn instanceof Zzn) {
                        if (zzn.A00 > this.A00 - 120000) {
                        }
                    } else if (zzn != null) {
                        throw 18k.A1A();
                    }
                    z = false;
                }
                break;
            default:
                6BW r10 = (6BW) obj;
                z = false;
                if (r10 != null) {
                    Collection collectionA0H = 1Zw.A0H(0, 18k.A04(r10));
                    long j2 = this.A00;
                    if (!(collectionA0H instanceof Collection) || !collectionA0H.isEmpty()) {
                        Iterator it = collectionA0H.iterator();
                        while (it.hasNext()) {
                            int iA06 = 18k.A06(it);
                            if (r10.resultSet.getLong(iA06, 0) == j2 && r10.resultSet.getInteger(iA06, 1) == 2) {
                                z = true;
                                break;
                            }
                        }
                    }
                }
                break;
        }
        return Boolean.valueOf(z);
    }
}
