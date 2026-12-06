package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MMT {
    public int A00;
    public List A01;

    public boolean equals(Object obj) {
        if (!(obj instanceof MMT)) {
            return false;
        }
        MMT mmt = (MMT) obj;
        return this.A00 == mmt.A00 && csz.areEqual(this.A01, mmt.A01);
    }

    public int hashCode() {
        return 18k.A08(this.A01, this.A00 * 31);
    }
}
