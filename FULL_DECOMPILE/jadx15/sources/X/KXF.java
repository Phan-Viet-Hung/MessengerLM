package X;

import com.google.common.base.Function;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KXF implements Function {
    public static final KXF A00 = new KXF();

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027 A[PHI: r4
      0x0027: PHI (r4v2 boolean) = (r4v0 boolean), (r4v3 boolean) binds: [B:9:0x0016, B:7:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        boolean z;
        long j;
        Boolean nullableBoolean;
        6BW r6 = (6BW) obj;
        if (r6 == null || (nullableBoolean = r6.resultSet.getNullableBoolean(0, 4)) == null) {
            z = true;
            if (r6 == null) {
                j = 0;
            } else {
                j = r6.resultSet.getLong(0, 3);
            }
        } else {
            z = false;
            if (nullableBoolean.booleanValue()) {
                z = true;
                if (r6 == null) {
                    j = 0;
                } else {
                    j = r6.resultSet.getLong(0, 3);
                }
            } else {
                j = r6.resultSet.getLong(0, 3);
            }
        }
        Ino ino = new Ino();
        ino.A01 = z;
        ino.A00 = j;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ino;
    }
}
