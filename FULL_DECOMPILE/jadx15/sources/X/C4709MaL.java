package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MaL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4709MaL {
    public static final C4709MaL A01;
    public String A00;

    static {
        C4709MaL c4709MaL = new C4709MaL();
        c4709MaL.A00 = "";
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c4709MaL;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4709MaL) && csz.areEqual(this.A00, ((C4709MaL) obj).A00));
    }

    public int hashCode() {
        return 4HW.A08(this.A00, ANT.A01((int) (0 >>> 32)));
    }
}
