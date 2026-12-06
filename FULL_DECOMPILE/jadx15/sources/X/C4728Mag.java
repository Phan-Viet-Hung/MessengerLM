package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4728Mag {
    public MKU A00 = new M3i();

    public C4728Mag() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4728Mag) && csz.areEqual(this.A00, ((C4728Mag) obj).A00) && csz.A11());
    }

    public int hashCode() {
        return 002.A04(this.A00) * 31;
    }

    public String toString() {
        return 18n.A0U((Object) null, 18j.A00(1110), 001.A0t(this.A00, "Update(navBar="));
    }
}
