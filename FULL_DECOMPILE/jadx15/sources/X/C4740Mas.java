package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mas, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4740Mas {
    public InterfaceC6704NRy A00 = null;

    public C4740Mas() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4740Mas) && csz.areEqual(this.A00, ((C4740Mas) obj).A00));
    }

    public int hashCode() {
        InterfaceC6704NRy interfaceC6704NRy = this.A00;
        if (interfaceC6704NRy == null) {
            return 0;
        }
        return interfaceC6704NRy.hashCode();
    }

    public String toString() {
        return 18n.A0V("EmbeddedScreensDataModel(content=", this.A00);
    }
}
