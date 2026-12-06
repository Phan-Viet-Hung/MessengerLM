package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4729Mah {
    public HAu A00 = new M3h();

    public C4729Mah() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4729Mah) && csz.areEqual(this.A00, ((C4729Mah) obj).A00));
    }

    public int hashCode() {
        return 18k.A07(this.A00);
    }

    public String toString() {
        StringBuilder sbA0t = 001.A0t(this.A00, "Update(headerData=");
        sbA0t.append(", keyboardMode=");
        return AbstractC1602L6v.A16("null", sbA0t);
    }
}
