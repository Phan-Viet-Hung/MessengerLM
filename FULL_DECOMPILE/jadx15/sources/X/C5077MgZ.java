package X;

import java.util.Objects;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5077MgZ {
    public static final C5077MgZ A02;
    public ady A00;
    public String A01 = "___NOT_AN_ICON";

    static {
        C5077MgZ c5077MgZ = new C5077MgZ();
        c5077MgZ.A00 = null;
        c5077MgZ.A01 = "___NOT_AN_ICON";
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c5077MgZ;
    }

    public C5077MgZ(ady adyVar) {
        this.A00 = adyVar;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C5077MgZ)) {
            return false;
        }
        C5077MgZ c5077MgZ = (C5077MgZ) obj;
        return Objects.equals(c5077MgZ.A00, this.A00) && Objects.equals(c5077MgZ.A01, this.A01);
    }
}
