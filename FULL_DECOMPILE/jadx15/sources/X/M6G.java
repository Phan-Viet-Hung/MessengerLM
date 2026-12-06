package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M6G extends AbstractC4951MeL {
    public final List A00;
    public final boolean A01;

    public M6G(boolean z, List list) {
        csz.A0o(list);
        this.A01 = z;
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof M6G) {
                M6G m6g = (M6G) obj;
                if (this.A01 != m6g.A01 || !csz.areEqual(this.A00, m6g.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A00, 4HW.A0A(this.A01));
    }

    public String toString() {
        return 18n.A0U(this.A00, ", pickedImages=", 18l.A0u("FinishExtendedCapture(skipClicked=", this.A01));
    }
}
