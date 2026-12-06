package X;

import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MbI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4765MbI {
    public List A00 = QJa.A00;
    public boolean A01 = false;

    public C4765MbI() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4765MbI) {
                C4765MbI c4765MbI = (C4765MbI) obj;
                if (!csz.areEqual(this.A00, c4765MbI.A00) || this.A01 != c4765MbI.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18k.A07(this.A00));
    }

    public String toString() {
        List list = this.A00;
        return 7Bt.A0w(", isCreating=", 001.A0t(list, "ReviewTopicsUiState(items="), this.A01);
    }
}
