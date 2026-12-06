package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Man, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4735Man {
    public int A00 = 3;

    public C4735Man() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4735Man) && this.A00 == ((C4735Man) obj).A00);
    }

    public int hashCode() {
        return (2n6.A00() * 31) + this.A00;
    }

    public String toString() {
        int i = this.A00;
        return AbstractC1604L6x.A0j(Fv2.A00(156), 18l.A0u("MetaAIVStackUIConfig(enableTruncation=", false), i);
    }
}
