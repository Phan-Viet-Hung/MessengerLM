package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4763MbF {
    public List A01 = QJa.A00;
    public Long A00 = null;

    public C4763MbF() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4763MbF) {
                C4763MbF c4763MbF = (C4763MbF) obj;
                if (!csz.areEqual(this.A01, c4763MbF.A01) || !csz.areEqual(this.A00, c4763MbF.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A07(this.A01) + 002.A04(this.A00);
    }

    public String toString() {
        return 18n.A0U(this.A00, ", currentModeId=", 001.A0t(this.A01, "UIState(modes="));
    }
}
