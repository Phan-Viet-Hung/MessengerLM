package X;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: X.MbM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4769MbM {
    public static volatile Integer A02;
    public final Integer A00;
    public final Set A01;

    public C4769MbM(Integer num, Set set) {
        this.A00 = num;
        this.A01 = Collections.unmodifiableSet(set);
        0Fp.A03(A00() != 0Rv.A01);
    }

    public Integer A00() {
        if (this.A01.contains("searchState")) {
            return this.A00;
        }
        if (A02 == null) {
            synchronized (this) {
                if (A02 == null) {
                    A02 = 0Rv.A00;
                }
            }
        }
        return A02;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4769MbM) && A00() == ((C4769MbM) obj).A00());
    }

    public int hashCode() {
        Integer numA00 = A00();
        return AbstractC1604L6x.A03((887503681 + (numA00 == null ? -1 : numA00.intValue())) * 31, 1237);
    }
}
