package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M6F extends AbstractC4951MeL {
    public NRQ A00;

    public M6F(NRQ nrq) {
        this.A00 = nrq;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof M6F) && csz.areEqual(this.A00, ((M6F) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("LogOnboardingEvent(event=", this.A00);
    }
}
