package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4736Mao {
    public int A00 = 3;

    public C4736Mao() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4736Mao) && this.A00 == ((C4736Mao) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return 0SF.A0j("MetaAIPlannerBadgeContainerUIConfig(maxBadgesPerAction=", ")", this.A00);
    }
}
