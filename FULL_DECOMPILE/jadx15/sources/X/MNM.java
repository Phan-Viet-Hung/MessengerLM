package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MNM {
    public String A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MNM) {
                MNM mnm = (MNM) obj;
                if (!csz.areEqual(this.A00, mnm.A00) || !csz.areEqual(this.A01, mnm.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 18k.A08(this.A01, 18k.A0A(this.A00));
    }

    public String toString() {
        return 18n.A0U(this.A01, ", cells=", 001.A0w("FusedComparisonRow(label=", this.A00));
    }
}
