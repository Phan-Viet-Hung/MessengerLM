package X;

import com.google.common.base.Function;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXG implements Function {
    public static final KXG A00 = new KXG();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        boolean z;
        long j;
        6BW r6 = (6BW) obj;
        if (r6 != null) {
            z = r6.resultSet.getBoolean(0, 2);
            j = r6.resultSet.getLong(0, 0);
        } else {
            z = false;
            j = 0;
        }
        Ino ino = new Ino();
        ino.A01 = z;
        ino.A00 = j;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ino;
    }
}
