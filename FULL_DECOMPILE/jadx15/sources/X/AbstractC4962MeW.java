package X;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MeW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4962MeW {
    public static final MLI A00(2Gk r5, N6G n6g, MYZ myz, Function3 function3) {
        int iA02 = HqC.A02(n6g, myz, 1);
        r5.A09(841776934, 0);
        try {
            String str = n6g.A04;
            MN0 mn0 = new MN0();
            mn0.A00 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            MLI mli = (MLI) ANR.A0U(r5, new NMJ(iA02, function3, myz, n6g), new Object[]{mn0}).getValue();
            r5.A09(841776935, 0);
            2Vw.A00(r5, new NMJ(1, mli, myz, n6g), new Object[]{n6g, myz});
            return mli;
        } finally {
            r5.A07();
        }
    }

    public static final AtomicBoolean A01(2Gk r2, N6G n6g) {
        r2.A09(952553431, 0);
        try {
            String str = n6g.A04;
            MN0 mn0 = new MN0();
            mn0.A00 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            return (AtomicBoolean) ANR.A0U(r2, C1655L8w.A01(10), new Object[]{mn0}).getValue();
        } catch (Throwable th) {
            r2.A07();
            throw th;
        }
    }
}
