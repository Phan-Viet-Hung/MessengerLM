package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M9T extends AbstractC4297MJu {
    public static final M9T A00 = new M9T();

    public M9T() {
        this.A00 = "THINK_HARD";
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof M9T);
    }

    public int hashCode() {
        return 2019884678;
    }

    public String toString() {
        return "ThinkHard";
    }
}
