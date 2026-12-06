package X;

import java.util.List;

/* JADX INFO: renamed from: X.MSy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4521MSy {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:8:0x000f A[RETURN] */
    public static final boolean A00(NRC nrc, boolean z) throws 0Up {
        if (nrc == null) {
            return z;
        }
        if (nrc instanceof N1O) {
            if (((N1O) nrc).A00 != null) {
                return true;
            }
            return false;
        }
        if (nrc instanceof N1K) {
            if (!((N1K) nrc).A00.isEmpty()) {
                return true;
            }
        } else {
            if (!(nrc instanceof N1N)) {
                if (!(nrc instanceof N1L)) {
                    if (!(nrc instanceof N1M)) {
                        throw 18k.A1A();
                    }
                }
                return true;
            }
            List list = ((N1N) nrc).A02;
            if (list != null && !list.isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
