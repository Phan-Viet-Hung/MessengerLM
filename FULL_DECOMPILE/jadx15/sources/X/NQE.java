package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NQE extends AbstractC4550MUb {
    public LM3 A00;

    public NQE(LM3 lm3) {
        this.A00 = lm3;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof NQE) && csz.areEqual(this.A00, ((NQE) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("Primitive(primitive=", this.A00);
    }
}
